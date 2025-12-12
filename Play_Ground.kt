fun main() {
   val playGround = SampleCodeGround()
     val input = intArrayOf(-4, -1, 0, 3, 5)
     
  print(playGround.FindMaxSumSubArrayOf_K_length(input, 3))
}


class SampleCodeGround() {

   fun FindMaxSumSubArrayOf_K_length(input : IntArray, subArrayLength : Int): Int {
      
      if(input.size < subArrayLength) throw RuntimeException("SubArray Length can't be greater than input Array")

      var maxSubArraySum = Int.MIN_VALUE
      var currentSum = 0
      var pointer1 = 0
      var pointer2 = pointer1+subArrayLength
     for(index in pointer1 until pointer2) {
      currentSum += input[index]
     }
      
     maxSubArraySum = currentSum   // for safety in case below loop not iterates, in case subArray == input.size

     for( index in pointer2 until input.size ) {
      currentSum = currentSum + input[pointer2] - input[pointer1] 
      if ( maxSubArraySum < currentSum) {
         maxSubArraySum = currentSum
      }
      pointer1++
      pointer2++
     }

      return maxSubArraySum
   }
}