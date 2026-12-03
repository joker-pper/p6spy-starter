# p6spy-starter

[<img alt="lang-中文" src="https://img.shields.io/badge/lang-中文-success"/>](readme.md) [<img alt="lang-English" src="https://img.shields.io/badge/lang-English-success"/>](readme_en.md) [![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)

> 基于 SpringBoot 的 P6Spy 自动装配 Starter，**仅通过配置即可自动完成数据源驱动与 URL 替换**，快速集成 SQL 日志打印能力，兼容主流数据库。

## ✨ 项目地址

- GitHub：https://github.com/joker-pper/p6spy-starter
- Gitee：https://gitee.com/joker-pper/p6spy-starter

## 🎯 功能特性

- ✅ 自动替换 SpringBoot 环境中的数据源配置，P6Spy 原生用法保持不变
- ✅ **无需修改原有业务数据源配置**，降低接入 P6Spy 的配置出错风险
- ✅ 开关化控制，动态开启/关闭 P6Spy 代理
- ✅ 支持自定义指定 `driverKey`、`urlKey`，适配多数据源、自定义数据源前缀场景

## 📦 版本兼容 & 最新版本

| SpringBoot 版本 | 最新版本 |
| ---- | ---- |
| 2.x | [![Maven Central](https://img.shields.io/badge/dynamic/xml?url=https%3A%2F%2Frepo1.maven.org%2Fmaven2%2Fio%2Fgithub%2Fjoker-pper%2Fp6spy-starter%2Fmaven-metadata.xml&query=concat('v'%2C%20%2F%2F*%2Fversion%5Bstarts-with(text()%2C%20'2.')%5D%5Blast()%5D)&label=2.x-latest)](https://search.maven.org/search?q=io.github.joker-pper:p6spy-starter) |
| 3.x | [![Maven Central](https://img.shields.io/badge/dynamic/xml?url=https%3A%2F%2Frepo1.maven.org%2Fmaven2%2Fio%2Fgithub%2Fjoker-pper%2Fp6spy-starter%2Fmaven-metadata.xml&query=concat('v'%2C%20%2F%2F*%2Fversion%5Bstarts-with(text()%2C%20'3.')%5D%5Blast()%5D)&label=3.x-latest)](https://search.maven.org/search?q=io.github.joker-pper:p6spy-starter) |
| 4.x | [![Maven Central](https://img.shields.io/badge/dynamic/xml?url=https%3A%2F%2Frepo1.maven.org%2Fmaven2%2Fio%2Fgithub%2Fjoker-pper%2Fp6spy-starter%2Fmaven-metadata.xml&query=concat('v'%2C%20%2F%2F*%2Fversion%5Bstarts-with(text()%2C%20'4.')%5D%5Blast()%5D)&label=4.x-latest)](https://search.maven.org/search?q=io.github.joker-pper:p6spy-starter) |

> 💡 **版本对照声明**：SpringBoot 2.x 配套使用 p6spy-starter `2.xxx` 系列版本；SpringBoot 3.x 配套使用 p6spy-starter `3.xxx` 系列版本；SpringBoot 4.x 配套使用 p6spy-starter `4.xxx` 系列版本，请选择和你 SpringBoot 大版本匹配的 starter 版本。
> 
> ⚠️ 上表为 Maven Central 正式发布版本；**快照版本（Snapshot）为开发迭代版本，不保证稳定性，仅用于预览、测试新功能，禁止用于生产环境**。 如需引入快照版本，添加下面 Sonatype 快照仓库配置。

### 👉 Maven Sonatype 快照仓库配置（pom.xml）

```xml
<repositories>
    <repository>
        <id>ossrh</id>
        <url>https://central.sonatype.com/repository/maven-snapshots/</url>
        <releases>
            <enabled>false</enabled>
        </releases>
        <snapshots>
            <enabled>true</enabled>
        </snapshots>
    </repository>
</repositories>
```

### 👉 Gradle Sonatype 快照仓库配置（build.gradle/build.gradle.kts）

> Groovy 写法（build.gradle）

```
repositories {
    maven {
        name = "Central Portal Snapshots"
        url = "https://central.sonatype.com/repository/maven-snapshots/"
        releases {
            enabled = false
        }
        snapshots {
            enabled = true
        }
    }
}
```

> Kotlin DSL 写法（build.gradle.kts）

```
repositories {
    maven {
        name = "Central Portal Snapshots"
        url = uri("https://central.sonatype.com/repository/maven-snapshots/")
        isAllowReleases = false
        isAllowSnapshots = true
    }
}
```

快照版本查询入口：https://maven-snapshots.wlhhd.cn/?q=io.github.joker-pper:p6spy-starter&s=s


## 🚀 快速接入

### Maven 依赖

```xml
<dependency>
    <groupId>io.github.joker-pper</groupId>
    <artifactId>p6spy-starter</artifactId>
    <version>${version}</version>
</dependency>
```

### Gradle 依赖

```
implementation("io.github.joker-pper:p6spy-starter:${version}")
```

### spy.properties

> `spy.properties` 用来**覆盖默认行为**的可选配置文件，用来改日志输出、格式化、过滤 SQL、模块开关等，文件位置‌一般放在src/main/resources/spy.properties，与application.yml或application.properties同级。
**SpringBootTest场景下的优先级**：src/test/resources/spy.properties > src/main/resources/spy.properties


## ⚙️ 属性配置

```
    spring.datasource.p6spy.enable   
     
        描述:
            是否启用组件功能,关闭后将不会生效
        
        缺省值:
            false

    spring.datasource.p6spy.quick   
     
        描述:
            是否启用快速模式,开启后将自动替换默认数据源的配置,其中
                driver class name keys:
                    spring.datasource.driver-class-name
                    spring.datasource.driverClassName
            
                url keys:
                    spring.datasource.url
        缺省值:
            true
    
    spring.datasource.p6spy.customize.url-keys
     
        描述:
            自定义要处理的url keys,多个值时用,分割

    spring.datasource.p6spy.customize.driver-class-name-keys    
     
        描述:
            自定义要处理的driver class name keys,多个值时用,分割



```


### 属性配置示例

properties格式

```properties
spring.datasource.p6spy.enable=true
spring.datasource.p6spy.quick=true
spring.datasource.p6spy.customize.url-keys=spring.datasource.second.url
spring.datasource.p6spy.customize.driver-class-name-keys=spring.datasource.second.driverClassName,spring.datasource.second.driver-class-name
```

yml格式

```yaml
spring:
  datasource:
    p6spy:
      enable: true
      quick: true
      customize:
        url-keys: spring.datasource.second.url
        driver-class-name-keys: spring.datasource.second.driverClassName,spring.datasource.second.driver-class-name
```


### spy.properties简单使用示例

```

# 激活的模块列表
# com.p6spy.engine.logging.P6LogFactory - 全量 SQL 日志模块，拦截所有 JDBC 执行事件，打印全部 SQL
# com.p6spy.engine.outage.P6OutageFactory - 慢 SQL / 超时检测模块，只打印超过阈值的慢 SQL
modulelist=com.p6spy.engine.logging.P6LogFactory,com.p6spy.engine.outage.P6OutageFactory


# 自定义日志打印
# class to use for formatting log messages (default is: com.p6spy.engine.spy.appender.SingleLineFormat)
logMessageFormat=com.p6spy.engine.spy.appender.MultiLineFormat

# 自带的日志格式 (default is com.p6spy.engine.spy.appender.FileLogger)
appender=com.p6spy.engine.spy.appender.Slf4JLogger
#appender=com.p6spy.engine.spy.appender.StdoutLogger
#appender=com.p6spy.engine.spy.appender.FileLogger

# 设置使用p6spy driver来做代理
deregisterdrivers=true

# 日期格式
dateformat=yyyy-MM-dd HH:mm:ss

# 实际驱动，当环境中存在多个时以,隔开 （按照项目实际的驱动调整）
driverlist=com.mysql.cj.jdbc.Driver
#driverlist=com.mysql.cj.jdbc.Driver,org.h2.Driver

# 是否开启慢SQL记录
outagedetection=true

# 慢SQL记录标准 秒
outagedetectioninterval=2
```

## 🧩 推荐 IDEA 插件

> 配套开发插件，提升 Maven / Gradle 项目版本管理体验

- **Maven With Me(MPVP)**：Maven项目版本管理插件，实现版本快速升级/回退、版本展示、依赖搜索、徽章生成及SDK配置同步，让繁琐的版本管理工作变简单，节省您的宝贵时间和心力！
- **Gradle With Me(GPVP)**：Gradle项目版本管理插件，实现版本快速升级/回退、版本展示、依赖搜索、徽章生成及SDK相关配置、Gradle构建配置同步等功能，让繁琐的版本管理工作变简单，节省您的宝贵时间和心力！


## 📒 示例项目

- GitHub：https://github.com/joker-pper/p6spy-starter-samples
- Gitee：https://gitee.com/joker-pper/p6spy-starter-samples

## 📚 参考文档

- P6Spy 官方仓库：https://github.com/p6spy/p6spy
- P6Spy JavaDoc：https://www.javadoc.io/doc/p6spy/p6spy/latest/index.html
- P6Spy 官方文档：https://p6spy.readthedocs.io/en/latest/configandusage.html

## 💖 赞赏支持

如果 `p6spy-starter` 帮到了你，简化了项目 SQL 日志接入、节省了你的开发调试时间，欢迎给作者一点鼓励。

💰 赞赏不分金额大小，你的支持是开源持续更新的动力。

- 方式1：GitHub Sponsors

- 方式2：微信赞赏码

![WeChat-Reward-Code](https://plugins.wlhhd.cn/img/qrcode_for_wxzsm.jpg)

⭐ 也可以点 Star 收藏项目、分享给更多开发者。