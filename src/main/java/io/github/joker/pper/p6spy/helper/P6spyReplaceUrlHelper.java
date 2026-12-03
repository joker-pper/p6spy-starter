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
package io.github.joker.pper.p6spy.helper;

import io.github.joker.pper.p6spy.metadata.P6spyConstants;

import java.util.LinkedHashMap;
import java.util.Map;

public class P6spyReplaceUrlHelper {

    /**
     * p6spy replace url config
     */
    private static final Map<String, String> P6SPY_REPLACE_URL_CONFIG = new LinkedHashMap<>(16);

    static {
        P6SPY_REPLACE_URL_CONFIG.put("jdbc:mysql:", "jdbc:p6spy:mysql:");
        P6SPY_REPLACE_URL_CONFIG.put("jdbc:mariadb:", "jdbc:p6spy:mariadb:");
        P6SPY_REPLACE_URL_CONFIG.put("jdbc:oracle:thin:", "jdbc:p6spy:oracle:thin:");
        P6SPY_REPLACE_URL_CONFIG.put("jdbc:oceanbase:", "jdbc:p6spy:oceanbase:");
        P6SPY_REPLACE_URL_CONFIG.put("jdbc:sqlserver:", "jdbc:p6spy:sqlserver:");
        P6SPY_REPLACE_URL_CONFIG.put("jdbc:microsoft:sqlserver:", "jdbc:p6spy:microsoft:sqlserver:");
        P6SPY_REPLACE_URL_CONFIG.put("jdbc:postgresql:", "jdbc:p6spy:postgresql:");
        P6SPY_REPLACE_URL_CONFIG.put("jdbc:sybase:", "jdbc:p6spy:sybase:");
        P6SPY_REPLACE_URL_CONFIG.put("jdbc:jtds:sybase:", "jdbc:p6spy:jtds:sybase:");
        P6SPY_REPLACE_URL_CONFIG.put("jdbc:db2:", "jdbc:p6spy:db2:");
        P6SPY_REPLACE_URL_CONFIG.put("jdbc:h2:", "jdbc:p6spy:h2:");
    }

    /**
     * 加载url替换配置
     *
     * @param configMap 自定义的配置map
     */
    public static synchronized void initConfig(Map<String, String> configMap) {
        if (configMap == null || configMap.isEmpty()) {
            return;
        }
        P6SPY_REPLACE_URL_CONFIG.putAll(configMap);
    }

    /**
     * 获取处理结果
     *
     * @param url 要转换的url
     * @return 处理后的url结果
     */
    public static String getResolvedResult(String url) {
        if (url == null || url.isEmpty()) {
            return url;
        }

        //通过url替换配置缓存进行处理
        for (Map.Entry<String, String> configEntry : P6SPY_REPLACE_URL_CONFIG.entrySet()) {
            if (url.startsWith(configEntry.getKey())) {
                //匹配到时进行替换
                return url.replace(configEntry.getKey(), configEntry.getValue());
            }
        }

        //通过前缀标识进行处理
        if (url.startsWith(P6spyConstants.JDBC_URL_PREFIX) && !url.startsWith(P6spyConstants.P6SPY_JDBC_URL_PREFIX)) {
            return url.replace(P6spyConstants.JDBC_URL_PREFIX, P6spyConstants.P6SPY_JDBC_URL_PREFIX);
        }

        return url;
    }


}
