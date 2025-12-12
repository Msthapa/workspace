/*

Reversing the Array or String. Array not required to be Sorted.
This program modifying the input.

*/

fun ReverseArray(input : IntArray): IntArray {
    if(input.size == 1) return input
      var pointer1 = 0
      var pointer2 = input.size -1 //last element indices

      while(pointer1 < pointer2) {
       val tempStoredElement = input[pointer1]
       input[pointer1] = input[pointer2]
       input[pointer2] = tempStoredElement
       pointer1++
       pointer2--
      }
      return input
}