class SpellChecker(val word: String, val dictionary: Map<String, Long>) {
    val generatedWords = mutableSetOf<String>()
    private fun oneDeletion(word: String): List<String> {
        val words = mutableListOf<String>()
        for (i in 0..<word.length) {
            val newWord = word.removeRange(i..<i + 1)
            if (generatedWords.contains(newWord)) {
                continue
            } else {
                words.add(newWord)
                generatedWords.add(newWord)
            }
        }
        return words
    }

    private fun oneTransposition(word: String): List<String> {
        val words = mutableListOf<String>()
        for (i in 0..<word.length - 1) {
            val char1 = word[i]
            val char2 = word[i + 1]
            val swapped = "$char2$char1"
            val newWord = word.replaceRange(i..i + 1, swapped)
            if (generatedWords.contains(newWord)) {
                continue
            } else {
                words.add(newWord)
                generatedWords.add(newWord)
            }
        }
        return words
    }

    private fun oneReplacement(word: String): List<String> {
        val words = mutableListOf<String>()
        for (i in 0..<word.length) {
            for (c in 'a'..'z') {
                if (word[i] == c) continue

                val newWord = word.replaceRange(i..i, "$c")
                if (generatedWords.contains(newWord)) {
                    continue
                } else {
                    words.add(newWord)
                    generatedWords.add(newWord)
                }
            }
        }
        return words
    }

    private fun oneInsertion(word: String): List<String> {
        val words = mutableListOf<String>()
        for (i in 0..word.length) {
            for (c in 'a'..'z') {
                val newWord = word.replaceRange(i, i, "$c")
                if (generatedWords.contains(newWord)) {
                    continue
                } else {
                    words.add(newWord)
                    generatedWords.add(newWord)
                }
            }
        }
        return words
    }

    fun closestWord(): String? {
        val allVariants = oneInsertion(word) + oneReplacement(word) + oneTransposition(word) + oneDeletion(word)
        val validWords = allVariants.filter { dictionary.contains(it) }
        val generated = mutableSetOf<String>()
        if (validWords.isEmpty()) {
            val twoStepsWords = mutableSetOf<String>()
            for (variant in allVariants) {
                val all = oneInsertion(variant) + oneReplacement(variant) + oneTransposition(variant) + oneDeletion(variant)
                twoStepsWords.addAll(all.filter { !generated.contains(it) && dictionary.contains(it) })
            }
            return if (twoStepsWords.isEmpty()) {
                null
            } else {
                twoStepsWords.maxBy { dictionary[it] ?: 0 }
            }
        }
        return validWords.maxBy { dictionary[it] ?: 0 }
    }
}