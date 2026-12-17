# 扫雷（Android）

一款复刻 Windows 经典扫雷风格的 Android 扫雷游戏，使用 Java 和自定义 View 实现，支持触屏操作与横屏游玩。

## 界面截图

| 主界面 | 游戏进行中 |
| :---: | :---: |
| ![主界面：初级 9×9 棋盘](docs/images/main.png) | ![游戏进行中：数字提示与插旗](docs/images/gameplay.png) |
| 初级 9×9 棋盘，顶部显示剩余雷数、计时和笑脸按钮 | 翻开格子显示周围雷数；长按格子插旗，雷数与计时同步更新 |

| 问号与旗子标记 | 踩雷失败 |
| :---: | :---: |
| ![问号与旗子标记](docs/images/question.png) | ![踩雷失败](docs/images/lose.png) |
| 长按未翻开的格子：第一次插旗，第二次变成问号，第三次取消 | 踩雷后露出全部地雷，踩中的雷显示红底，笑脸变成哭脸 |

| 胜利提示 | 胜利棋盘 |
| :---: | :---: |
| ![胜利提示](docs/images/win.png) | ![胜利棋盘](docs/images/win-board.png) |
| 完成全部安全格后弹出祝贺，并显示用时与最佳成绩 | 剩余地雷自动插旗，笑脸戴上墨镜，雷数计数器归零 |

| 菜单与难度选择 | 玩法说明 |
| :---: | :---: |
| ![菜单与难度选择](docs/images/menu.png) | ![玩法说明](docs/images/rules.png) |
| 右上角菜单可开始新一局、切换三档难度、开关问号标记 | 内置玩法说明，解释点击、长按、数字含义和快速翻开规则 |

| 最佳成绩 | 关于扫雷 |
| :---: | :---: |
| ![最佳成绩](docs/images/best-scores.png) | ![关于扫雷](docs/images/about.png) |
| 自动保存并展示各难度最佳用时，也可清除记录 | 显示版本信息与实现说明 |

## 功能特性

- 经典扫雷玩法：点击翻开格子，长按插旗，数字提示周围地雷数量
- 首次点击保证安全，不会第一步踩雷
- 支持三级难度：
  - 初级：9×9 棋盘，10 颗雷
  - 中级：16×16 棋盘，40 颗雷
  - 高级：16×30 棋盘，99 颗雷
- 长按格子可插旗或标记问号（可在菜单中关闭问号）
- 点击已翻开的数字格可快速翻开周围格子：周围插旗数等于该数字时，其余未翻开格会自动展开
- 自定义七段 LED 雷数计数器、计时器与笑脸按钮
- 自动记录各难度最佳成绩
- 右上角菜单提供新的一局、难度切换、显示问号、最佳成绩、玩法说明和关于信息

## 操作方式

| 操作 | 效果 |
| --- | --- |
| 点击未翻开的格子 | 翻开格子 |
| 长按未翻开的格子 | 插旗 / 标记问号 |
| 点击已翻开的数字格 | 当周围插旗数等于数字时，快速翻开其余格子 |
| 点击笑脸按钮 | 重新开始当前难度的新一局 |
| 点击右上角“⋮” | 打开菜单，切换难度或查看说明 |

## 技术栈

- 语言：Java 11
- 平台：Android（`minSdk 31`，`targetSdk 36`）
- 构建：Gradle + Android Gradle Plugin 9.5.3
- 界面：AndroidX AppCompat、Material Components、ConstraintLayout
- 核心自定义控件：
  - `BoardView`：雷区绘制与触摸交互
  - `FaceView`：笑脸状态按钮
  - `LedView`：七段数码管计数器
  - `MinesweeperGame`：扫雷核心逻辑

## 项目结构

```text
EmptyViewsActivity/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── java/com/example/emptyviewsactivity/
│       │   ├── MainActivity.java
│       │   ├── MinesweeperGame.java
│       │   ├── BoardView.java
│       │   ├── FaceView.java
│       │   └── LedView.java
│       └── res/
│           ├── layout/activity_main.xml
│           ├── menu/main_menu.xml
│           ├── drawable/
│           └── values/
├── docs/images/
│   ├── main.png
│   ├── gameplay.png
│   ├── question.png
│   ├── lose.png
│   ├── win.png
│   ├── win-board.png
│   ├── menu.png
│   ├── rules.png
│   ├── best-scores.png
│   └── about.png
├── build.gradle.kts
├── settings.gradle.kts
└── gradlew.bat
```

## 构建与运行

1. 使用 Android Studio 打开项目根目录 `EmptyViewsActivity`。
2. 等待 Gradle 同步完成。
3. 连接 Android 设备或启动模拟器（要求 Android 12 / API 31 及以上）。
4. 点击 **Run** 运行应用，或使用 **Build > Build Bundle(s) / APK(s) > Build APK(s)** 生成安装包。

版本：`1.0`