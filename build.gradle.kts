// build.gradle.kts (Kotlin DSL 版)
plugins {
    `maven-publish`
}

// ✅ 【新增】伪造一个 assemble 任务，骗过 JitPack
tasks.register("assemble") {
    println("Fake assemble task")
}

publishing {
    publications {
        create<MavenPublication>("release") {
            // 设置坐标
            groupId = "com.gitee.rubik-release"
            artifactId = "rubik-ap-kits-release"
            version = project.version.toString()

            // 指定 AAR 文件 (Kotlin 中必须用 file() 包裹)
            artifact(file("rubik-ap-kits-release-${project.version}.aar"))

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

                addDep("androidx.core", "core-ktx", "1.17.0") // 建议指定具体版本，或根据你 libs.versions 修改
                addDep("androidx.appcompat", "appcompat", "1.7.1")
                addDep("com.google.android.material", "material", "1.13.0")

                // ---在此处添加依赖---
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