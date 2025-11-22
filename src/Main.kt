import kotlin.math.sqrt

class RightTriangle {
    var leg1: Double
    var leg2: Double

    constructor(leg1: Double, leg2: Double) {
        this.leg1 = leg1
        this.leg2 = leg2
    }

    fun getInfo(): String {
        return "Прямоугольный треугольник с катетами: leg1 = $leg1, leg2 = $leg2"
    }

    fun calculateHypotenuse(): Double {
        return sqrt(leg1 * leg1 + leg2 * leg2)
    }
}

fun main() {
    println("=== Программа для работы с прямоугольными треугольниками ===")

    println("\n--- Ввод данных для первого треугольника ---")
    print("Введите длину первого катета: ")
    val leg1_1 = readLine()!!.toDouble()
    print("Введите длину второго катета: ")
    val leg2_1 = readLine()!!.toDouble()

    val triangle1 = RightTriangle(leg1_1, leg2_1)

    println("\n--- Информация о первом треугольнике ---")
    println(triangle1.getInfo())
    println("Длина гипотенузы: ${"%.2f".format(triangle1.calculateHypotenuse())}")

    println("\n--- Ввод данных для второго треугольника ---")
    print("Введите длину первого катета: ")
    val leg1_2 = readLine()!!.toDouble()
    print("Введите длину второго катета: ")
    val leg2_2 = readLine()!!.toDouble()

    val triangle2 = RightTriangle(leg1_2, leg2_2)

    println("\n--- Информация о втором треугольнике ---")
    println(triangle2.getInfo())
    println("Длина гипотенузы: ${"%.2f".format(triangle2.calculateHypotenuse())}")

    println("\n--- Сравнение треугольников ---")
    val hypotenuse1 = triangle1.calculateHypotenuse()
    val hypotenuse2 = triangle2.calculateHypotenuse()

    when {
        hypotenuse1 > hypotenuse2 -> println("Первый треугольник имеет большую гипотенузу")
        hypotenuse1 < hypotenuse2 -> println("Второй треугольник имеет большую гипотенузу")
        else -> println("Треугольники имеют одинаковую длину гипотенузы")
    }
}