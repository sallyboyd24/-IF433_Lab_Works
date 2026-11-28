package oop_142140_SallyZahara.week12

fun main() {
    println("=== TEST RUNCATCHING ===")

    val result: Result<Int> = runCatching {
        "42X".toInt()
    }
}