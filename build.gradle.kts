// 👍 CÓDIGO CORREGIDO
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false // <-- Asegúrate de agregar este también si lo vas a usar
}