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
package io.github.joker.pper.p6spy.core;

import io.github.joker.pper.p6spy.helper.P6spyReplaceUrlHelper;
import io.github.joker.pper.p6spy.metadata.P6spyConstants;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class P6spyEnvironmentPostProcessor implements EnvironmentPostProcessor {

    /**
     * 在应用环境准备阶段进行自定义处理
     *
     * @param environment 配置环境
     * @param application Spring Application对象
     */
    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        if (!Boolean.TRUE.equals(environment.getProperty(P6spyConstants.P6SPY_ENABLE_KEY, Boolean.class, P6spyConstants.P6SPY_ENABLE_DEFAULT_VALUE))) {
            //未启用时退出
            return;
        }

        //根据配置进行替换对应的datasource配置
        Map<String, Object> replaceConfigMap = new HashMap<>(16);

        //通过快速模式处理默认的主数据源
        if (Boolean.TRUE.equals(environment.getProperty(P6spyConstants.P6SPY_QUICK_KEY, Boolean.class, P6spyConstants.P6SPY_QUICK_DEFAULT_VALUE))) {
            //替换driverClassName
            for (String driverClassNameKey : P6spyConstants.P6SPY_QUICK_DRIVER_CLASS_NAME_KEYS) {
                String driverClassName = environment.getProperty(driverClassNameKey);
                if (driverClassName != null) {
                    replaceConfigMap.put(driverClassNameKey, P6spyConstants.P6SPY_DRIVER_CLASS_NAME);
                }
            }

            //替换url
            for (String urlKey : P6spyConstants.P6SPY_QUICK_URL_KEYS) {
                String url = environment.getProperty(urlKey);
                if (url != null) {
                    replaceConfigMap.put(urlKey, P6spyReplaceUrlHelper.getResolvedResult(url));
                }
            }
        }

        //通过自定义配置进行处理
        List<Object> customizeDriverClassNameKeys = getPropertyListResult(environment, P6spyConstants.P6SPY_CUSTOMIZE_DRIVER_CLASS_NAME_KEYS_KEY);
        if (customizeDriverClassNameKeys != null && !customizeDriverClassNameKeys.isEmpty()) {
            for (Object customizeDriverClassNameKey : customizeDriverClassNameKeys) {
                if (customizeDriverClassNameKey == null) {
                    continue;
                }
                String driverClassNameKey = String.valueOf(customizeDriverClassNameKey);
                String driverClassName = environment.getProperty(driverClassNameKey);
                if (driverClassName != null) {
                    replaceConfigMap.put(driverClassNameKey, P6spyConstants.P6SPY_DRIVER_CLASS_NAME);
                }
            }
        }

        List<Object> customizeUrlKeys = getPropertyListResult(environment, P6spyConstants.P6SPY_CUSTOMIZE_URL_KEYS_KEY);
        if (customizeUrlKeys != null && !customizeUrlKeys.isEmpty()) {
            for (Object customizeUrlKey : customizeUrlKeys) {
                if (customizeUrlKey == null) {
                    continue;
                }
                String urlKey = String.valueOf(customizeUrlKey);
                String url = environment.getProperty(urlKey);
                if (url != null) {
                    replaceConfigMap.put(urlKey, P6spyReplaceUrlHelper.getResolvedResult(url));
                }
            }
        }

        //进行替换变量配置
        if (!replaceConfigMap.isEmpty()) {
            environment.getPropertySources().addFirst(new MapPropertySource("p6spy starter replaced env", replaceConfigMap));
        }

    }

    /**
     * 获取配置环境中key对应的结果
     *
     * @param environment 配置环境
     * @param key         key
     * @return 配置环境中key对应的结果
     */
    private List<Object> getPropertyListResult(ConfigurableEnvironment environment, String key) {
        try {
            return (List<Object>) environment.getProperty(key, List.class);
        } catch (Exception ex) {
            return Collections.emptyList();
        }
    }

}
