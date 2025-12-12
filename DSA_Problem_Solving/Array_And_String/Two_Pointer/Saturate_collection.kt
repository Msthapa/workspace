/*
 This algo used for saturation (separating similar elements) in a fix set of item. 
 Array is not sorted
*/

fun saturateElements(input : IntArray): IntArray {
      var pointer0 = 0
      var pointer1 = 1
      var pointer2 = input.size-1
      if(input.size == 2){
        if(input[pointer0] > input[pointer1]){
         val tempValue = input[pointer0]
         input[pointer0] = input[pointer1]
         input[pointer1] = tempValue
        }
        return input
      }
      // General Algo

      while (pointer2 >= pointer0 && pointer2 >= pointer1) {
         var tempValue : Int       
         if(input[pointer0]==0){
            pointer0++
         }
         if(input[pointer1]==1){
            pointer1 ++
         }
         if(input[pointer2]==2){
            pointer2--
         }
         if(input[pointer0] == 1){
           tempValue = input[pointer0]
           input[pointer0] = input[pointer1]
           input[pointer1] = tempValue
           pointer1++
         }
         if(input[pointer0] == 2){
           tempValue = input[pointer0]
           input[pointer0] = input[pointer2]
           input[pointer2] = tempValue
           pointer2--
         }
         if(pointer0 >= pointer1){
            pointer1 = pointer0 + 1
         }
      }
      return input
   }