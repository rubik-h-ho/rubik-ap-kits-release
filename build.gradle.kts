// 这是一个纯发布脚本，不需要 Android 环境，任何电脑都能跑
plugins {
    id 'maven-publish'
}

publishing {
    publications {
        maven(MavenPublication) {
            // ⚠️ 这里的配置决定了别人怎么引用你的库
            // 引用方式: implementation 'com.gitee.H_Ho:RubikApKits-Release:1.0.0'
            groupId = 'com.gitee.H_Ho'
            artifactId = 'RubikApKits-Release' // 你的库名
            version = '1.0.0'                  // 版本号

            // 指定上传的文件是你生成的那个 AAR
            artifact('RubikApKits-release.aar')

            // ⚠️ 关键步骤：手动补全依赖信息
            // 如果不写这个，别人引用你的库时，程序运行会崩溃（找不到 Gson/OkHttp 等）
            pom.withXml {

                // 定义一个闭包方便添加依赖
                def addDep = { group, name, ver ->
                    def dep = dependenciesNode.appendNode('dependency')
                    dep.appendNode('groupId', group)
                    dep.appendNode('artifactId', name)
                    dep.appendNode('version', ver)
                    dep.appendNode('scope', 'compile')
                }

                // --- 开始补全你原本项目的依赖 ---
                addDep('androidx.core', 'core-ktx', '1.17.0') // 建议指定具体版本，或根据你 libs.versions 修改
                addDep('androidx.appcompat', 'appcompat', '1.7.1')
                addDep('com.google.android.material', 'material', '1.13.0')

                addDep('com.google.code.gson', 'gson', '2.10.1')
                addDep('com.squareup.okhttp3', 'okhttp', '4.9.3')
                addDep('com.github.xuexiangjys', 'XUpdate', '2.1.4')
                addDep('androidx.legacy', 'legacy-support-v4', '1.0.0')
                addDep('com.github.hannesa2', 'paho.mqtt.android', '3.3.5')
                addDep('org.eclipse.paho', 'org.eclipse.paho.client.mqttv3', '1.2.5')

                // 注意：CH34XUARTDriver 不需要添加，因为它已经被混淆合并到 AAR 内部了
            }
        }
    }
}