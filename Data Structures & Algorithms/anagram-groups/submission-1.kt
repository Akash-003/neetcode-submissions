class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        // val anagramMap = mutableMapOf<String, List<String>>()
        // for(str in strs) {
        //     val sortedStr = str.toCharArray().sorted().joinToString("")
        //     anagramMap[sortedStr] = anagramMap.getOrDefault(sortedStr, emptyList()) + listOf(str)
        // }

        // return anagramMap.values.toList()
        val freqMap = mutableMapOf<List<Int>, MutableList<String>>()
        for(str in strs) {
            val count = MutableList(26) {0}
            for(c in str) {
                count[c - 'a']+=1
            }
            freqMap.getOrPut(count) { mutableListOf() }.add(str)
        }
        return freqMap.values.toList()
    }
}
