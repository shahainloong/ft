# CLAUDE.md

顺汇机械 · SHUNHUI Machinery 官网。传统 **Spring Boot + Thymeleaf** 服务端渲染项目
（由早期的 docsify 静态站迁移而来）。

## ⚠️ 关键约束：Java 8

本机只装了 **JDK 1.8.0_202**，所以项目锁定在 **Spring Boot 2.7.18**（支持 Java 8 的最后一个版本），
使用 `javax.*` 命名空间。

- **不要**升级到 Spring Boot 3.x —— 那需要 JDK 17+，会直接编译不过。
- 如需升级：先装 JDK 17+，再把 `pom.xml` 的 parent 版本与 `java.version` 改成 17，
  并把 `javax.*` import 迁移到 `jakarta.*`。
- 用本机全局的 Maven（无 mvnw wrapper）。

## 构建与运行

```bash
mvn spring-boot:run                      # 开发运行（端口 3000）
mvn clean package                        # 打包 → target/shop-1.0.0.jar
java -jar target/shop-1.0.0.jar          # 运行 jar
```

> `.claude/launch.json` 配的是 `java -jar target/shop-1.0.0.jar`（预览沙箱无法调用 mvn），
> 用前需先 `mvn package` 一次。日常开发直接用 `mvn spring-boot:run`。

## 结构

```
src/main/java/com/shunhui/shop/
  ShopApplication.java             入口
  controller/PageController.java   路由 → 视图（模型属性：lang / active / altUrl）
src/main/resources/
  templates/fragments/layout.html  共享 head + 按语言渲染的 header / footer
  templates/{zh,en}/{index,products,about,contact}.html
  static/css/style.css             设计系统（唯一样式来源）
  static/js/main.js                header 滚动变实心 + 汉堡菜单 + 滚动淡入
  application.properties           server.port=3000
```

## 约定

- **路由即语言**：`/` → 302 到 `/zh/`；每页有 `/zh/...` 与 `/en/...` 两份。
  新增页面时，zh 和 en 模板都要建，并在 `PageController` 各加一条映射。
- **语言切换**靠 `altUrl` 模型属性：指向另一语种的同一页面。
- **header / footer 不要在各页面重复**，统一改 `templates/fragments/layout.html`；
  两种语言用 `th:if="${lang == 'zh'}"` / `'en'` 分支。
- 页面正文包在 `<main class="markdown-section">` 里，以复用既有排版 CSS。
- 所有样式集中在 `static/css/style.css`，避免在模板里写大量内联样式。
- **刻意用「每语言一份模板」而非「单模板 + i18n properties」**：本站是内容/营销站，
  正文是成段文案 + 内联 HTML（`<br>`、`<span class="gold">`、emoji 等），塞进
  `messages.properties` 需要 `th:utext` 且难维护；只有中/英两种语言、4 个页面，重复可控，
  且改文案是最常见操作，文案留在模板里更顺手。公共部分已由 `fragments/layout.html` +
  `style.css` 收敛。**不要**为了“去重”把它重构成单模板 + i18n —— 除非语言增至 3+ 种、
  需频繁跨语言统一改版式，或引入独立翻译团队。

## 验证

改动可在浏览器观察时，用预览工具起服务（`java -jar` 已构建的 jar）后核对：
`/`、`/zh/`、`/en/`、各内容页；首页 header 顶部透明、滚动变实心；语言切换；联系页表单提交提示。
