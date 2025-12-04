package jetbrains.kotlin.course.last.push

// You will use this function later
fun getPattern(): String {
    println(
        "Do you want to use a pre-defined pattern or a custom one? " +
                "Please input 'yes' for a pre-defined pattern or 'no' for a custom one"
    )
    do {
        when (safeReadLine()) {
            "yes" -> {
                return choosePattern()
            }

            "no" -> {
                println("Please, input a custom picture")
                return safeReadLine()
            }

            else -> println("Please input 'yes' or 'no'")
        }
    } while (true)
}

// You will use this function later
fun choosePattern(): String {
    do {
        println("Please choose a pattern. The possible options: ${allPatterns().joinToString(", ")}")
        val name = safeReadLine()
        val pattern = getPatternByName(name)
        pattern?.let {
            return@choosePattern pattern
        }
    } while (true)
}

// You will use this function later
fun chooseGenerator(): String {
    var toContinue = true
    var generator = ""
    println("Please choose the generator: 'canvas' or 'canvasGaps'.")
    do {
        when (val input = safeReadLine()) {
            "canvas", "canvasGaps" -> {
                toContinue = false
                generator = input
            }

            else -> println("Please, input 'canvas' or 'canvasGaps'")
        }
    } while (toContinue)
    return generator
}

// You will use this function later
fun safeReadLine(): String = readlnOrNull() ?: error("Your input is incorrect, sorry")

fun getPatternHeight(pattern: String): Int = pattern.lines().size

fun fillPatternRow(patternRow: String, patternWidth: Int): String {
    if (patternRow.length <= patternWidth) {
        return "$patternRow${"$separator".repeat(patternWidth - patternRow.length)}"
    }
    throw IllegalStateException()
}

fun repeatHorizontally(pattern: String, n: Int, patternWidth: Int): String {
    val str = StringBuilder()
    for (l in pattern.lines()) {
        str.append(fillPatternRow(l, patternWidth).repeat(n))
        str.append(newLineSymbol)
    }
    return str.toString()
}

fun repeatHorizontallyWithGaps(pattern: String, n: Int, patternWidth: Int): String {
    val str = StringBuilder()
    for (l in pattern.lines()) {
        for (i in 0 until n) {
            if (i % 2 == 0) {
                str.append(fillPatternRow(l, patternWidth))
            } else {
                str.append(" ".repeat(patternWidth))
            }
        }
        str.append(newLineSymbol)
    }
    return str.toString()
}

fun dropTopLine(image: String, width: Int, patternHeight: Int, patternWidth: Int): String {
    if (patternHeight > 1) {
        return image.drop(width * patternWidth + 1)
    }
    return image
}

fun canvasGenerator(pattern: String, width: Int, height: Int): String {
    val str = StringBuilder()
    val patternWidth = getPatternWidth(pattern)
    val patternHeight = getPatternHeight(pattern)
    val horizontalPattern = repeatHorizontally(pattern, width, patternWidth)
    for (i in 0 until height) {
        if (i == 0) {
            str.append(horizontalPattern)
        } else {
            str.append(dropTopLine(horizontalPattern, width, patternHeight, patternWidth))
        }
    }
    return str.toString()
}

fun canvasWithGapsGenerator(pattern: String, width: Int, height: Int): String {
    val str = StringBuilder()
    val patternWidth = getPatternWidth(pattern)
    for (i in 0 until height) {
        if (i % 2 == 0) {
            str.append(repeatHorizontallyWithGaps(pattern, width, patternWidth))
        } else {
            if (height == 2) {
                str.append(repeatHorizontally(pattern, width, patternWidth))
            } else {
                str.append(
                    repeatHorizontallyWithGaps(pattern, width - 1, patternWidth).prependIndent(
                        " ".repeat(
                            patternWidth
                        )
                    ).removeSuffix(" ".repeat(patternWidth))
                )
            }
        }
    }
    return str.toString()
}

fun applyGenerator(pattern: String, generatorName: String, width: Int, height: Int): String =
    when (generatorName) {
        "canvas" -> canvasGenerator(pattern, width, height)
        "canvasGaps" -> canvasWithGapsGenerator(pattern, width, height)
        else -> error(IllegalStateException())
    }

fun main() {
    // Uncomment this code on the last step of the game

    val pattern = getPattern()
    val generatorName = chooseGenerator()
    println("Please input the width of the resulting picture:")
    val width = safeReadLine().toInt()
    println("Please input the height of the resulting picture:")
    val height = safeReadLine().toInt()

    println("The pattern:$newLineSymbol${pattern.trimIndent()}")

    println("The generated image:")
    println(applyGenerator(pattern, generatorName, width, height))
}
