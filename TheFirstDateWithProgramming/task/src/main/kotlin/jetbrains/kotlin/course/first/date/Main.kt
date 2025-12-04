package jetbrains.kotlin.course.first.date

fun main() {
    var firstUserAnswer = ""
    var secondUserAnswer = ""
    var thirdUserAnswer = ""

    println("Hello! I will ask you several questions.\n" +
            "Please answer all of them and be honest with me!")
    println("What is TROTEN?")
    firstUserAnswer = readlnOrNull() ?: ""
    println("How did you spend your graduation?")
    secondUserAnswer = readlnOrNull() ?: ""
    println("Why does a spider need eight legs?")
    thirdUserAnswer = readlnOrNull() ?: ""
    println("Now let's have fun!")
    println(firstQuestion)
    println(firstUserAnswer)
    println(secondQuestion)
    println(secondUserAnswer)
    println(thirdQuestion)
    println(thirdUserAnswer)
}
