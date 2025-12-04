package jetbrains.kotlin.course.almost.done

fun trimPicture(picture: String): String = picture.trimIndent()

fun indentLine(line: String, width: Int): String {
    val str = StringBuilder()
    str.append(borderSymbol)
    str.append(separator)
    str.append(line)
    str.append("$separator".repeat(width - line.length))
    str.append(separator)
    str.append(borderSymbol)
    return str.toString()
}

fun applyBordersFilter(picture: String): String {
    val str = StringBuilder()
    val width = getPictureWidth(picture)
    str.append("$borderSymbol".repeat(width + 4))
    for (l in picture.trimIndent().lines()) {
        str.append("\n")
        str.append(indentLine(l, width))
    }
    str.append("\n")
    str.append("$borderSymbol".repeat(width + 4))
    return str.toString()
}

fun applySquaredFilter(picture: String): String {
    val str = StringBuilder()
    val width = getPictureWidth(picture)
    str.append("$borderSymbol".repeat(width + 4).repeat(2))
    for (l in picture.trimIndent().lines()) {
        str.append("\n")
        str.append(indentLine(l, width).repeat(2))
    }
    str.append("\n")
    str.append("$borderSymbol".repeat(width + 4).repeat(2))
    for (l in picture.trimIndent().lines()) {
        str.append("\n")
        str.append(indentLine(l, width).repeat(2))
    }
    str.append("\n")
    str.append("$borderSymbol".repeat(width + 4).repeat(2))
    return str.toString()
}

fun applyFilter(picture: String, filter: String): String =
    when (filter) {
        "borders" -> applyBordersFilter(picture)
        "squared" -> applySquaredFilter(picture)
        else -> error("Unknown filter")
    }

fun safeReadLine(): String = readlnOrNull()!!

fun choosePicture(): String {
    while (true) {
        println("Please choose a picture. The possible options are: ${allPictures()}")
        safeReadLine().let {
            val pic = getPictureByName(it)
            if (pic != null) {
                return pic
            }
        }
    }
}

fun getPicture(): String {
    println("Do you want to use a predefined picture or a custom one? Please input 'yes' for a predefined image or 'no' for a custom one")
    while (true) {
        when (safeReadLine()) {
            "yes" -> return choosePicture()
            "no" -> {
                println("Please input a custom picture")
                safeReadLine().let {
                    return it
                }
            }

            else -> {
                println("Please input 'yes' or 'no'")
            }
        }
    }
}

fun chooseFilter(): String {
    while (true) {
        println("Please input 'borders' or 'squared'")
        when (safeReadLine()) {
            "borders" -> return "borders"
            "squared" -> return "squared"
        }
    }
}

fun photoshop() {
    val pic = trimPicture(getPicture())
    val filter = chooseFilter()
    println("The old image: \n$pic")
    val newPic = applyFilter(pic, filter)
    println("The transformed picture: \n$newPic")
}

fun main() {
    // Uncomment this code on the last step of the game
    photoshop()
}
