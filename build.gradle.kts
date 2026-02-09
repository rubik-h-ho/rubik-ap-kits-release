// build.gradle.kts (Kotlin DSL 版)
plugins {
    `maven-publish`
}

publishing {
    publications {
        create<MavenPublication>("release") {
            // 设置坐标
            groupId = "com.gitee.rubik-release"
            artifactId = "rubik-ap-kits-release"
            version = "1.0.0"

            // 指定 AAR 文件 (Kotlin 中必须用 file() 包裹)
            artifact(file("RubikApKits-release.aar"))

            // 手动补全依赖信息
            pom.withXml {
                val dependenciesNode = asNode().appendNode("dependencies")

                // 定义一个辅助函数来添加依赖
                fun addDep(group: String, name: String, version: String) {
                    val node = dependenciesNode.appendNode("dependency")
                    node.appendNode("groupId", group)
                    node.appendNode("artifactId", name)
                    node.appendNode("version", version)
                    node.appendNode("scope", "compile")
                }

                // ---在此处添加依赖---
                addDep("androidx.core", "core-ktx", "1.12.0")
                addDep("androidx.appcompat", "appcompat", "1.6.1")
                addDep("com.google.android.material", "material", "1.11.0")
                addDep("com.google.code.gson", "gson", "2.10.1")
                addDep("com.squareup.okhttp3", "okhttp", "4.9.3")
                addDep("com.github.xuexiangjys", "XUpdate", "2.1.4")
                addDep("androidx.legacy", "legacy-support-v4", "1.0.0")
                addDep("com.github.hannesa2", "paho.mqtt.android", "3.3.5")
                addDep("org.eclipse.paho", "org.eclipse.paho.client.mqttv3", "1.2.5")
            }
        }
    }
}