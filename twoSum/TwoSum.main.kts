fun simpleSolution(numbers: IntArray, target: Int): IntArray? {
    for (i in 0 until numbers.size) {
        for (j in i + 1 until numbers.size) {
            if (numbers[i] + numbers[j] == target) {
                return intArrayOf(i, j)
            }
        }
    }
    return null
}

fun IntArray?.show() = println(this?.contentToString() ?: "not found")

/** numbers = [3, 2, 4], target = 6
i=0: x=3, need=3 → not in map → store 3→0
i=1: x=2, need=4 → not in map → store 2→1
i=2: x=4, need=2 → found at index 1 → return [1, 2]**/
println(simpleSolution(intArrayOf(3, 2, 4), 6)?.show())

fun twoSumOrNull(numbers: IntArray, target: Int): IntArray? {
    val seen = HashMap<Int, Int>()
    for (i in numbers.indices) {
        val x = numbers[i]
        val need = target - x
        val j = seen[need]
        if (j != null) return intArrayOf(j, i)
        seen[x] = i
    }
    return null
}

println(twoSumOrNull(intArrayOf(7, 2, 4), 9)?.show())











