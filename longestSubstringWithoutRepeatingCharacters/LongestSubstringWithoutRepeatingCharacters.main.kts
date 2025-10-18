fun lengthOfLongestSubstring(s: String): Int {

    var maxLength = 0
    val seen = mutableSetOf<Char>()
    var left = 0

    for (right in s.indices) {
        while (s[right] in seen) {
            seen.remove(s[left])
            left++
        }
        seen.add(s[right])
        maxLength = maxOf(maxLength, right - left + 1)
    }
    return maxLength
}

fun main() {

    println(lengthOfLongestSubstring("abcabcbb"))
}

println(main())











