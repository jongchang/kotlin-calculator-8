package calculator

import camp.nextstep.edu.missionutils.Console

fun main() {
    println("덧셈할 문자열을 입력해 주세요.")
    val inputString = Console.readLine()

    if (inputString.isNullOrEmpty()) {
        println("결과 : 0")
        return
    }

    var valueString = inputString
    if (inputString.startsWith("//")) {
        val endIndex = inputString.indexOf("\\n")

        if (endIndex != -1) {
            val customDelimiter = inputString.substring(2, endIndex)

            valueString = inputString.substring(endIndex + 2)
            valueString = valueString.replace(customDelimiter, ",")
        }
    }

    val standardizedString = valueString.replace(':', ',')
    val numbers = standardizedString.split(',')

    var sum = 0

    for (number in numbers) {
        sum += number.toInt()
    }

    println("결과 : $sum")

}
