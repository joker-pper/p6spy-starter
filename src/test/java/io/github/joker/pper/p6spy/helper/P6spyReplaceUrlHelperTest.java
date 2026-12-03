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

import org.junit.Assert;
import org.junit.Test;

import static org.junit.Assert.*;

public class P6spyReplaceUrlHelperTest {

    @Test
    public void getResolvedResult() {

        Assert.assertEquals(null, P6spyReplaceUrlHelper.getResolvedResult(null));
        Assert.assertEquals("", P6spyReplaceUrlHelper.getResolvedResult(""));

        Assert.assertEquals("jdbc:p6spy:mysql://localhost:3306/db", P6spyReplaceUrlHelper.getResolvedResult("jdbc:mysql://localhost:3306/db"));

        Assert.assertEquals("jdbc:p6spy:mariadb://localhost:3306/db", P6spyReplaceUrlHelper.getResolvedResult("jdbc:mariadb://localhost:3306/db"));

        Assert.assertEquals("jdbc:p6spy:oracle:thin:@localhost:1521:db", P6spyReplaceUrlHelper.getResolvedResult("jdbc:oracle:thin:@localhost:1521:db"));

        Assert.assertEquals("jdbc:p6spy:oceanbase://localhost:3306/db", P6spyReplaceUrlHelper.getResolvedResult("jdbc:oceanbase://localhost:3306/db"));

        Assert.assertEquals("jdbc:p6spy:sqlserver://localhost:1433;DatabaseName=db", P6spyReplaceUrlHelper.getResolvedResult("jdbc:sqlserver://localhost:1433;DatabaseName=db"));
        Assert.assertEquals("jdbc:p6spy:microsoft:sqlserver://localhost:1433;DatabaseName=db", P6spyReplaceUrlHelper.getResolvedResult("jdbc:microsoft:sqlserver://localhost:1433;DatabaseName=db"));

        Assert.assertEquals("jdbc:p6spy:postgresql://localhost:5432/db", P6spyReplaceUrlHelper.getResolvedResult("jdbc:postgresql://localhost:5432/db"));

        Assert.assertEquals("jdbc:p6spy:sybase:Tds:localhost:5000/db", P6spyReplaceUrlHelper.getResolvedResult("jdbc:sybase:Tds:localhost:5000/db"));
        Assert.assertEquals("jdbc:p6spy:jtds:sybase://localhost:5000/db", P6spyReplaceUrlHelper.getResolvedResult("jdbc:jtds:sybase://localhost:5000/db"));

        Assert.assertEquals("jdbc:p6spy:db2://localhost:50000/db", P6spyReplaceUrlHelper.getResolvedResult("jdbc:db2://localhost:50000/db"));

        Assert.assertEquals("jdbc:p6spy:h2:tcp://localhost/~/db", P6spyReplaceUrlHelper.getResolvedResult("jdbc:h2:tcp://localhost/~/db"));

        Assert.assertEquals("jdbc:p6spy:other://localhost:3306/db", P6spyReplaceUrlHelper.getResolvedResult("jdbc:other://localhost:3306/db"));
        Assert.assertEquals("jdbc:p6spy:test://localhost:3306/db", P6spyReplaceUrlHelper.getResolvedResult("jdbc:test://localhost:3306/db"));

    }
}