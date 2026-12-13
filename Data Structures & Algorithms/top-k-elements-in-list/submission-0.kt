class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray { 
        val freqMap = HashMap<Int,Int>()

        for(num in nums) {
            freqMap[num] = freqMap.getOrDefault(num, 0) + 1
        }

        val buckets = Array<MutableList<Int>>(nums.size + 1 ) {mutableListOf()}
        for ( (num, freq) in freqMap ) {
            buckets[freq].add(num)
        }
        val result = IntArray(k)
        var index = 0
        for (freq in buckets.lastIndex downTo 1) {
            for (num in buckets[freq]) { 
                result[index++] = num 
                if(index == k) return result
            }
        }
        
        return result
    }
}
