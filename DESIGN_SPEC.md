# LocalSend Expressive 设计规范

> 本文档是 LocalSend Expressive（LSEx）UI 的**唯一权威来源**：既管「长什么样」（圆角、分组、色彩、字体、动效、留白），也管「怎么写、用哪个组件、哪些不能做」（组件选型、API 取证、按钮、菜单、弹窗、加载、顶栏、文案、可访问性、响应式）。
>
> 任何 UI 改动都应遵循这里的 token、几何与规则；若某处代码与本规范冲突，以本规范为准，并修正代码。
>
> 规范不是凭空约定，而是从代码里提炼出来的——每条规则都对应真实的 token 或组件。改动设计前先读这一份，别靠猜或靠记忆。

---

## 0. 一句话总纲

LSEx 是一个**刻意做得比 Material 3 默认更大、更软、更圆**的 Material 3 Expressive 应用。它的一致性来自一套很小的 token（**一个大圆角** + 一个接缝 + 一个选中药丸 + 一个同心公式），以及一条组件纪律：**官方 M3 Expressive 组件优先；所有官方组件经 `ui/Expressive.kt` 与 `App.kt` 的既有封装层进入页面；不手敲数字、不造第二套组件。**

---

## 1. 圆角与尺寸

### 1.1 单一 tier

| Token | 值 | 用途 |
|---|---|---|
| `LsexCornerCard` | **36dp** | **所有**表面：列表行、列表组外角、独立卡片、tile、面板、sheet、菜单气泡。对应 M3 的 `Shapes.extraLarge`。 |
| `LsexCornerSeam` | **4dp** | **同一组**内两段相接处的内角（对应 M3 `CornerExtraSmall`）。 |
| `LsexSelectedPillCorner` | **50dp** | 单行导航/工具条药丸的"全圆"目标（瞬态，不参与嵌套同心）。当前仅保留在 `Theme.kt`，暂无表面直接使用（底部导航已改用官方 `ShortNavigationBar` / `VerticalFloatingToolbar`）。**多行卡片不用**。 |

> **为什么只有一个：** "bigger and softer" 是 expressive pass 的核心目标，圆角是最远就能看见的部分。历史上几处混进过 14/16/20dp 的卡片圆角，那不是设计决策而是**漂移**——它让相邻两张卡一张比另一张更圆。发现手写 dp 圆角就当漂移处理。
>
> **为什么是 36dp：** 36dp 恰好是单行文字行高（72dp）的一半，所以**单行行的两端是真正的胶囊**（Ernest, 2026-12-02）。它同时是"最圆"的表面圆角，跟行高绑死，任何一处行高改动都要回头看这个数。
>
> 2026-12-02 之前是 28dp / 36dp 两档（`LsexCornerSegment` + `LsexCornerCard`）。两档制造成了两件坏事：一是"行 vs 卡"要靠记两套数字，二是行高已经是 72dp 而行角还停在 28dp → 高度与半径脱钩，单行行根本不是胶囊。两档制在该日整体退役，`LsexCornerSegment` token 删除。
>
> **例外只有两个，且都不是"表面圆角"：**
> - `LsexSelectedPillCorner` 50dp — **单行**导航/工具条药丸（瞬态）。多行卡片绝不取这个值：多行卡若取全圆，半径会明显大于它需要的圆角，视觉上就是"圆角过大"（Ernest, 2026-12-02）。卡片的选中态只换色，圆角仍是 36dp。
> - 菜单项之间的 12dp 缺口（`LsexMenuItemInnerCorner`）— 那是项与项之间的软缺口，不是嵌套 inset，不参与同心公式。

### 1.2 同心公式（The concentric rule）

**嵌套在某个大圆角里的表面的圆角，由 `lsexInnerCorner(outer, inset)` 计算：**

```
inner + inset = outer
```

```kotlin
internal fun lsexInnerCorner(outer: Dp, inset: Dp) = (outer - inset).coerceAtLeast(0.dp)
```

一个嵌套的子表面，其圆角半径 = 外层圆角 − 子表面距外层边缘的 inset。**这样内外两条弧共享圆心**，读起来是"一个物体"。

项目里实际存在的同心嵌套：

| 外层 | inset | 内层圆角 |
|---|---|---|
| 菜单气泡 36dp | 4dp（菜单项 inset） | `lsexInnerCorner(36, 4)` = **32dp** |
| 列表行 36dp | 16dp（前导槽 inset `MinusLeadingChipInset`，水平） | 40dp 缩略图 → **20dp**（= 半径，正圆） |
| 卡片 / 对话框 36dp | 16dp（内边距 / 内容 inset） | QR 底板、扫码预览框 → **20dp** |
| 设备卡 36dp | 8dp（头像槽 inset `DeviceCardAvatarInset`） | 56dp 圆形头像（同心，无内层圆角） |
| 媒体列表行 36dp | 26dp（可见 inset：行尾 16dp + 48dp 触摸靶平移 4dp 后，20dp 外观距边 26dp） | `lsexInnerCorner(36, 26)` = **10dp** 圆形复选框（`LsexCheckbox`，与网格勾圆一致） |
| 发送队列卡 36dp | 16dp（列内边距） | `OutboxFileRow` → **20dp** |

> **水平 vs 垂直：** 缩略图这类"内容行内、垂直居中"的元素，只有水平 inset 能当参照——垂直方向它跟着行高走，没有一个半径能同时对齐两个 inset。所以公式只保证水平方向的同心，垂直方向靠居中。

> **可见 inset 才算 inset（48dp 触摸靶）：** Material 按钮把 40dp 的外观包在 48dp 触摸靶里（每边 4dp 不可见，库内 `minimumInteractiveComponentSize` 居中），所以卡片里放按钮时，**布局 inset 要比视觉 inset 小 4dp**。`MinusCardButtonPadding` = 水平 16dp / 垂直 12dp → 四边可见 inset 都是 16dp，且 `16 + 20`（药丸半径）= 36，按钮与卡片角同心。整卡沿用 16dp 会让底部视觉留白 20dp、只有水平轴同心（2026-12-10 修：接收 → 目标文件夹）。同理，卡片角落里的 icon button 用 12dp 布局 inset（`DeviceCard` 的 `end = 12.dp`）。

> **纪律：** 任何新放进这个 tier 里的东西，圆角都走 `lsexInnerCorner`。**如果一个半径必须手敲数字，那这个嵌套几乎肯定不同心。**

### 1.3 同心设计的两种手法

同心不只是"内层半径算对"，还有"前导元素对齐外层弧心"这一脉。这是同一个原则的另一种表达：**让内部元素的圆/弧，与外层圆角的弧共享圆心。**

**(a) 前导 chip / avatar 的圆心对齐行角弧**

一行 36dp 圆角的前导处，角弧的**圆心**位于距行顶点 `(36, 36)` 处。要让一个圆形 chip 与该弧同心，就把 chip 的圆心也放在 `(36, 36)`：

- 设置页 40dp chip：`inset = 36 − 40/2 = 16dp` → `MinusLeadingChipInset`
- 40dp 缩略图：同样骑在这条弧上 → `ThumbnailCorner = lsexInnerCorner(36, 16)` = 20dp = 半径 → 正圆
- 设备卡 56dp avatar：`inset = 36 − 56/2 = 8dp` → `DeviceCardAvatarInset`（圆心正好落在弧心上）
- "Your device" 卡 56dp avatar：卡片是 72dp 高胶囊，avatar 用 8dp 上下 / 起始 inset（`DeviceCardAvatarInset`），圆心正好落在 (36,36) 弧心；不使用 offset hack。

> **组内中间行的例外：** 组内的行是 4dp 内角，没有 36dp 的大弧可对齐——它们的 chip 只是沿用同一个 16dp inset，保持整列 chip 对齐，不谈"同心"。同心的说法只对**组首/组尾/独立行**成立（那里才有 36dp 的大圆角）。

**(b) 用位置平移把元素"推"到弧心上**

当一个元素是内容流里的一行（不是前导 slot），且需要与卡片某个角弧同心时，用 `Modifier.offset` 平移，使其弧心落到外层弧心。

> **注意**：这一手法只在元素**在卡片内**时才有意义。"Your device" 卡的 IP/Port/Protocol chips 现已移到卡片**外**（卡片下方的独立一行，Ernest 2026-11-21），不再对卡片弧心做同心 offset，此处的 `offset(14,-6)` 已删除；卡片内的 avatar 则通过 8dp inset 直接对齐弧心，不需要 offset。若日后有卡片内的内容流行需要同心，仍按此法。

> 验证同心时**用 UI Automator 取实测像素边界**（420dpi 设备 1dp = 2.625px），算 `圆心 = 顶点 + 半径` 是否重合，不要靠眼睛或假设尺寸。

### 1.4 关键尺寸与触控

| 项 | 值 | 出处 |
|---|---|---|
| 单行文字行最小高度 | **72dp**（`2 × LsexCornerCard`） | `LsexRowMinHeight` |
| 前导圆 chip | 40dp 底 + 20dp glyph，同心 inset 16dp | `MinusLeadingIcon` / `MinusLeadingIconSpaced` |
| 组与组间距 | 22dp | `MinusGroupGap` |
| 组内行缝 | 2dp | `ListItemDefaults.SegmentedGap` |
| 页面水平 padding | 16dp | 各页 |
| 卡片/面板内 padding | 常见 16dp 水平 / 12dp 垂直 | `MinusCardButtonPadding` 等 |
| 滚动页底部浮层避让 | 128dp | `LsexFloatingBarClearance` |
| 可点击元素触摸靶 | ≥ 48dp | 官方组件自带，不缩小 |
| 菜单宽度 | 140–280dp | `LsexMenuPopup` 内部约束 |

---

## 2. 分组列表（Segmented group）

LSEx 的列表不是一张卡包一堆行，而是**一组贴在页面背景上的分段 tile**：组首/组尾 36dp，组中间 4dp，相邻 tile 之间一条细缝。

### 2.1 组几何

| Token | 值 | 含义 |
|---|---|---|
| `MinusGroupOuterCorner` | 36dp（`LsexCornerCard`） | 组首/组尾的外角 |
| `MinusGroupInnerCorner` | 4dp（`LsexCornerSeam`） | 组内相接处的角 |
| `ListItemDefaults.SegmentedGap` | **2dp** | 同组相邻两行的缝（直接采用 M3 Expressive 官方行缝 token） |
| `MinusGroupGap` | 22dp | 组与组之间的间距 |

> **行缝为何用官方 2dp：** 历史上这里曾用一个私有 `MinusGroupRowGap = 3dp`（原上游 `minusGroupItems` 作者当年画的样子）。它不是接缝圆角（那是 4dp `LsexCornerSeam`），只是个行距，没有几何或同心的必然性。现在统一到官方 `ListItemDefaults.SegmentedGap`（2dp），少一个自定义数字、与平台默认对齐。

形状由 `minusSegmentShape(first, last)` / `historyTileShape(index, count)` 按位置给：

```
Standalone / 单行      → 四角 36dp（= 行高 72dp 的一半 → 真胶囊）
GroupFirst             → 上角 36dp，下角 4dp
GroupMiddle            → 四角 4dp
GroupLast              → 上角 4dp，下角 36dp
```

### 2.2 组的实现模式

- **LazyColumn 用 `verticalArrangement = Arrangement.spacedBy(0.dp)`**，间距由每个 item 自带的 `padding(bottom = ...)` 给（末尾 16dp，中间 `ListItemDefaults.SegmentedGap` 2dp）。这是设置页 `minusGroupItems` 的模式，Share/设备列表沿用。
- 列表行统一用 `LsexSegmentedItem`（包了 M3 Expressive 的 `SegmentedListItem`）。它根据 `leading` slot 是否为 null 自动切换 content padding（有前导 → 同心 chip inset；无 → 标准 16dp）。
- 分组列表用 `minusGroupItems`：组内 2dp、组尾 22dp；行形状走 `minusGroupShape` / `minusSegmentShape` / `historyTileShape`，不得另算一套圆角。
- 禁止用 `Surface + clickable` 手搓列表行；非列表形态（滑动操作按钮、色板、头像格）属例外，需注释理由。
- 静态信息行（不可点）传 `onClick = null`，走 `LsexSegmentedItem` 的无交互路径；不要用裸 `Surface` 冒充行。

### 2.3 前导图标：骑在圆 chip 上

设置页、History 头行、History 条目行的图标都**不裸放**，而是骑在 40dp 圆形底板（`MinusLeadingIcon`）上，20dp glyph，与所在行前导圆角同心。新增列表行时，前导图标一律走这个 chip，别放裸 `Icon`。

### 2.4 行内交互形态

- **选中态**统一 `tertiaryContainer` 容器 + `onTertiaryContainer` 内容（`lsexSegmentedColors`）；不要自行发明选中形状变化，圆角规则以 §6 为准。
- **开关行**用 `MinusSwitchRow`：整行是切换目标，内部 `Switch(onCheckedChange = null)` 仅作装饰，防止双触发。非分组的内联表单开关（如应用选择器的「隐藏系统应用」、网页共享的「自动接受上传」）可直接用官方 `Switch`。
- **折叠区**用 `LsexExpandableSection`；设置页的文本编辑器（设备名称、设备型号）用 `MinusExpandableRow` 内联展开；**选项选择器一律用 `MinusPickerRow` 弹出气泡菜单**，不再向下展开选项。
- **`PillChevron`** 只放在可展开分组头部的 trailing；数据行用普通 chevron 或动作图标。

---

## 3. 色彩（Color）

### 3.1 scheme 选择优先级

主题由 `LocalSendExpressiveTheme` 统一给，优先级（高→低）：

1. **Minus scheme**（若 `colorMode` 是某个 Minus id）： outright 胜出
2. **Monochrome**（`colorMode == "mono"`）：`MonoLight/DarkScheme`
3. **Material You 动态色**（仅 brand + 开了 dynamic 时）
4. **品牌 LocalSend 色板**：`LightScheme` / `DarkScheme`（calm teal）

`colorMode` 取值：`"dynamic"`（= brand + Material You，pre-v0.9.0 值）、`"mono"`、各 Minus id（`"pink"`, `"blue_neutral"`, …）。

> Minus 的模型：**选定的色板 outright 胜出，动态色只对品牌 scheme 生效。**

### 3.2 色彩使用纪律

- **一切颜色从 `MaterialTheme.colorScheme` 取**，不硬编码 hex。UI 表面色（背景、前景、图标、分割线、进度）一律走 token。
- **颜色角色分工（2026-12-09）：**
  - `primary` 只负责品牌与主操作（wordmark、发送/接受等按钮）；
  - **选中态、导航、分组标题、行前导图标、星标、成功勾选、强调值（含选择器行尾当前值）**统一走 `tertiary` / `tertiaryContainer` 家族，让导航、设备选中、设置图标和分组标题读成同一套强调色；
  - `secondary` 保留作中性辅助色，目前 UI 中未用于强调（不要再拿它承担主操作或选中态）；
  - `error` 负责失败与破坏性操作；
  - `onSurfaceVariant` 负责副标题、次级说明、未激活图标。
- 成功态禁止写成 `primary`，统一走 `tertiary`（参考 `FileProgressRow` 的 DONE 勾选）。
- Monochrome scheme 是真中性、手工校验过对比度的——任何地方都不能产生"黑底黑字"。
- **动态颜色过渡**（非选中态，如滚动带、scrim 淡入）也走 §3.3 的 float 进度 + lerp；`animateColorAsState` 同样是陷阱（见下）。
- 透明度弱化沿用语义色与既有 alpha 值，不新增散落的 `0.xxf` 魔法数；确需新透明度时收进具名常量并注明用途。
- **裸色的白名单**——只有这三种场景允许 `Color.White`/`Color.Black`/`Color(0xFF…)`，其余一律违规：
  1. **品牌资产**（如 `AppLogo.kt` 的 logo 渐变色）——固定品牌标识，不随主题变化。
  2. **物理约束面**（如 `QrCode` 的黑点白底）——QR 码读取得靠高对比黑/白，跟主题无关。
  3. **独立窗口的特殊背景**（如全屏媒体查看器的黑底 + light glyph）——这是视觉语义（"你在看图"），不是主题表面；必须写注释说明理由。

> **判断标准：** 如果把 Minus/Mono/Material You 任一 scheme 换上去，这个颜色还应该不变——那它就属于上面三类之一；否则它必须从 `colorScheme` 取。

### 3.3 所有动态颜色过渡：float 进度 + lerp（关键陷阱）

> **这个工程里所有颜色过渡——选中/激活换色，以及滚动/scrim 一类的状态过渡——禁止用 `animateValueAsState` 和 `animateColorAsState`。**

原因：compose-multiplatform 1.13.0-alpha01 的 `animateValueAsState`（配 `Color.VectorConverter`）在目标变化后**永远停在首次组合值**——选中态会"冻结"在未选中色，是"选中却显示未选中颜色"错乱的根因。`animateColorAsState` 是同一个 API 的语法糖（内部就是 `animateValueAsState` + Color converter），**一样的坑**。

历史上中招的地方：DeviceCard、MinusLeadingIcon、侧导航选中圆、`LsexPinnedTopBar` 滚动带。它们一开始都写成 `animateColorAsState`，后来在某个 scheme 下发现"选中/滚动了却不变色"，才统一改到下面的模式。

**正确模式**：单一 `animateFloatAsState` 进度 + `lerp` 驱动每个颜色/形状：

```kotlin
val selectedProgress by animateFloatAsState(
    targetValue = if (isSelected) 1f else 0f,
    animationSpec = tween(250),
)
val container = lerp(scheme.surfaceContainer, scheme.tertiary, selectedProgress)
val content   = lerp(scheme.onSurface, scheme.onTertiary, selectedProgress)
```

单一进度驱动全部颜色属性，**不会属性间错拍**。形状不参与这个进度（表面圆角恒为 36dp，见 §6）。非选中态的例子（滚动带、透明→实色）同构：

```kotlin
// 滚动时从透明背景 lerp 到 surfaceContainer，加一条分割线淡入
val bandProgress by animateFloatAsState(
    targetValue = if (scrolled) 1f else 0f,
    animationSpec = tween(200),
)
val bandColor = lerp(containerColor, scheme.surfaceContainer, bandProgress)
val dividerAlpha by animateFloatAsState(if (scrolled) 1f else 0f, tween(200))
```

已应用于 DeviceCard、MinusLeadingIcon（选中态）；侧导航选中圆、`LsexPinnedTopBar` 滚动带（状态过渡）。新增任何颜色过渡都走这条路。

---

## 4. 字体与文案

- 全部 `Google Sans Flex` **静态实例**（不用 variable font——Android 上 variable 只渲染默认实例，忽略字重和 ROND 轴）。
- text 系列：`wdth 100 / ROND 35`；display 系列：`wdth 118 / ROND 100`；opsz 固定 18。
- **Wordmark** 用与页面标题相同的 display cut（`wdth 118 / ROND 100`，`headlineSmall` 的字体），"Ex" 用合成斜体。condensed cut（`wdth 80`）已弃用（2026-12-02：标题要跟下方设备名一样是扁宽的字体）。
- **每一个样式（base + emphasized）都显式设成 GS Flex**，emphasized = 同 cut 强一档字重。历史上漏了 emphasized 档，导致组头/导航/强调按钮回退到平台字体。
- `FontFamily` 身份必须 `remember` 稳定——每次重组重建会重新测量所有文本（曾导致设置页卡顿）。

### 4.1 字号只用 token（Size tokens only）

**字号一律走 M3 Expressive 的 typography token，禁止任何地方手写 `fontSize = ...` / `.sp` 值。**

- 尺寸来源是 `Theme.kt` 的 `expressiveTypography()`：它以 `Typography()`（M3 默认 size/lineHeight token）为基底，**只 override fontFamily + fontWeight**，不动 size/lineHeight。也就是说 base + emphasized 共 30 个样式的字号，全部继承 M3E 规范值，本应用不覆盖。
- 业务代码取字号只有两种合法方式：
  1. **显式引用 token**：`Text("…", style = MaterialTheme.typography.bodyMedium)`；
  2. **放进会注入 token 的组件 slot**：`title = {}`、按钮内容、`LsexSegmentedItem` 的 label 等——宿主组件通过 `LocalTextStyle` 已经把正确的 typography 传下来，`Text` 不写 `style` 也会继承。
- **违规**：`fontSize = 16.sp`、`TextStyle(fontSize = …)`、`copy(fontSize = …)`、平台树里的 `setTextSize`。任一形式都会让该处字号脱离 token，成为和相邻文本不一致的漂移。
- 平台 Toast / Notification 文本不在此列——它们的字号由系统控制，本就不归 Compose typography 管。

> **判断标准：** 全仓库 `fontSize` / `TextStyle(` / `lineHeight` 的手写命中应为 **0**。发现一处就当漂移处理，改回 token 或塞进会注入 token 的 slot。这与 §1 的圆角纪律同构：**一个手敲的数字几乎一定是漂移，不是一个设计决策。**

### 4.2 文案与本地化

- 所有用户可见文案（含 `contentDescription`、菜单项、选项标签）走 `UiStrings` / `LocalStrings.current`；不得在 composable 里硬编码中文或英文句子。
- 新增文案：在 `UiStrings` 增加 getter（英文 fallback），并同步简体中文、繁体中文翻译表；西班牙语表若维护完整也要补。占位符格式保持一致。
- `UiStrings` 是 value map 而不是 data class（规避 JVM 255 参数限制），不要改回 data class。
- 数值/单位格式化复用现有 helper（如 `formatSize`），不在页面内重复造。

---

## 5. 组件与工程规则

### 5.1 组件层边界（单入口）

| 层 | 位置 | 放什么 |
|---|---|---|
| 官方通用封装 | `ui/Expressive.kt` | 按钮、菜单、可展开区、顶栏/页头、连接式按钮组、`bouncy*Spring` |
| 应用自有组件 | `ui/App.kt` 的 `Lsex*` / `Minus*` 组件区 | `LsexSegmentedItem`、`MinusNavRow`、`MinusSwitchRow`、`MinusPickerRow`、`MinusTile`、`MinusLeadingIcon`、`PillChevron`、`LsexCheckbox`、`InfoChip` 等 |
| 页面 | `ui/App.kt` 各页面 composable | 只组合上述组件与布局，不重写行/按钮/菜单 |

- 页面层不得直接 new 裸 `Button` / `OutlinedButton` / `IconButton` / `DropdownMenu` / `DropdownMenuItem` / `SegmentedListItem` / `Switch`；`TextButton` 无容器形态，豁免。
- 不新增第二套菜单、按钮、列表行封装来绕开现有组件层。
- 私有颜色 / 圆角 / 尺寸 helper 只允许留在 token 区或组件层，禁止散落在业务 composable 里。

### 5.2 组件与 API 取证

1. 依赖是 **Compose Multiplatform 的 `org.jetbrains.compose.material3:material3`**，不是 `androidx.compose.material3`；版本以 `gradle/libs.versions.toml` 解析结果为准（当前 `1.13.0-alpha02`）。两边的 API 表面、实验标记、默认值都可能不同，不能凭 androidx 版的记忆写参数名或默认值。
2. 引入新组件、新参数、新变体，或要依赖测量/裁剪/默认值行为时，先查**与当前版本一致的 sources jar / AAR**；结论写进调用处或封装层的 KDoc（库坐标 + 版本 + 类/函数 + 关键结论）。
3. 升级 material3 / compose 后旧结论作废，必须复核。重点易变项：
   - `Button` / `OutlinedButton` / `IconButton` 的 `shapes`（带 morph）与 `shape`（静态）重载；
   - `DropdownMenuPopup` / `DropdownMenuGroup` / 选择态菜单项的 experimental 状态与命名；
   - `SegmentedListItem` 及其 `ListItemShapes` 形态插值前提（整套形状必须同族 `RoundedCornerShape`）。
4. 官方组件优先；Google 没有等价能力才自建，且自建组件必须收在组件层，并说明为什么官方组件做不到。

### 5.3 组件总表

组件层在 `ui/Expressive.kt`，是对 M3 Expressive 官方组件的薄封装，**统一了官方默认值与本应用 token 的冲突**。

| 组件 | 作用 / 关键几何 |
|---|---|
| `LsexButton` / `LsexOutlinedButton` | 官方 expressive 按钮 + press morph，shapes 走 `ButtonDefaults.shapes()` |
| `LsexIconButton` | 官方 expressive icon button，shapes 走 `IconButtonDefaults.shapes()` |
| `LsexSegmentedItem` | **本应用列表行**，包 `SegmentedListItem`，按 index/count 给组位置形状，按 leading 有无切 content padding |
| `LsexListTile` | 文本 slot 便捷封装（headline + supporting） |
| `LsexMenuGroup` / `LsexMenuPopup` / `LsexMenuItem` / `LsexMenuDivider` | 菜单。气泡 36dp（`LsexMenuContainerCorner`），项 inset 4dp → 项外角 32dp（同心），项间缝 12dp；`LsexMenuPopup` 由 `LsexMenuPositionProvider` 定位：挂在触发控件下方 8dp、末端对齐、不出窗口 |
| `LsexExpandableSection` | 可展开分组，自带高度动画 |
| `LsexPinnedTopBar` / `LsexPageHeader` / `LsexPageTitle` | 根页顶栏 / 页头 / 页标题 |
| `LsexSubPageScaffold` / `LsexTopBarBackButton` | 整屏子页骨架：官方 `LargeFlexibleTopAppBar` 大号可折叠标题（展开 `displaySmall`）+ 圆形底板返回按钮（`surfaceContainerHighest` / `onSurfaceVariant`） |
| `LsexWordmark` | 主页面标题槽里的 wordmark |
| `LsexNavBar` / `LsexSideNavBar` | 底部导航（官方 `ShortNavigationBar`）/ 宽屏侧边导航（官方 `VerticalFloatingToolbar`） |
| `PillChevron` | 竖向 30×42dp 胶囊 chevron（`RoundedCornerShape(percent = 50)`，真药丸），放可展开分组的 trailing |
| `MinusLeadingIcon` / `MinusLeadingIconSpaced` | 前导圆 chip（40dp 底 + 20dp glyph），同心 inset |
| `MinusTile` | 静态卡片/面板容器（不可点） |
| `MinusNavRow` / `MinusSwitchRow` / `MinusPickerRow` | 设置页导航行 / 开关行 / 气泡选择器行 |
| `LsexConfirmDialog` | 破坏性操作确认对话框 |
| `LsexCheckbox` | 媒体网格/列表同心圆形复选框 |
| `InfoChip` | 信息小 pill（CircleShape，labelMedium） |

**菜单同心**是同心规则的一个完整实例：气泡 36dp，菜单项的水平 inset 4dp（库自己的 `DropdownMenuSelectableItemPadding`），所以菜单项外角 = `lsexInnerCorner(36, 4)` = 32dp，项间缝用 12dp（而非官方的"方角 inside 圆气泡"）。

> 菜单项的**垂直**间隙原本是组的 2dp（官方 `DropdownMenuGroupVerticalPadding`），2dp 下 32dp 的项外角与 36dp 的气泡弧在垂直方向错心 2dp（选中的药丸会贴住气泡上下边，而两侧留 4dp）。所以菜单组统一额外加 2dp（`LsexMenuVerticalCompensation`），垂直间隙正好 4dp，与水平 inset 一致——**所有菜单**（可选中/动作）两轴都同心。

### 5.4 按钮与按压 morph

1. 容器型按钮一律走封装：`LsexButton` / `LsexOutlinedButton` / `LsexIconButton`（内部传官方 `shapes`，按下才有 M3E 形状 morph）。
2. 直接调用官方 `Button` / `OutlinedButton` / `IconButton` 并传静态 `shape` 视为违规：只有涟漪，没有 morph。
3. `TextButton` 无容器形态，可直用（如确认对话框的取消按钮）。
4. 相连 ToggleButton 组用官方 `ButtonGroupDefaults.connected*ButtonShapes()`（参考 `QuickSaveConnectedGroup`、`MinusThemeModeGroup`），不手拼首/中/尾形状。
5. 不手写按压缩放 / 变色动画；按下反馈只用官方涟漪 + morph。
6. 按钮内图标尺寸与间距用官方 token（`ButtonDefaults.IconSize`、`ToggleButtonDefaults.IconSize` / `IconSpacing`），不手敲 dp。

### 5.5 菜单与选择器

1. 所有弹出菜单走 `LsexMenuPopup` + `LsexMenuGroup` + `LsexMenuItem` / `LsexMenuDivider`；禁止裸 `DropdownMenu` / `DropdownMenuItem`。
2. 选中项传 `selected = true`（走 `SelectableDropdownMenuItem` 的 `tertiaryContainer` / `onTertiaryContainer` 选中色），并在 trailing 放 Check 图标（保持本 app 现有约定）；点击后关闭菜单并提交。
3. 菜单宽度由 `LsexMenuPopup` 统一约束 140–280dp，调用点不重复 `widthIn`。
4. 选择器行（`MinusPickerRow`）行尾显示当前值：`labelLarge` + `tertiary` + 单行省略；点击弹出气泡菜单，当前项带勾选。
5. 多段菜单用 `LsexMenuDivider` 分段，不拆成多个气泡组。
6. **菜单挂在触发控件下方，与控件末端对齐**：`LsexMenuPopup` 必须写在包住触发控件的那层 `Box` 里（锚点 = 该 `Box` 的边界，气泡由 `LsexMenuPositionProvider` 定位）：气泡顶边距控件底边 `LsexMenuAnchorGap` = 8dp，气泡**末端边**（LTR 为右边）与控件末端边对齐，四周再留 `LsexMenuWindowMargin` = 8dp 不出窗口；下方放不下时翻到上方，缩放动画从朝向控件的角展开。禁止把气泡锚在手指按下点（那样气泡会压住按钮，宽气泡还会从屏幕右缘探出去），也禁止各调用点自己写 `PopupPositionProvider`。
7. **长菜单必须能滚**：选项多的菜单（如语言选择器）用 `LsexMenuGroup(scrollable = true)` + `LsexMenuPopup(maxHeight = …)`；滚动挂在内层 Column，36dp 气泡背景保持完整不跟着滚。`maxHeight` 取窗口高度的一半左右（夹在 240–480dp）。
8. **菜单必须压暗背景，幅度与弹窗一致（0.6）**：气泡是独立 Popup 窗口，自身没有 scrim，scrim 也不能画在锚点旁边（会被裁剪到所在的行/顶栏）。遮罩由 app 根部的 `LsexMenuScrimLayer(menuScrim)` 统一绘制（`LsexMenuScrimState` + `LocalLsexMenuScrim` 由 `AppScaffold` 提供），必须留在根容器最后一个子节点，才能盖住所有页面/底栏又位于气泡窗口之下；`LsexMenuPopup` 只负责在展开时登记、收起时释放。alpha 用 float 进度（`animateFloatAsState`）+ `scrim` 色，禁止 `animateColorAsState`（§3.3）。新宿主（不含 `AppScaffold` 的）必须自己提供 `LocalLsexMenuScrim` 并挂 `LsexMenuScrimLayer`，否则菜单没有遮罩。

### 5.6 对话框、底部面板与导航

1. 常规对话框用官方 `AlertDialog`；破坏性确认统一 `LsexConfirmDialog`（确认 `LsexButton` + `error` 色，取消 `TextButton`），不各写一套。
2. 底部面板用官方 `ModalBottomSheet` + `rememberModalBottomSheetState(skipPartiallyExpanded = true)`（参考 `TransferSheet`、`InputSettingsSheet`）。
3. **整屏子页必须做成 `Nav.kt` 的路由**（`AppRoute` / `SettingsRoute`，`@Serializable` `NavKey`），不得用 `Dialog` 或页内布尔开关模拟整屏页；独立窗口特例（媒体查看器）除外，并在调用处说明理由。
4. 页面导航与边缘返回走 miuix `NavDisplay` + `entry(swipeDismiss = …)`；`swipeDismiss` 方向必须在 builder 外读成普通值再传入；根页固定 `NavSwipeDirection.None`。
5. 设置页的二级页面是独立的 `SettingsRoute` entry，每个页面自带不透明背景与自己的 `LazyListState`，不要把所有二级页塞进一个 `LazyColumn` 用 `if` 切换。

### 5.7 顶栏与页面骨架

1. 根页面（Home / Send / Settings / Input）用 `LsexPageHeader` / `LsexPinnedTopBar`（设置页与主页面通过 `App.kt` 的 `PageHeader` 便捷包装调用）；标题用 `LsexPageTitle`，主页面 wordmark 用 `LsexWordmark` 放进同一个 title 槽。整屏子页（带返回按钮的设置二级页、LinkPage、PickerScreen、ShareApp）一律用 `LsexSubPageScaffold`：官方 `LargeFlexibleTopAppBar` 大号标题（展开 `displaySmall`、滚动收起为单行）+ 圆形底板返回按钮（同 ETA 的 `EtaScaffoldPage`）。禁止页面自绘标题行或返回按钮。
2. 子页返回按钮固定为 `LsexTopBarBackButton`（`surfaceContainerHighest` 圆形底板 + `onSurfaceVariant` `Arrow_back`，`contentDescription = strings.back`）；操作按钮放 `actions` 槽，纯图标 + 本地化 `contentDescription`。
3. 状态栏区域由 `LsexPinnedTopBar` / `LsexSubPageScaffold` 内的 `LargeFlexibleTopAppBar` 统一负责；页面不再重复加状态栏 padding。
4. 根页页头标题区 `heightIn(min = 48.dp)` 对齐触摸靶；子页大标题与返回按钮由 `LargeFlexibleTopAppBar` 自身保证展开/收起不跳动。
5. 根页滚动后的底色过渡与 hairline 由 `LsexPinnedTopBar` 内部处理（float 进度 + lerp）；子页顶栏与页面共用同一底色（同 ETA），随滚动收起/展开，页面把 `innerPadding` 顶部交给滚动内容（LazyColumn `contentPadding` 或首个 `Spacer`）即可。

### 5.8 加载与进度

1. 不定量加载（搜索、连接、保存等）用 `ContainedLoadingIndicator`；尺寸沿用现有 18 / 20 / 24dp 档位（`Modifier.size(...)`），禁止手搓旋转/脉冲动画。
2. 传输进度用 `TransferProgressBar`：默认实心 `LinearProgressIndicator`；**仅 `TransferStatus.VERIFYING` 用 `LinearWavyProgressIndicator`**（项目既定规则，不要统一改成波浪）。
3. 下拉刷新用官方 `PullToRefreshDefaults.LoadingIndicator`。
4. 确定进度传 `progress = { … }` lambda 重载；不在进度条上叠自绘动画。
5. 不使用 `CircularProgressIndicator`（当前全仓零使用；确需新形态先对齐 M3E 指示器规范并在组件层封装）。

### 5.9 图标

1. 统一使用 `MaterialSymbols.Outlined` / `MaterialSymbols.OutlinedFilled`；不混用其他图标包，也不用 emoji 充当图标。
2. 装饰性图标 `contentDescription = null`；承载动作或状态的图标给本地化描述（`strings.*`）。
3. 图标尺寸走默认值或官方 token（`ButtonDefaults.IconSize`、`ToggleButtonDefaults.IconSize`、`MenuDefaults.LeadingIconSize` 等）；行前导图标固定走 `MinusLeadingIcon`（40dp 圆底 + 20dp glyph）。
4. 图标颜色从 `colorScheme` 取；跟随所在容器内容色时不要写死 tint。

---

## 6. 动效（Motion）

- 主题级：`MotionScheme.expressive()`；默认使用官方组件自带动效与 `MaterialTheme.motionScheme`。
- 弹簧（`Expressive.kt`）：统一走**官方 M3 Expressive `ExpressiveMotionTokens` 的 fast spatial 弹簧**——`damping 0.6 / stiffness 800`（spring 里最快的 bouncy 档）。
  - `bouncyFloatSpring` / `bouncySizeSpring` / `bouncyOffsetSpring` / `bouncyDpSpring` 全部落到这一组官方 token 值。
  - 这四个函数**保持非 composable**：调用点含 `LsexExpandableSection` 默认参数、`Modifier.animateContentSize`、`animateItem(placementSpec=…)`，拿不到 `MaterialTheme.motionScheme`（那是 `@Composable`），所以在 `Expressive.kt` 里镜像 token 常量，注释标明来源。
  - 历史：早期是手调 `0.62 / 0.72 @ StiffnessMediumLow(400)`，2026-11-21 收敛到官方 token，API 与调用点不变。
  - 禁止在业务代码另写手调 `spring(...)`。
- 强调 easing：`LsexEmphasizedEasing = CubicBezier(0.2, 0, 0, 1)`，当前用于媒体查看器的进入/退出（`tween(260)` / `tween(200)`）。
- 底部导航显隐（App 根布局 `AnimatedVisibility`）：出现 `fadeIn(tween(180)) + slideInVertically(tween(220))`，消失 `fadeOut(tween(120)) + slideOutVertically(tween(160))`。
- 传输胶囊 / 恢复胶囊：出现用 `bouncyFloatSpring()` 缩放 + `bouncyOffsetSpring()` 上移 + `fadeIn(tween(160))`，消失 `scaleOut/fadeOut(tween(160))`。
- 状态颜色过渡统一 `tween(250)`（见 §3.3）；禁止 `animateColorAsState`。
- 折叠展开用 `LsexExpandableSection`（高度走 `bouncySizeSpring`，透明度走官方 effects spec）。
- 品牌/形态动画（如 `MinusSwatch` 的低弹性 spring）是刻意例外，必须在 KDoc 写明理由，不得扩散到常规过渡。
- 新增长时长或曲线时，优先复用官方 token 或既有常量；确需新值，收进组件层单一出处并写明理由。
- **启动不播动画、也不显示任何图形（2026-12-10，用户定案）**：开屏 = 一块主题底色，**什么都不画**。Android 系统的 splash 窗口无法关闭（12+ 强制存在），所以：`windowSplashScreenAnimatedIcon` 指向**空 drawable** `@drawable/splash_icon_empty`（删掉这条 item 不等于空白——系统会回退到 App 桌面图标），`windowSplashScreenAnimationDuration` 已删，`MainActivity` 用 `setOnExitAnimationListener { it.remove() }` 一刀切掉系统退场过渡；Compose 侧的 `SplashOverlay` 已整段删除（桌面端同样不播）。**别再加回任何形式的启动动画/静态 logo/"splash 停留等引擎"**——引擎 `start()` 已挪到 `Dispatchers.Default`，启动画面在第一帧绘出时即消失。

> **选中态：** 颜色过渡由单一 float 进度 + lerp 驱动（见 §3.3）。**形状不跟着变**——圆角始终是 36dp，只有颜色/内容色在变；凡是靠"选中就变圆"的手法（旧的 DeviceCard 36→50dp 药丸）都已退役，它会让选中的卡比旁边的卡明显更圆。
>
> 例外：
> - **媒体网格的选中缩略图**四角从 36dp 收到 `MediaTileSelectedCorner`（`MediaTileBadgeInset + MediaTileBadgeSize / 2` = 6 + 11 = **17dp**），使四角弧与右上角 22dp 选中勾圆徽章同心（弧心 = 徽章圆心，距角 17dp）。
> - `MinusSwitchRow` 的开启态会把整行圆角收到 36dp（见其 KDoc，属既有实现）；新增组件不要模仿这种"选中变圆"，除非有明确设计确认。

---

## 7. 布局与响应式

- 页面级水平 padding：16dp（卡片距屏边 16dp 一类，以各页实测为准，改动时用 UI Automator 核）。
- 行内边距：有前导 chip 的行走同心 inset，无前导走 16dp。
- **行尾光学对齐（16dp 线是墨迹边，不是盒子边）**：行尾值是文字、行尾箭头是图标，两者的"边"必须落在同一条 16dp 线上。
  - 文字：字墨即边，`LsexRowEndInset` = 16dp，直接对。
  - 图标：Material Symbols 字形不铺满 24dp 盒子——`chevron_right` 墨迹止于盒子 616/960 处（右留 8.6dp），`expand_more` / `expand_less` 止于 720/960（右留 6dp）。按盒子排会多缩 8.6dp：1080px 屏实测值文字右边缘 994px、箭头墨迹 972px，差 22px。
  - 因此行尾图标一律走 `LsexTrailingIcon(icon, tint, bearing)`，按字形右留白把盒子右移，让墨迹落到 16dp 线（与 `PillChevron` 的胶囊边、值文字、前导 chip 同一列）。位移量 < 16dp 行尾内边距，不裁切、不改触摸靶。
  - 新增行尾图标时：先确认字形在 960 视口中的最大 x，`bearing = 24 × (1 − maxX/960)`，登记为常量再引用，别手敲 `offset`。
- 卡片/面板内 padding 常见 16dp（水平）/ 12dp（垂直），是同心公式的常见 inset 来源。
- 列表 `LazyColumn` 用 `Arrangement.spacedBy(0.dp)`，间距由 item 自带 bottom padding；组间距 22dp、组内 2dp。
- 宽屏判定单源：`App.kt` 根布局 `BoxWithConstraints` 的 `maxWidth >= 840.dp`（`wide`）；页面不得自设断点。
- 滚动页底部为悬浮导航/传输胶囊预留 `LsexFloatingBarClearance`（128dp），不得让最后一行被浮层遮住。
- 系统栏 inset 统一由 `LsexPinnedTopBar`（根页）或 `LsexSubPageScaffold` 内的 `LargeFlexibleTopAppBar`（子页）处理；其他方向用官方 `windowInsetsPadding`，不手写状态栏高度。
- 长文本必须 `maxLines` + `TextOverflow.Ellipsis`（标题、行尾值、文件名），避免挤坏行布局。

---

## 8. 可访问性与交互

1. 图标按钮必须有可读的本地化 `contentDescription`；纯装饰图标为 `null`。
2. 整行可点/可切换时，内部 `Switch` / `Checkbox` 传 `onCheckedChange = null`，由行本身承载交互语义，防止双触发。
3. 可点击元素保持 ≥ 48dp 触摸靶；不得靠缩小点击区换视觉。
4. 选中/开关/禁用态至少有一种非颜色差异（勾选图标、开关滑块、形状等），不单靠颜色传达状态。
5. 破坏性操作按钮用 `error` 色并配明确文案；确认对话框必须提供取消路径。

---

## 9. 禁止清单（评审直接打回）

1. 白名单之外的 `Color(0xFF…)` / `Color.White` / `Color.Black`。
2. `fontSize = …sp`、手写 `TextStyle`、手写 `lineHeight`。
3. 手敲 dp 圆角；嵌套圆角不走 `lsexInnerCorner`。
4. `animateValueAsState` / `animateColorAsState`。
5. 页面层直接使用裸 `Button` / `OutlinedButton` / `IconButton` / `DropdownMenu` / `DropdownMenuItem` / `SegmentedListItem` / `Switch`（非分组内联表单开关例外，见 §2.4）。
6. `LsexSegmentedItem` 的 leading 槽放裸 `Icon`。
7. 用 `Dialog` 承载整屏子页；页面内自绘标题栏或返回按钮。
8. 手搓加载指示器；把传输进度条改成波浪（`VERIFYING` 除外）。
9. 业务代码硬编码用户可见文案（含 `contentDescription`）。
10. 页面内自设宽屏断点或私有颜色/圆角/尺寸 helper。
11. 常规过渡另写 `spring(...)` / 自定义 `tween` 而不登记理由。
12. 新增第二套菜单/按钮/列表行封装绕过组件层。

---

## 10. 改动前检查清单

新增或修改任何 UI 前，过一遍：

- [ ] 圆角是不是只有 36dp（表面）/ 4dp（接缝）/ 50dp（选中药丸）？有没有手敲的 dp 圆角 = 漂移？
- [ ] 单行文字的行是不是 72dp 高、36dp 角（= 胶囊）？行高与圆角半径是不是还绑着？
- [ ] 嵌套的子表面圆角是否过了 `lsexInnerCorner`？
- [ ] 前导图标是否骑在圆 chip 上（不是裸 Icon）？chip/ avatar 是否与行角弧同心？
- [ ] 用 `offset` 做同心平移时，是否用实测像素验证了弧心重合？
- [ ] 颜色是否全部来自 `MaterialTheme.colorScheme`？裸色（`Color.White/Black`、`Color(0xFF…)`）是否落在 §3.2 白名单三类（品牌资产 / 物理约束面 / 独立窗口特殊背景）之内，且写了注释？
- [ ] 颜色角色分工是否正确（`primary` 品牌/主操作，`tertiary` 选中/强调/成功，`error` 失败/破坏性）？
- [ ] 任何颜色过渡（选中/激活换色，以及滚动/scrim 状态过渡）是否用了 float 进度 + lerp（**绝不用 `animateValueAsState` / `animateColorAsState`**）？
- [ ] 列表组是否用 `LsexSegmentedItem` + `spacedBy(0)` + 每项自带 padding？行形状是否走 `minusGroupShape` / `historyTileShape`？
- [ ] 容器按钮是否走 `LsexButton` / `LsexOutlinedButton` / `LsexIconButton`（`TextButton` 可直用）？
- [ ] 菜单是否走 `LsexMenuPopup` / `LsexMenuGroup` / `LsexMenuItem`？选择器是否为气泡菜单？
- [ ] 字体是否显式设了 GS Flex（含 emphasized 档）？
- [ ] 字号是否走 typography token（`MaterialTheme.typography.*` 或注入 token 的组件 slot）？有没有手写的 `fontSize = …sp` / `TextStyle(fontSize…)` = 漂移（见 §4.1）？
- [ ] 用户可见文案（含 `contentDescription`）是否走 `UiStrings`，新 key 是否有英文 fallback 与简/繁中文？
- [ ] 图标是否有本地化 `contentDescription`（装饰性为 `null`）？
- [ ] 整屏页是否走 `Nav.kt` 路由；根页页头是否走 `LsexPageHeader`，整屏子页是否走 `LsexSubPageScaffold`？
- [ ] 加载/进度是否用既有组件；是否只有 `VERIFYING` 用波浪进度条？
- [ ] 动效是否复用现有 spring / easing；新例外是否有 KDoc 理由？
- [ ] 长文本是否有 `maxLines` + `Ellipsis`；底部是否预留 128dp 浮层避让？
- [ ] 新引入的官方 API 是否按当前 material3 版本取证，结论是否写进 KDoc？

---

## 11. 源码索引

| 想了解 | 去看 |
|---|---|
| 圆角 token、同心公式、字体、scheme 选择 | `shared/.../theme/Theme.kt` |
| Minus / Mono 色板定义、`minusColorScheme` | `shared/.../theme/MinusSchemes.kt` |
| 组件层（按钮/菜单/折叠/顶栏/页头） | `shared/.../ui/Expressive.kt` |
| 组几何 token、`LsexSegmentedItem`、`MinusLeadingIcon`、`Minus*` 行组件 | `shared/.../ui/App.kt`（`Minus*` / `Lsex*` 组件区） |
| 页面代码、加载/对话框/底部面板 | `shared/.../ui/App.kt` |
| 路由与返回 | `shared/.../ui/Nav.kt`、`shared/.../ui/NavCornerRadius.kt` |
| 本地化文案 | `shared/.../ui/UiStrings.kt` |
| 选中态 lerp 实例 | `App.kt` 的 `DeviceCard`、`MinusLeadingIcon` |

> 路径前缀 `shared/.../` = `shared/src/commonMain/kotlin/dev/kurokawa/localsend/expressive/`。
