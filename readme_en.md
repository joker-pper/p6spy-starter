# p6spy-starter

[<img alt="lang-中文" src="https://img.shields.io/badge/lang-中文-success"/>](readme.md) [<img alt="lang-English" src="https://img.shields.io/badge/lang-English-success"/>](readme_en.md) [![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)

> A SpringBoot auto-configuration starter for P6Spy. **Automatically replace datasource driver and URL only via configuration**, quickly enable SQL logging, compatible with mainstream databases.

## ✨ Project Links

- GitHub: https://github.com/joker-pper/p6spy-starter
- Gitee: https://gitee.com/joker-pper/p6spy-starter

## 🎯 Features

- ✅ Automatically replace datasource configuration in SpringBoot environment, original P6Spy usage remains unchanged
- ✅ **No modification to your existing business datasource configuration**, reduce configuration errors when integrating P6Spy
- ✅ Toggle control, dynamically enable/disable the P6Spy proxy
- ✅ Support custom `driverKey` and `urlKey`, suitable for multi-datasource scenarios and custom datasource prefixes

## 📦 Version Compatibility & Latest Version

| SpringBoot Version | Latest Version |
| ---- | ---- |
| 2.x | [![Maven Central](https://img.shields.io/badge/dynamic/xml?url=https%3A%2F%2Frepo1.maven.org%2Fmaven2%2Fio%2Fgithub%2Fjoker-pper%2Fp6spy-starter%2Fmaven-metadata.xml&query=concat('v'%2C%20%2F%2F*%2Fversion%5Bstarts-with(text()%2C%20'2.')%5D%5Blast()%5D)&label=2.x-latest)](https://search.maven.org/search?q=io.github.joker-pper:p6spy-starter) |
| 3.x | [![Maven Central](https://img.shields.io/badge/dynamic/xml?url=https%3A%2F%2Frepo1.maven.org%2Fmaven2%2Fio%2Fgithub%2Fjoker-pper%2Fp6spy-starter%2Fmaven-metadata.xml&query=concat('v'%2C%20%2F%2F*%2Fversion%5Bstarts-with(text()%2C%20'3.')%5D%5Blast()%5D)&label=3.x-latest)](https://search.maven.org/search?q=io.github.joker-pper:p6spy-starter) |
| 4.x | [![Maven Central](https://img.shields.io/badge/dynamic/xml?url=https%3A%2F%2Frepo1.maven.org%2Fmaven2%2Fio%2Fgithub%2Fjoker-pper%2Fp6spy-starter%2Fmaven-metadata.xml&query=concat('v'%2C%20%2F%2F*%2Fversion%5Bstarts-with(text()%2C%20'4.')%5D%5Blast()%5D)&label=4.x-latest)](https://search.maven.org/search?q=io.github.joker-pper:p6spy-starter) |

> 💡 **Version Compatibility Note**: SpringBoot 2.x uses the `2.xxx` series of p6spy-starter; SpringBoot 3.x uses the `3.xxx` series of p6spy-starter; SpringBoot 4.x uses the `4.xxx` series of p6spy-starter. Please select the starter version that matches your SpringBoot major version.
> 
> ⚠️ The table above lists official releases from Maven Central. **Snapshot versions are iterative development builds with no stability guarantee. They are only for previewing and testing new features and MUST NOT be used in production environments**. If you need to import a snapshot version, add the Sonatype Snapshot repository configuration below.

### 👉 Maven Sonatype Snapshot Repository Configuration (pom.xml)

```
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

### 👉 Gradle Sonatype Snapshot Repository Configuration (build.gradle / build.gradle.kts)

> Groovy DSL (build.gradle)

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

> Kotlin DSL (build.gradle.kts)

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

Snapshot version lookup: https://maven-snapshots.wlhhd.cn/?q=io.github.joker-pper:p6spy-starter&s=s

## 🚀 Quick Start

### Maven Dependency

```xml
<dependency>
  <groupId>io.github.joker-pper</groupId>
  <artifactId>p6spy-starter</artifactId>
  <version>${version}</version>
</dependency>
```

### Gradle Dependency

```
implementation("io.github.joker-pper:p6spy-starter:${version}")
```

### spy.properties


> `spy.properties` is an **optional configuration file to override default behaviors**. It is used to adjust log output, formatting, SQL filtering, module switches, etc.
> The file is usually placed at `src/main/resources/spy.properties`, alongside `application.yml` or `application.properties`.
> **Priority under SpringBootTest**: `src/test/resources/spy.properties` > `src/main/resources/spy.properties`

## ⚙️ Configuration Properties

```
spring.datasource.p6spy.enable
    Description:
        Whether to enable this component. It has no effect once disabled.
    Default:
        false

spring.datasource.p6spy.quick
    Description:
        Whether to enable quick mode. If enabled, default datasource configurations will be replaced automatically.
            driver class name keys:
                spring.datasource.driver-class-name
                spring.datasource.driverClassName

            url keys:
                spring.datasource.url
    Default:
        true

spring.datasource.p6spy.customize.url-keys
    Description:
        Custom url keys to process. Multiple values separated by commas.

spring.datasource.p6spy.customize.driver-class-name-keys
    Description:
        Custom driver class name keys to process. Multiple values separated by commas.
```

### Configuration Examples

properties

```properties
spring.datasource.p6spy.enable=true
spring.datasource.p6spy.quick=true
spring.datasource.p6spy.customize.url-keys=spring.datasource.second.url
spring.datasource.p6spy.customize.driver-class-name-keys=spring.datasource.second.driverClassName,spring.datasource.second.driver-class-name
```

yml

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

### Simple spy.properties Example

```
# Activated module list
# com.p6spy.engine.logging.P6LogFactory - Full SQL logging module, intercept all JDBC events and print all SQL
# com.p6spy.engine.outage.P6OutageFactory - Slow SQL / timeout detection module, only print slow SQL exceeding threshold
modulelist=com.p6spy.engine.logging.P6LogFactory,com.p6spy.engine.outage.P6OutageFactory

# Custom log formatting
# class to use for formatting log messages (default is: com.p6spy.engine.spy.appender.SingleLineFormat)
logMessageFormat=com.p6spy.engine.spy.appender.MultiLineFormat

# Built-in log appender (default is com.p6spy.engine.spy.appender.FileLogger)
appender=com.p6spy.engine.spy.appender.Slf4JLogger
#appender=com.p6spy.engine.spy.appender.StdoutLogger
#appender=com.p6spy.engine.spy.appender.FileLogger

# Register p6spy driver as proxy
deregisterdrivers=true

# Date format
dateformat=yyyy-MM-dd HH:mm:ss

# Actual JDBC drivers, separate multiple drivers by commas (adjust according to your project)
driverlist=com.mysql.cj.jdbc.Driver
#driverlist=com.mysql.cj.jdbc.Driver,org.h2.Driver

# Enable slow SQL detection
outagedetection=true

# Slow SQL threshold in seconds
outagedetectioninterval=2
```

## 🧩 Recommended IDEA Plugins

> Companion plugins to simplify version management for Maven / Gradle projects

- **Maven With Me(MPVP)**: Maven project version management plugin. Supports fast version upgrade/rollback, version display, dependency search, badge generation and SDK config synchronization. Simplify tedious version management and save your time!
- **Gradle With Me(GPVP)**: Gradle project version management plugin. Supports fast version upgrade/rollback, version display, dependency search, badge generation, SDK and Gradle build config synchronization. Simplify tedious version management and save your time!

## 📒 Sample Project

- GitHub：https://github.com/joker-pper/p6spy-starter-samples
- Gitee：https://gitee.com/joker-pper/p6spy-starter-samples

## 📚 References

- P6Spy Official Repository: https://github.com/p6spy/p6spy
- P6Spy JavaDoc: https://www.javadoc.io/doc/p6spy/p6spy/latest/index.html
- P6Spy Official Docs: https://p6spy.readthedocs.io/en/latest/configandusage.html

## 💖 Sponsor & Support
If `p6spy-starter` has helped you, simplified SQL logging integration for your project and saved your development and debugging time, you are welcome to support the author.

💰 All contributions, big or small, are appreciated. Your support drives the ongoing updates of this open-source project.

- Option 1: GitHub Sponsors

- Option 2: WeChat Reward Code

![WeChat-Reward-Code](https://plugins.wlhhd.cn/img/qrcode_for_wxzsm.jpg)

⭐ You may also star this repository and share it with other developers.

