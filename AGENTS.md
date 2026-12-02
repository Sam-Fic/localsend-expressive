# AGENTS.md

> 本文件是 AI 助手（ZCode / Claude / Cursor 等）在这个仓库工作时的**入口索引**。涉及设计相关工作时，先读下面指向的设计规范。

---

## 设计相关工作 → 看这里

**任何 UI、视觉、颜色、圆角、间距、字体、动效、组件改动，先读 [DESIGN_SPEC.md](./DESIGN_SPEC.md)。**

| 你要做的事 | 去看规范哪一节 |
|---|---|
| 改卡片/行/面板圆角，或觉得某处圆角不对 | §1 圆角尺度 + §1.2 同心公式 |
| 让某个图标/头像/chip 与外层圆角同心 | §1.3 同心设计的两种手法 |
| 改列表组、接缝、组内间距 | §2 分组列表 |
| 加/改选中态颜色，或遇到颜色错乱 bug | §3.3 选中态换色（禁止 `animateValueAsState`） |
| 改颜色/scheme/深色模式/单色模式 | §3 色彩 |
| 改字体/字重/wordmark | §4 字体 |
| 新增/修改任何组件 | §5 组件 |
| 加动效/过渡/弹簧 | §6 动效 |
| 改页面 padding / 留白 | §7 布局与留白 |
| 改完自查一遍 | §8 改动前检查清单 |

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
