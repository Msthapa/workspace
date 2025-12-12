/*

 Given Sorted Array which can have negative integers, after squaring each element
 output Array also should be sorted.

*/

fun squareSortedArray(input : IntArray): IntArray {
      
      if(input.size == 0) return input
      var pointer1 = 0
      var pointer2 = input.size - 1
      while(pointer1 <= pointer2){
        val squaredFirstElement = input[pointer1] * input[pointer1]
        val SquaredSecondElement = input[pointer2] * input[pointer2]
        if(squaredFirstElement > SquaredSecondElement) {
          input[pointer1] = input[pointer2]
          input[pointer2] = squaredFirstElement
        } else {
         input[pointer2] = SquaredSecondElement
        }
         pointer2--
      }
      println("Output = ${input.joinToString()}")
      return input
   }