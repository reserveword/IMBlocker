#7.3.4
 - 原生兼容 PolyCompose 模组
 - 改进了解锁输入法热键的响应方式，只有单独按下并抬起按键才会触发解锁
 
<br>

# 7.3.3
 - 开始广泛兼容使用 ImGui 制作界面的模组，当前已支持 FlashBack 模组
 - 与操作系统绑定的配置项现在仅在对应平台上可见
 
<br>

# 7.3.2
 - 修复 SDL 后端下获取游戏窗口大小时崩溃的问题
 
<br>

# 7.3.1
 - 跟进适配最新快照版本
 - 提升游戏窗口注入类的优先级以保证缩放值及时同步
 
<br>

# 7.3.0
## 新功能
 - Linux (X11)：使用原生系统函数控制输入法状态，不再需要配置命令
 - 为中州韵输入法新增 `RIME` 英文状态实现方式，注意事项：
   - Windows：需要将输入法安装目录添加至 `PATH`
   - macOS：需要从 Github 安装最新的 nightly build
   - Linux：仅支持 fcitx5-rime，**ibus-rime 不受支持**
## 修复与改进
 - Windows：修复初始焦点状态可能不正确的问题
 - macOS：现在 `DISABLE_IM` 英文状态实现方式可正常输入字符
 - LDLib2：计算文本光标位置时考虑矩阵变换产生的偏移
 - 完全修复部分平台高 DPI 缩放下候选框坐标不正确的问题，移除额外缩放配置
 - 略微提升文本光标位置的计算精度
 - 模拟字符定位焦点现在以黑名单形式与屏幕关联
## 杂项
 - Reese's Sodium Options 的支持版本调整为 2.2.0+

<br>

# 7.2.1
 - Windows: 增加回退 26.1 以前的预编辑风格的配置项
 - LDLib2: 文本光标跟踪适配近期引入的平滑字体渲染器
 
<br>

# 7.2.0
此版本兼容 26.x 正式版以及最新快照版本
## 新功能
 - 适配 BlazeSDL 模组以及原版最新快照的 SDL 后端（[#154](https://github.com/reserveword/IMBlocker/issues/154)）
 - 原生兼容 [LDLib2](https://github.com/Low-Drag-MC/LDLib2) 模组
 - 增加 SuperMartijn642's Core Lib 的兼容层
 - 增加 Linux 英文状态命令配置，若正确设置可将 `CONVERSION_STATUS` 作为英文状态实现方式（参见 [#150](https://github.com/reserveword/IMBlocker/issues/150)）
 - 增加命令前缀正则表达式配置，可以加入“/”以外的命令前缀
## 修复与改进
 - 额外缩放配置项现在开放给所有平台的 GLFW 后端
 - 兼容新版本的 Reese's Sodium Options 模组并**不再兼容旧版本**
 - 增加按键翻译补丁解决非 Windows 平台在 `DISABLE_IM` 英文状态实现方式下由于 `SDL_StopTextInput` 无法输入字符的问题（[#154](https://github.com/reserveword/IMBlocker/issues/154)，[#131](https://github.com/reserveword/IMBlocker/issues/131)）
## 杂项
 - Windows 平台的游戏内输入法将**始终保留为可选项**（需要通过 Cloth Config 打开）
 
<br>

# 7.1.7
 - 增加 REI 的兼容层
 - 修复 26.2 相关的微小兼容问题
 
<br>

# 7.1.6
 - 兼容 26.2 正式版
 - Windows：补充第一次窗口焦点消息以正确同步输入法的初始状态
 
<br>

# 7.1.5
 - Windows: 使转换状态计时线程在 26.2 下能够正常退出
 - 默认屏幕白名单中的项目现在强制生效以防止误删
 - 屏幕记录开启时现在会在左上角显示当前屏幕的类名以方便对照编辑白名单
 
<br>

# 7.1.4
 - 增加 Meteor Client 的兼容层
 
<br>

# 7.1.3
 - Linux：支持特定环境下定制的输入法控制增强实现（[#143](https://github.com/reserveword/IMBlocker/issues/143)）
 
<br>

# 7.1.2
 - 原生兼容 ModernUI 模组
 - Linux：输入法关闭时自动禁用键盘补丁以解决快捷键冲突导致的锁键问题
 
<br>

# 7.1.1
 - 兼容 Axiom 5.4.1 并且**不再兼容以前的 Axiom 版本**
 
<br>

# 7.1.0
 - 增加两个 Linux 兼容配置以解决预编辑区域的兼容问题
 
<br>

# 7.0.1
 - 增加 ReplayMod 和 FTB Library 的兼容层
 - 改进了预编辑光标区域的计算方式，并增加一个配置解决某些输入法与预编辑区域的冲突问题
 
<br>

# 7.0.0
 - Windows：优化游戏内输入法叠加层的弹出位置并开始兼容 26.2
 - Windows：开关游戏内输入法现在不需要重启游戏
 - 修复了一些 NeoForge 的兼容问题
 
<br>

# 7.0.0-beta.3
 - Windows：使游戏内输入法兼容 Ixeris
 
<br>

# 7.0.0-beta.2
 - 通过临时补丁支持 Axiom 模组输入中文
 - 增加 Windows 游戏内输入法实验性功能
 
<br>

# 7.0.0-beta.1
 - 更新至 26.1 正式版并包含部分自定义组件的模组的兼容层
 
<br>

# 6.0.3
 - 兼容新版本的钠视频界面模组
 
<br>

# 6.0.2
 - 修补新版 Meteor Client 以及 NeoForge 1.21.11 的兼容问题
 
<br>

# 6.0.1
 - 适配已更新至 1.21.9+ 的已兼容模组
 
<br>

# 6.0.0
 - 更新至 1.21.9+
 
<br>

# 5.4.4
 - 改进了英文状态的实现方式，现在可以正常对非微软系列输入法生效，详见游戏内“英文状态实现方式”配置项
 - 原生兼容 Essential Mod。**在 Fabric 下此模组需要[额外配置](https://github.com/reserveword/IMBlocker?tab=readme-ov-file#已支持的具有自定义gui实现的模组)**
 
<br>

# 5.4.3.1
 - 完全解决 FTB 文本框的性能问题（[#114](https://github.com/reserveword/IMBlocker/issues/114)）
 
<br>

# 5.4.3
 - 所有文本光标回调触发时进行额外验证以防止某些模组滥用引发性能问题（[#114](https://github.com/reserveword/IMBlocker/issues/114)）
 - 增强可见性检测技术的模组兼容性
 - 增加实用 Linux 兼容性设置，包括：
   - 启用从 GLFW 回调层防止候选词显示时控制按键泄漏至游戏的补丁（[#104](https://github.com/reserveword/IMBlocker/issues/104)）
   - 可配置的 IBus/Fcitx5 输入法控制终端命令（[#112](https://github.com/reserveword/IMBlocker/issues/112)）
   
<br>

# 5.4.2
 - 增加首选中英文状态配置项，用于指定文本框获得焦点后输入法的初始中英文状态

<br>

# 5.4.1.1
 - 在游戏主类访问接口的类加载阶段创建实例以避免空指针访问（[#109](https://github.com/reserveword/IMBlocker/issues/109)）

<br>

# 5.4.1
 - 修复与 Ixeris 一起使用时本模组功能不生效的问题
 - 修复 5.4.0.x 与 Easy Anvils 的微小兼容问题
 - 原生兼容 Notes（笔记）模组

<br>

# 5.4.0.1
 - 修复 Fabric 游戏版本检测方法中漏掉的[等号](https://github.com/LitnhJacuzzi/IMBlocker/compare/95fdfc0..97349f3#diff-9e06d162918f68b78952fbb0bff96702d32c6701944743ffcad7edddfedbe301R19)

<br>

# 5.4.0
**此版本包含重要的技术和功能更新**
## 修复与改进
 - 在类加载阶段创建默认配置实例以避免空指针访问（[#105](https://github.com/reserveword/IMBlocker/issues/105)）
 - (Neo)Forge 现在包含所有已兼容模组的注入类以支持信雅互联
 - 修复 Axiom 编辑器打开时输入法候选框位置未随游戏内容偏移的问题
 - 修复屏幕白名单配置项编辑后需要重启游戏才生效的问题
## 新功能
 - 使用更严格的可见性检测和候选队列机制处理多焦点竞争问题，大幅提升焦点组件的定位精度
 - 增加使用模拟字符定位焦点组件的选项（详细信息见游戏内配置项）
 - **输入法候选框现在可以定位至 Axiom 的文本光标**
##
※本模组核心模块的源代码现在包含详细的文档和注释

<br>

# 5.3.1
 - 为 Forge 添加钠视频界面的兼容  
 - 过滤 JourneyMap 的全屏地图产生的无效焦点请求

<br>

# 5.3.0
**⚠注意⚠：此版本更新内容较多，请仔细阅读更新日志**
## 修复与改进
 - **从此版本开始，所有平台统一使用 Cloth Config 管理配置项，如需更改默认配置，请安装它！**  
 - 修复 ModMenu 以外的模组菜单无法打开配置界面的问题（[#96](https://github.com/reserveword/IMBlocker/issues/96)）  
 - 修复 Minecraft 1.21.6 启动游戏崩溃的问题（[#100](https://github.com/reserveword/IMBlocker/issues/100)）  
 - 添加 Windows 兼容性设置配置选项，帮助解决部分输入法的兼容问题（[#98](https://github.com/reserveword/IMBlocker/issues/98)）  
 - Windows：文本光标超出文本框边界时候选词框将定位至距其最近的文本框边界  
 - 白名单屏幕匹配机制现在为`instanceof`（**此配置项可能需要重新编辑，详见[下文](#白名单调整说明)**）  
 - 改进了 Windows 全屏模式下的窗口属性，使其能还原到正确的窗口状态  
 - 更新模组 Logo（by [@Halogly](https://github.com/Halogly)，[#101](https://github.com/reserveword/IMBlocker/issues/101)）
### 白名单调整说明
从先前的版本更新至此版本后，屏幕白名单配置项需要作出一定调整。为降低操作门槛，这里直接给出具体调整步骤，**在完成第三个步骤前先不要更新模组版本**：
- 首先记录下当前的屏幕白名单为列表 A
- 然后**重置**屏幕白名单并记录为列表 B（此时即为老版默认白名单）
- 将 A 中同时属于 B 的元素除去（即集合操作A-B）得到列表 C
- 更新模组版本后再次重置屏幕白名单并添加列表 C 中的内容至白名单
## 新功能
 - 新增原生兼容模组：BlockUI、SuperMartijn642's Core Lib  
 - Windows：合成字符串的字体大小现在可以自动根据界面尺寸调整

<br>

# 5.2.2
 - 修复原版文本框小概率出现的无效文本光标索引导致的崩溃（[#93](https://github.com/reserveword/IMBlocker/issues/93)）  
 - 增强对多行文本框的支持（原版/FTB Library）

<br>

# 5.2.1
 - NeoForge：修复屏幕记录功能失效的问题  
 - Fabric：支持 [LibGui](https://github.com/CottonMC/LibGui)  
 - Fabric/NeoForge：完全适配 Reese's Sodium Options  

现在输入法候选框可实时追踪除 Axiom 外所有已兼容模组的文本光标（Axiom 组件非 Java 实现注入成本较大）

<br>

# 5.2.0
 - 大幅增加版本兼容范围（包括兼容的模组）：  
Fabric -> 1.17+  
Forge -> 1.16.5, 1.17~1.20.4

<br>

# 5.1.2
## 修复与改进
 - 修复调用FTB内部组件方法可能导致的空指针异常（[#88](https://github.com/reserveword/IMBlocker/issues/88)）  
 - 防止模组内部系统方法与被注入类的方法重名，这可能会解决一些潜在的冲突  
## 新功能
 - 输入法候选框现在可以实时跟踪 Meteor Client 的文本光标

<br>

# v5.1.1
 - Windows：增强输入法候选框的定位功能

<br>

# v5.1.0
## 修复与改进
 - 使用标准焦点管理系统完全重写底层架构，修复所有主要漏洞  
 - 移除新架构下不再需要的配置项目  
 - 增强版本兼容范围，分离不同的模组加载器  
 - 增加对部分 forge 模组的支持  
 - 修正默认白名单屏幕列表（可能需要重置该列表以生效）
 - 命令方块界面的命令输入框默认中英文状态现在为英文
## 新增功能
 - Windows：输入法候选框现在能自动定位至文本框  
 - Windows：输入法候选框现在能在全屏模式下显示  
 - 为无法在检测到聊天栏命令格式时自动切换中英文状态的输入法提供替代方案（新配置项） 