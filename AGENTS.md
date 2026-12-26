# AGENTS.md

> 本文件是 AI 助手（ZCode / Claude / Cursor 等）在这个仓库工作时的**入口索引**。涉及设计相关工作时，先读下面指向的设计规范。

---

## 设计相关工作 → 看这里

**任何 UI、视觉、颜色、圆角、间距、字体、动效、组件改动，先读 [DESIGN_SPEC.md](./DESIGN_SPEC.md)（唯一 UI 规范：视觉几何 + 组件/交互/工程硬规则）。**

| 你要做的事 | 去看规范哪一节 |
|---|---|
| 改卡片/行/面板圆角，或觉得某处圆角不对 | §1 圆角与尺寸 + §1.2 同心公式 |
| 让某个图标/头像/chip 与外层圆角同心 | §1.3 同心设计的两种手法 |
| 改列表组、接缝、组内间距、行内交互 | §2 分组列表 |
| 加/改选中态颜色，或遇到颜色错乱 bug | §3.2 颜色角色 + §3.3 选中态换色（禁止 `animateValueAsState`） |
| 改颜色/scheme/深色模式/单色模式 | §3 色彩 |
| 改字体/字重/wordmark/文案本地化 | §4 字体与文案 |
| 新增/修改任何组件 | §5.1 组件层边界 + §5.2 API 取证 + §5.3 组件总表 |
| 改按钮 / 菜单 / 选择器 / 弹窗 / 顶栏 / 加载 / 图标 | §5.4 / §5.5 / §5.6 / §5.7 / §5.8 / §5.9 |
| 加动效/过渡/弹簧 | §6 动效 |
| 改页面 padding / 留白 / 宽屏 / 浮层避让 | §7 布局与响应式 |
| 写用户可见文案 / contentDescription / 触摸靶 | §4.2 文案与本地化 + §8 可访问性与交互 |
| 改完自查一遍 | §10 改动前检查清单 |

---

## 快速速查

| 问题 | 答案 |
|---|---|
| 表面圆角是多少？ | **只有一个：36dp**（行/组/卡/菜单气泡都是它；单行行高 72dp = 2×36 → 两端是胶囊） |
| 同一组的接缝是多少？ | 4dp，行间距 2dp（`ListItemDefaults.SegmentedGap`） |
| 嵌套圆角怎么算？ | `lsexInnerCorner(outer, inset)` = outer − inset |
| 选中态换色怎么写？ | `animateFloatAsState` 进度 + `lerp`，**不用** `animateValueAsState` |
| 列表行组件用哪个？ | `LsexSegmentedItem` |
| 前导图标要不要加圆底？ | 要，用 `MinusLeadingIcon`（40dp 圆 + 20dp glyph） |
| 容器按钮用哪个？ | `LsexButton` / `LsexOutlinedButton` / `LsexIconButton`（`TextButton` 可直用） |
| 弹出菜单 / 选择器怎么写？ | `LsexMenuPopup` + `LsexMenuGroup` + `LsexMenuItem`；选择器行用 `MinusPickerRow` 弹气泡 |
| 加载 / 进度条用什么？ | `ContainedLoadingIndicator`；传输进度用 `TransferProgressBar`（仅 VERIFYING 波浪） |

---

## 仓库结构（与本规范相关）

```
shared/src/commonMain/kotlin/dev/kurokawa/localsend/expressive/
├── theme/
│   ├── Theme.kt          ← 圆角 token、同心公式、字体、scheme 选择
│   └── MinusSchemes.kt   ← Minus/Mono 色板
└── ui/
    ├── Expressive.kt     ← 组件层（按钮/菜单/列表行/图标 chip）
    └── App.kt            ← 页面代码，组几何 token 在 ~4200–4600 行
```

---

## 本仓库的已知陷阱

1. **`animateValueAsState` 冻结** — compose 1.13.0-alpha01 的 Color converter 不更新，见 DESIGN_SPEC §3.3。
2. **手敲 dp 圆角 = 漂移** — 只允许走 token 或 `lsexInnerCorner`。
3. **裸 Icon 不该出现在 `LsexSegmentedItem` 的 leading slot** — 用 `MinusLeadingIcon`。
4. **页面层别直接 new 官方按钮/菜单/行组件** — 走 `Expressive.kt` 与 `App.kt` 的封装层，见 DESIGN_SPEC §5.1 / §5.4 / §5.5 / §2。
5. **用户可见文案走 `UiStrings`** — 新增 key 要补英文 fallback 与简/繁中文，见 DESIGN_SPEC §4.2。
