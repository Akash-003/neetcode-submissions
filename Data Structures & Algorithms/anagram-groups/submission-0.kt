class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val anagramMap = mutableMapOf<String, List<String>>()
        for(str in strs) {
            val sortedStr = str.toCharArray().sorted().joinToString("")
            anagramMap[sortedStr] = anagramMap.getOrDefault(sortedStr, emptyList()) + listOf(str)
        }

        return anagramMap.values.toList()
    }
}
