plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    id("com.google.android.libraries.mapsplatform.secrets-gradle-plugin")
}

android {
    namespace = "com.coderkube.composeuicomponents"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.coderkube.composeuicomponents"
        minSdk = 29
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        buildTypes {
            all {
                buildConfigField("String", "BASE_URL_MOVIEDB", "\"${project.property("BASE_URL_MOVIEDB")}\"")
                buildConfigField("String", "IMAGE_URL_MOVIEDB", "\"${project.property("IMAGE_URL_MOVIEDB")}\"")
                buildConfigField("String", "MOVIEDB_API_KEY", "\"${project.property("MOVIEDB_API_KEY")}\"")
                buildConfigField("String", "BASE_URL_MAPS", "\"${project.property("BASE_URL_MAPS")}\"")
                buildConfigField("String", "MAP_PHOTOS_END_POINT", "\"${project.property("BASE_URL_MAPS")}${project.property("MAP_PHOTOS_END_POINT")}\"")
                buildConfigField("String", "MAPS_API_KEY", "\"${project.property("MAPS_API_KEY")}\"")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    val kotlin_gradle_version = "1.6.21"
    val kotlin_stdlib_version = "1.6.21"
    val compose_version = "1.2.0-beta03"
    val activity_version = "1.4.0"
    val constraint_compose_version = "1.0.1"
    val navigation_compose_version = "2.4.2"
    val coil_version = "1.3.2"
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
    implementation(libs.androidx.compose.material.icons.extended)

    implementation("androidx.appcompat:appcompat:1.4.0")
    implementation("com.google.android.material:material:1.4.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.4.0")
    implementation("androidx.navigation:navigation-fragment-ktx:2.3.5")
    implementation("androidx.navigation:navigation-ui-ktx:2.3.5")
    implementation("androidx.compose.foundation:foundation:${compose_version}")
    implementation("androidx.activity:activity-compose:${activity_version}")
    implementation("androidx.constraintlayout:constraintlayout-compose:${constraint_compose_version}")

    // Compose Navigation
    implementation("androidx.navigation:navigation-compose:${navigation_compose_version}")

    //Retrofit
    implementation("com.squareup.retrofit2:retrofit:3.0.0")
    implementation("com.squareup.retrofit2:converter-gson:3.0.0")
    //okHttp
    implementation("com.squareup.okhttp3:okhttp:5.4.0")
    implementation("com.squareup.okhttp3:logging-interceptor:5.4.0")

    //Coil
    implementation("io.coil-kt:coil-compose:$coil_version")

    //Paging 3.0
    implementation("androidx.paging:paging-compose:3.5.0")

    //Animation
    implementation( "androidx.compose.animation:animation:$compose_version")
    implementation("androidx.constraintlayout:constraintlayout:2.2.1")
    androidTestImplementation("androidx.compose.ui:ui-test-junit4:$compose_version")

    //Google Maps
    implementation("com.google.maps.android:maps-compose:2.5.2")
    implementation("com.google.maps.android:maps-compose-widgets:2.5.2")
    implementation("com.google.android.gms:play-services-maps:18.0.2")
    implementation("com.google.maps.android:maps-ktx:3.3.0")
    implementation("com.google.maps.android:maps-utils-ktx:3.4.0")

    implementation( "com.google.accompanist:accompanist-swiperefresh:0.36.0")
    implementation("com.google.accompanist:accompanist-flowlayout:0.36.0")

    //viewpager
    implementation("com.google.accompanist:accompanist-pager:0.36.0")

    //pager indicator
    implementation("com.google.accompanist:accompanist-pager-indicators:0.36.0")
}

tasks.named("preBuild") {
    dependsOn(rootProject.tasks.named("startApi"))
}
