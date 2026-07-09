# 顺汇机械 · SHUNHUI Machinery

Corporate website for SHUNHUI Machinery, built as a traditional **Spring Boot + Thymeleaf**
server-rendered application. (Migrated from the original docsify static site.)

## Tech stack

- Java 8 · Spring Boot 2.7.18 · Spring MVC · Thymeleaf
- Maven build

> Java 8 is the only JDK installed in this environment, so the project targets Spring Boot 2.7.x
> (the last line supporting Java 8). To move to Spring Boot 3.x, install JDK 17+, bump the parent
> version and `java.version` to 17 in `pom.xml`, and migrate `javax.*` imports to `jakarta.*`.

## Run

```bash
mvn spring-boot:run
```

Then open <http://localhost:3000/> — it redirects to the Chinese homepage.

Build a runnable jar:

```bash
mvn clean package
java -jar target/shop-1.0.0.jar
```

## Routes

| Path            | Page              |
|-----------------|-------------------|
| `/`             | → redirect `/zh/` |
| `/zh/`          | 首页 (Home)        |
| `/zh/products`  | 产品中心           |
| `/zh/about`     | 关于我们           |
| `/zh/contact`   | 联系我们           |
| `/en/`          | Home              |
| `/en/products`  | Products          |
| `/en/about`     | About             |
| `/en/contact`   | Contact           |

## Layout

```
src/main/java/com/shunhui/shop/
  ShopApplication.java             app entry point
  controller/PageController.java   route → view mapping (lang / active / altUrl)
src/main/resources/
  templates/
    fragments/layout.html          shared head + language-aware header & footer
    zh/*.html  en/*.html           page templates
  static/
    css/style.css                  ported design system
    js/main.js                     header solidify + hamburger + reveal-on-scroll
  application.properties           server.port=3000
```

Language switching is URL-based (`/zh/...` ↔ `/en/...`); the header's language toggle links to
the equivalent page in the other locale via the `altUrl` model attribute.
