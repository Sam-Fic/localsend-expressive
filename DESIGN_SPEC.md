# LocalSend Expressive 设计规范

> 本文档是 LocalSend Expressive（LSEx）视觉与交互设计的**唯一权威来源**。任何 UI 改动都应遵循这里的 token、几何与规则；若某处代码与本规范冲突，以本规范为准，并修正代码。
>
> 规范不是凭空约定，而是从代码里提炼出来的——每条规则都对应真实的 token 或组件。改动设计前先读这一份，别靠猜或靠记忆。

---

## 0. 一句话总纲

LSEx 是一个**刻意做得比 Material 3 默认更大、更软、更圆**的 Material 3 Expressive 应用。它的一致性来自一套很小的 token（**一个大圆角** + 一个接缝 + 一个选中药丸 + 一个同心公式），以及"所有嵌套都过同一个公式"的纪律。**任何手写 dp 圆角、任何绕过公式的嵌套，几乎一定破坏了同心。**

---

## 1. 圆角尺度（The corner scale）

这是整套设计最重要的部分。**只有一个大圆角，一个接缝，和一个公式。**

### 1.1 单一 tier

| Token | 值 | 用途 |
|---|---|---|
| `LsexCornerCard` | **36dp** | **所有**表面：列表行、列表组外角、独立卡片、tile、面板、sheet、菜单气泡。对应 M3 的 `Shapes.extraLarge`。 |
| `LsexCornerSeam` | **4dp** | **同一组**内两段相接处的内角（对应 M3 `CornerExtraSmall`）。 |
| `LsexSelectedPillCorner` | **50dp** | 单行导航/工具条药丸的"全圆"目标（瞬态，不参与嵌套同心）。**多行卡片不用**。 |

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
| 卡片 36dp | 16dp（行内边距） | QR 底板 → **20dp** |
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
- "Your device" 卡 56dp avatar：卡角 36dp → 弧心 (36,36)。`padding(18)` + `offset(-10,-10)` 把 avatar 圆心从 (46,46) 移到 (36,36)，正好落在弧心上。

> **组内中间行的例外：** 组内的行是 4dp 内角，没有 36dp 的大弧可对齐——它们的 chip 只是沿用同一个 16dp inset，保持整列 chip 对齐，不谈"同心"。同心的说法只对**组首/组尾/独立行**成立（那里才有 36dp 的大圆角）。

**(b) 用位置平移把元素"推"到弧心上**

当一个元素是内容流里的一行（不是前导 slot），且需要与卡片某个角弧同心时，用 `Modifier.offset` 平移，使其弧心落到外层弧心。

> **注意**：这一手法只在元素**在卡片内**时才有意义。"Your device" 卡的 IP/Port/Protocol chips 现已移到卡片**外**（卡片下方的独立一行，Ernest 2026-11-21），不再对卡片弧心做同心 offset，此处的 `offset(14,-6)` 已删除。若日后有卡片内的内容流行需要同心，仍按此法。

> 验证同心时**用 UI Automator 取实测像素边界**（420dpi 设备 1dp = 2.625px），算 `圆心 = 顶点 + 半径` 是否重合，不要靠眼睛或假设尺寸。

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

### 2.3 前导图标：骑在圆 chip 上

设置页、History 头行、History 条目行的图标都**不裸放**，而是骑在 40dp 圆形底板（`MinusLeadingIcon`）上，20dp glyph，与所在行前导圆角同心。新增列表行时，前导图标一律走这个 chip，别放裸 `Icon`。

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
- **颜色角色分工（2026-12-09）：** `primary` 只负责品牌与主操作（wordmark、发送/接受等按钮）；**选中态、导航、分组标题、行前导图标、星标、成功勾选**统一走 `tertiary` / `tertiaryContainer` 家族，让导航、设备选中、设置图标和分组标题读成同一套强调色。`secondary` 只作中性辅助（如速率徽章）。
- Monochrome scheme 是真中性、手工校验过对比度的——任何地方都不能产生"黑底黑字"。
- **动态颜色过渡**（非选中态，如滚动带、scrim 淡入）也走 §3.3 的 float 进度 + lerp；`animateColorAsState` 同样是陷阱（见下）。
- **裸色的白名单**——只有这三种场景允许 `Color.White`/`Color.Black`/`Color(0xFF…)`，其余一律违规：
  1. **品牌资产**（如 `AppLogo.kt` 的 logo 渐变色）——固定品牌标识，不随主题变化。
  2. **物理约束面**（如 `QrCode` 的黑点白底）——QR 码读取得靠高对比黑/白，跟主题无关。
  3. **独立窗口的特殊背景**（如全屏媒体查看器的黑底 + light glyph）——这是视觉语义（"你在看图"），不是主题表面；必须写注释说明理由。

> **判断标准：** 如果把 Minus/Mono/Material You 任一 scheme 换上去，这个颜色还应该不变——那它就属于上面三类之一；否则它必须从 `colorScheme` 取。

### 3.3 所有动态颜色过渡：float 进度 + lerp（关键陷阱）

> **这个工程里所有颜色过渡——选中/激活换色，以及滚动/scrim 一类的状态过渡——禁止用 `animateValueAsState` 和 `animateColorAsState`。**

原因：compose-multiplatform 1.13.0-alpha01 的 `animateValueAsState`（配 `Color.VectorConverter`）在目标变化后**永远停在首次组合值**——选中态会"冻结"在未选中色，是"选中却显示未选中颜色"错乱的根因。`animateColorAsState` 是同一个 API 的语法糖（内部就是 `animateValueAsState` + Color converter），**一样的坑**。

历史上中招的地方：DeviceCard、PillNavItem、MinusLeadingIcon、侧导航选中圆、`LsexPinnedTopBar` 滚动带。它们一开始都写成 `animateColorAsState`，后来在某个 scheme 下发现"选中/滚动了却不变色"，才统一改到下面的模式。

**正确模式**：单一 `animateFloatAsState` 进度 + `lerp` 驱动每个颜色/形状：

```kotlin
val selectedProgress by animateFloatAsState(
    targetValue = if (isSelected) 1f else 0f,
    animationSpec = tween(250),
)
val container = lerp(scheme.surfaceContainer, scheme.primary, selectedProgress)
val content   = lerp(scheme.onSurface, scheme.onPrimary, selectedProgress)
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

已应用于 DeviceCard、PillNavItem、MinusLeadingIcon（选中态）；侧导航选中圆、`LsexPinnedTopBar` 滚动带（状态过渡）。新增任何颜色过渡都走这条路。

---

## 4. 字体（Typography）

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

---

## 5. 组件（Components）

组件层在 `ui/Expressive.kt`，是对 M3 Expressive 官方组件的薄封装，**统一了官方默认值与本应用 token 的冲突**。

| 组件 | 作用 / 关键几何 |
|---|---|
| `LsexButton` / `LsexOutlinedButton` | 官方 expressive 按钮 + press morph，shapes 走 `ButtonDefaults.shapes()` |
| `LsexIconButton` | 官方 expressive icon button |
| `LsexSegmentedItem` | **本应用列表行**，包 `SegmentedListItem`，按 index/count 给组位置形状，按 leading 有无切 content padding |
| `LsexListTile` | 文本 slot 便捷封装（headline + supporting） |
| `LsexMenuGroup` / `LsexMenuPopup` / `LsexMenuItem` | 菜单。气泡 36dp（`LsexMenuContainerCorner`），项 inset 4dp → 项外角 32dp（同心），项间缝 12dp |
| `LsexExpandableSection` | 可展开分组，自带高度动画 |
| `LsexPinnedTopBar` / `LsexPageHeader` | 顶栏 / 页头 |
| `PillChevron` | 竖向 30×42dp 胶囊 chevron（`RoundedCornerShape(percent = 50)`，真药丸），放可展开分组的 trailing |
| `MinusLeadingIcon` / `MinusLeadingIconSpaced` | 前导圆 chip（40dp 底 + 20dp glyph），同心 inset |
| `InfoChip` | 信息小 pill（CircleShape，labelMedium） |

**菜单同心**是同心规则的一个完整实例：气泡 36dp，菜单项的水平 inset 4dp（库自己的 `DropdownMenuSelectableItemPadding`），所以菜单项外角 = `lsexInnerCorner(36, 4)` = 32dp，项间缝用 12dp（而非官方的"方角 inside 圆气泡"）。

> 菜单项的**垂直**间隙是组的 2dp（官方 `DropdownMenuGroupVerticalPadding`），要垂直同心得是 34dp——一个形状只有一个半径，所以水平规则优先（项的侧角才是真正贴到气泡边缘的那两个）。**动作菜单**额外加 2dp（`ActionMenuVerticalCompensation`），垂直间隙正好 4dp，两轴都同心。

---

## 6. 动效（Motion）

- 主题级：`MotionScheme.expressive()`。
- 弹簧（`Expressive.kt`）：统一走**官方 M3 Expressive `ExpressiveMotionTokens` 的 fast spatial 弹簧**——`damping 0.6 / stiffness 800`（spring 里最快的 bouncy 档）。
  - `bouncyFloatSpring` / `bouncySizeSpring` / `bouncyOffsetSpring` / `bouncyDpSpring` 全部落到这一组官方 token 值。
  - 这四个函数**保持非 composable**：调用点含 `LsexExpandableSection` 默认参数、`Modifier.animateContentSize`、`animateItem(placementSpec=…)`，拿不到 `MaterialTheme.motionScheme`（那是 `@Composable`），所以在 `Expressive.kt` 里镜像 token 常量，注释标明来源。
  - 历史：早期是手调 `0.62 / 0.72 @ StiffnessMediumLow(400)`，2026-11-21 收敛到官方 token，API 与调用点不变。
- 强调 easing：`LsexEmphasizedEasing = CubicBezier(0.2, 0, 0, 1)`，用于选中/导航等强调过渡（tween 170）。
- **M3e 出现/消失 easing 对**（悬浮 TabBar 之类浮层的出现/退出）：
  - 出现（上移入）：`LsexEmphasizedDecelerateEasing = CubicBezier(0.05, 0.7, 0.1, 1)`（Emphasized Decelerate）——起步快、柔和收尾。
  - 消失（下移出）：`LsexEmphasizedAccelerateEasing = CubicBezier(0.3, 0, 0.8, 0.15)`（Emphasized Accelerate）——起步缓、迅速离场。
  - 时长统一 M3e `DurationMedium1 = 250ms`；纯位移，**不带透明度变化**（见 `App.kt` 的 `LsexNavAppearDurationMs` 与 TabBar `AnimatedVisibility`）。
- 状态颜色过渡统一 `tween(250)`（见 §3.3）。
- **启动不播动画、也不显示任何图形（2026-12-10，用户定案）**：开屏 = 一块主题底色，**什么都不画**。Android 系统的 splash 窗口无法关闭（12+ 强制存在），所以：`windowSplashScreenAnimatedIcon` 指向**空 drawable** `@drawable/splash_icon_empty`（删掉这条 item 不等于空白——系统会回退到 App 桌面图标），`windowSplashScreenAnimationDuration` 已删，`MainActivity` 用 `setOnExitAnimationListener { it.remove() }` 一刀切掉系统退场过渡；Compose 侧的 `SplashOverlay` 已整段删除（桌面端同样不播）。**别再加回任何形式的启动动画/静态 logo/"splash 停留等引擎"**——引擎 `start()` 已挪到 `Dispatchers.Default`，启动画面在第一帧绘出时即消失。

> **选中态：** 颜色过渡由单一 float 进度 + lerp 驱动（见 §3.3）。**形状不跟着变**——圆角始终是 36dp，只有颜色/内容色在变；凡是靠"选中就变圆"的手法（旧的 DeviceCard 36→50dp 药丸）都已退役，它会让选中的卡比旁边的卡明显更圆。
>
> 唯一例外：**媒体网格的选中缩略图**四角从 36dp 收到 `MediaTileSelectedCorner`（`MediaTileBadgeInset + MediaTileBadgeSize / 2` = 6 + 11 = **17dp**），使四角弧与右上角 22dp 选中勾圆徽章同心（弧心 = 徽章圆心，距角 17dp）。

---

## 7. 布局与留白

- 页面级水平 padding：卡片距屏边 16dp 一类（以各页实测为准，改动时用 UI Automator 核）。
- 行内边距：有前导 chip 的行走同心 inset，无前导走 16dp。
- 卡片/面板内 padding 常见 16dp（水平）/ 12dp（垂直），是同心公式的常见 inset 来源。

---

## 8. 改动前的检查清单

新增或修改任何 UI 前，过一遍：

- [ ] 圆角是不是只有 36dp（表面）/ 4dp（接缝）/ 50dp（选中药丸）？有没有手敲的 dp 圆角 = 漂移？
- [ ] 单行文字的行是不是 72dp 高、36dp 角（= 胶囊）？行高与圆角半径是不是还绑着？
- [ ] 嵌套的子表面圆角是否过了 `lsexInnerCorner`？
- [ ] 前导图标是否骑在圆 chip 上（不是裸 Icon）？chip/ avatar 是否与行角弧同心？
- [ ] 用 `offset` 做同心平移时，是否用实测像素验证了弧心重合？
- [ ] 颜色是否全部来自 `MaterialTheme.colorScheme`？裸色（`Color.White/Black`、`Color(0xFF…)`）是否落在 §3.2 白名单三类（品牌资产 / 物理约束面 / 独立窗口特殊背景）之内，且写了注释？
- [ ] 任何颜色过渡（选中/激活换色，以及滚动/scrim 状态过渡）是否用了 float 进度 + lerp（**绝不用 `animateValueAsState` / `animateColorAsState`**）？
- [ ] 列表组是否用 `LsexSegmentedItem` + `spacedBy(0)` + 每项自带 padding？
- [ ] 字体是否显式设了 GS Flex（含 emphasized 档）？
- [ ] 字号是否走 typography token（`MaterialTheme.typography.*` 或注入 token 的组件 slot）？有没有手写的 `fontSize = …sp` / `TextStyle(fontSize…)` = 漂移（见 §4.1）？

---

## 9. 源码索引

| 想了解 | 去看 |
|---|---|
| 圆角 token、同心公式、字体、scheme 选择 | `shared/.../theme/Theme.kt` |
| Minus / Mono 色板定义、`minusColorScheme` | `shared/.../theme/MinusSchemes.kt` |
| 组件层（按钮/菜单/列表行/图标 chip）几何 | `shared/.../ui/Expressive.kt` |
| 组几何 token（Gap/缝/chip inset）、`LsexSegmentedItem`、`MinusLeadingIcon` | `shared/.../ui/App.kt`（`Minus*` 常量区 ~4200–4600） |
| 选中态 lerp 实例 | `App.kt` 的 `DeviceCard`、`PillNavItem`、`MinusLeadingIcon` |

> 路径前缀 `shared/.../` = `shared/src/commonMain/kotlin/dev/kurokawa/localsend/expressive/`
