import java.io.File
import java.math.BigInteger
import kotlin.concurrent.timer
import kotlin.time.DurationUnit
import kotlin.time.measureTime

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main(vararg args: String) {
    val dict = mutableMapOf<String, Long>()
    val file = File("data/word_freq.csv")
    file.forEachLine { line ->
        val split = line.split(',')
        require(split.size == 2, { "Csv should be 2 columns only." })
        val word = split[0]
        try {
            val count = split[1].toLong()
            dict[word] = count
        } catch (e: NumberFormatException) {
        }
    }

    val time = measureTime {
        args.forEach { inputWord ->
            val checker = SpellChecker(inputWord, dict.toMap())
            if (dict.contains(inputWord)) {
                println("$inputWord is correct!")
            } else {
                var correctWord: String? = null
                val time = measureTime {
                    correctWord = checker.closestWord()
                }
                if (correctWord.isNullOrEmpty()) {
                    println("No correct word found!")
                } else {
                    println("$inputWord: $correctWord")
                }
            }
        }
    }

    val wordPerSecond = "%.2f".format(1000.0/time.toInt(DurationUnit.MILLISECONDS))
    println("Time: $time $wordPerSecond words per second!")
}