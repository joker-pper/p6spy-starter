/*
 *
 * p6spy-starter (https://github.com/joker-pper/p6spy-starter)
 *
 * Copyright (c) 2022-2027, joker-pper (https://github.com/joker-pper).
 *
 * ---------------------------------------------------------------------------------------------------
 * 推荐 IDEA 插件
 *
 * 配套开发插件，提升 Maven / Gradle 项目版本管理体验
 *
 * Maven With Me(MPVP)：Maven项目版本管理插件，实现版本快速升级/回退、版本展示、依赖搜索、徽章生成及SDK配置同步，让繁琐的版本管理工作变简单，节省您的宝贵时间和心力！
 *
 * Gradle With Me(GPVP)：Gradle项目版本管理插件，实现版本快速升级/回退、版本展示、依赖搜索、徽章生成及SDK相关配置、Gradle构建配置同步等功能，让繁琐的版本管理工作变简单，节省您的宝贵时间和心力！
 *
 * Recommended IDEA Plugins
 *
 * Companion plugins to simplify version management for Maven / Gradle projects
 *
 * Maven With Me(MPVP): Maven project version management plugin. Supports fast version upgrade/rollback, version display, dependency search, badge generation and SDK config synchronization. Simplify tedious version management and save your time!
 *
 * Gradle With Me(GPVP): Gradle project version management plugin. Supports fast version upgrade/rollback, version display, dependency search, badge generation, SDK and Gradle build config synchronization. Simplify tedious version management and save your time!
 * ---------------------------------------------------------------------------------------------------
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *       https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.github.joker.pper.p6spy.metadata;

import java.util.Arrays;
import java.util.List;

public final class P6spyConstants {

    /**
     * p6spy starter key prefix
     */
    private static final String P6SPY_STARTER_KEY_PREFIX = "spring.datasource.p6spy.";

    /**
     * p6spy driver class name
     */
    public static final String P6SPY_DRIVER_CLASS_NAME = com.p6spy.engine.spy.P6SpyDriver.class.getName();

    /**
     * jdbc url prefix
     */
    public static final String JDBC_URL_PREFIX = "jdbc:";

    /**
     * p6spy jdbc url prefix
     */
    public static final String P6SPY_JDBC_URL_PREFIX = "jdbc:p6spy:";

    /**
     * 是否启用
     */
    public static final String P6SPY_ENABLE_KEY = "spring.datasource.p6spy.enable";

    /**
     * 是否启用缺省值
     */
    public static final Boolean P6SPY_ENABLE_DEFAULT_VALUE = Boolean.FALSE;

    /**
     * 是否为快速模式
     */
    public static final String P6SPY_QUICK_KEY = P6SPY_STARTER_KEY_PREFIX + "quick";

    /**
     * 是否为快速模式缺省值
     */
    public static final Boolean P6SPY_QUICK_DEFAULT_VALUE = Boolean.TRUE;

    /**
     * 快速模式默认处理的driver class name keys
     */
    public static final List<String> P6SPY_QUICK_DRIVER_CLASS_NAME_KEYS = Arrays.asList("spring.datasource.driverClassName", "spring.datasource.driver-class-name");

    /**
     * 快速模式默认处理的url keys
     */
    public static final List<String> P6SPY_QUICK_URL_KEYS = Arrays.asList("spring.datasource.url");

    /**
     * 自定义要处理的driver class name keys
     */
    public static final String P6SPY_CUSTOMIZE_DRIVER_CLASS_NAME_KEYS_KEY = P6SPY_STARTER_KEY_PREFIX + "customize.driver-class-name-keys";

    /**
     * 自定义要处理的url keys
     */
    public static final String P6SPY_CUSTOMIZE_URL_KEYS_KEY = P6SPY_STARTER_KEY_PREFIX + "customize.url-keys";
}
