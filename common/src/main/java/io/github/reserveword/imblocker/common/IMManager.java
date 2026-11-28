package io.github.reserveword.imblocker.common;

import org.lwjgl.glfw.GLFWNativeX11;

import com.sun.jna.Platform;

import io.github.reserveword.imblocker.common.accessor.MinecraftClientAccessor;
import io.github.reserveword.imblocker.common.gui.CaretInfo;
import io.github.reserveword.imblocker.common.gui.FocusManager;
import io.github.reserveword.imblocker.common.gui.FocusableObject;
import io.github.reserveword.imblocker.common.gui.FocusableWidget;
import io.github.reserveword.imblocker.common.gui.Point;
import io.github.reserveword.imblocker.common.gui.Rectangle;
import io.github.reserveword.imblocker.common.gui.UniversalIMECandidateOverlay;
import io.github.reserveword.imblocker.common.gui.UniversalIMEPreeditOverlay;

public final class IMManager {
	private static final PlatformIMManager INSTANCE;
	
	public interface PlatformIMManager {
		
		void setState(boolean on);
		
		void setEnglishState(boolean isEN);
		
		default void updateCompositionWindowPos(Point pos) {}
		
		default void setPreeditCursorRectangle(int x, int y, int width, int height) {}
		
		default void updateCompositionFontSize(int fontSize) {}
		
		default void initializeIngameIME(long window) {}
	}
	
	private static boolean isEnhancedLinuxImplPresent = false;
	
	private static boolean unlockPending = false;
	
	private IMManager() {}
	
	public static void setState(boolean on) {
		IMBlockerCore.invokeOnMainThread(() -> INSTANCE.setState(on));
		LinuxKeyCallbackMonitor.syncIMState(on);
		if (on) {
			updateCaretPosition();
			updateCompositionFontSize();
		}
	}
	
	public static void setEnglishState(boolean isEN) {
		if(IMBlockerConfig.INSTANCE.isConversionStatusApiEnabled()) {
			IMBlockerCore.invokeOnMainThread(() -> INSTANCE.setEnglishState(isEN));
		}
	}
	
	public static void setRimeAsciiMode(boolean isEN) {
		IMBlockerCore.invokeOnMainThread(() -> RimeAsciiModeManager.setAsciiMode(isEN));
	}
	
	public static void updateCaretPosition() {
		FocusableObject focusedWidget = FocusManager.getFocusOwner();
		if(focusedWidget != null) {
			FocusManager.updateWindowPixelDensity();
			if(IMBlockerConfig.INSTANCE.isIngameIMEEnabled() || 
					Platform.isMac() || isEnhancedLinuxImplPresent) {
				CaretInfo caretInfo = calculateCaretPos(focusedWidget, true);
				UniversalIMEPreeditOverlay.getInstance().updateCaretPosition(caretInfo);
				UniversalIMECandidateOverlay.getInstance().updateCaretPosition(caretInfo);
			}else if(IMBlockerConfig.INSTANCE.isCursorPositionTrackingEnabled()) {
				CaretInfo caretInfo = calculateCaretPos(focusedWidget, false);
				Point caretPos = new Point(caretInfo.caretX(), caretInfo.caretY());
				IMBlockerCore.invokeOnMainThread(() -> INSTANCE.updateCompositionWindowPos(caretPos));
			}
		}
	}
	
	public static void setPreeditCursorRectangle(int x, int y, int width, int height) {
		IMBlockerCore.invokeOnMainThread(() -> INSTANCE.setPreeditCursorRectangle(x, y, width, height));
	}
	
	public static void updateCompositionFontSize() {
		FocusableObject focusedWidget = FocusManager.getFocusOwner();
		if(focusedWidget != null && !IMBlockerConfig.INSTANCE.isIngameIMEEnabled() && 
				IMBlockerConfig.INSTANCE.isCompositionFontTweaksEnabled()) {
			int fontSize = (int) (focusedWidget.getFontHeight() * focusedWidget.getGuiScale());
			IMBlockerCore.invokeOnMainThread(() -> INSTANCE.updateCompositionFontSize(fontSize));
		}
	}
	
	public static void initializeIngameIME(long window) {
		IMBlockerCore.invokeOnMainThread(() -> INSTANCE.initializeIngameIME(window));
	}
	
	public static void evaluateKeyInput(boolean isUnlockIMEKey, int action, int modifiers) {
		if(IMBlockerConfig.INSTANCE.getEnglishStateImpl() == EnglishStateImpl.DISABLE_IM) {
			if(isUnlockIMEKey) {
				if((modifiers & 14) == 0) {
					if(action == 1) {
						unlockPending = true;
					}else if(action == 0 && unlockPending) {
						FocusableObject focusOwner = FocusManager.getFocusOwner();
						if(focusOwner != null && focusOwner.getPreferredState()) {
							IMManager.setState(true);
						}
						unlockPending = false;
					}
				}
			}else {
				unlockPending = false;
			}
		}
	}
	
	public static CaretInfo calculateCaretPos(FocusableObject inputEntry, boolean isIngameIME) {
		try {
			Rectangle inputEntryBounds = inputEntry.getBoundsAbs();
			Point caretPos = inputEntry.getCaretPos();
			int inputHeight = (int) (inputEntry.getFontHeight() * inputEntry.getGuiScale());
			if(inputEntryBounds == Rectangle.EMPTY && caretPos == Point.TOP_LEFT) {
				return new CaretInfo(0, 0, inputHeight);
			}
			//Constrained to entry border.
			int compositionWindowPosX = MathHelper.clamp(caretPos.x(), 0, inputEntryBounds.width());
			int compositionWindowPosY = MathHelper.clamp(caretPos.y(), 0, inputEntryBounds.height());
			if(!isIngameIME) {
				compositionWindowPosY -= inputEntry.getGuiScale() / 2; // Tweak yPos to fit font style.
			}
			if(inputEntry instanceof FocusableWidget) {
				FocusableWidget inputWidget = (FocusableWidget) inputEntry;
				compositionWindowPosX += inputEntryBounds.x();
				compositionWindowPosY += inputEntryBounds.y();
				//Constrained to container border.
				Rectangle containerBounds = inputWidget.getFocusContainer().getBoundsAbs();
				compositionWindowPosX = MathHelper.clamp(compositionWindowPosX, 0, containerBounds.width());
				compositionWindowPosY = MathHelper.clamp(compositionWindowPosY, 0, containerBounds.height());
				if(!isIngameIME) {
					compositionWindowPosX += containerBounds.x();
					compositionWindowPosY += containerBounds.y();
				}
			}
			return new CaretInfo(compositionWindowPosX, compositionWindowPosY, inputHeight);
		} catch (Throwable e) {
			IMBlockerCore.LOGGER.error("[IMBlocker] Failed to calculate caret position: " + e);
			return CaretInfo.EMPTY;
		}
	}
	
	public static boolean isEnhancedLinuxImplPresent() {
		return isEnhancedLinuxImplPresent;
	}
	
	static {
		if(Platform.isWindows()) {
			INSTANCE = new IMManagerWindows();
		}else if(Platform.isMac()) {
			INSTANCE = new IMManagerMac();
		}else if(Platform.isLinux()) {
			PlatformIMManager linuxImpl;
			try {
				Class<?> enhancedImplClass = Class.forName("xyz.rrtt217.HDRMod.compat.imblocker.IMManagerLinuxEnhanced");
				linuxImpl = (PlatformIMManager) ReflectionUtil.newInstance(enhancedImplClass, new Class[0]);
				isEnhancedLinuxImplPresent = true;
			} catch (ClassNotFoundException e) {
				long glfwWindow = MinecraftClientAccessor.INSTANCE.getWindowHandle();
				long x11Window = GLFWNativeX11.glfwGetX11Window(glfwWindow);
				if(x11Window != 0) {
					try {
						linuxImpl = new IMManagerX11(glfwWindow, x11Window);
					} catch (RuntimeException re) {
						IMBlockerCore.LOGGER.error(re.getMessage());
						linuxImpl = new IMManagerLinux();
					}
				}else {
					linuxImpl = new IMManagerLinux();
				}
			}
			INSTANCE = linuxImpl;
		}else {
			IMBlockerCore.LOGGER.warn("[IMBlocker] Unsupported platform, using stub");
			INSTANCE = new IMManagerStub();
		}
	}
}
