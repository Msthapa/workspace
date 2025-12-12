/* 
   => Condition : Input Array/ String Should be Sorted 
*/

fun findIfTwoSum(input : IntArray, target : Int): Boolean {
   var pointer1 = 0
   var pointer2 = input.size-1

   while(pointer1 < pointer2){

      when {
         input[pointer1] + input[pointer2] == target -> {
            println("first indices $pointer1 and second indices $pointer2")
            return true
         }
         input[pointer1]+input[pointer2] > target -> {
            pointer2--     // Right pointer decreses when two sum is greater than target 
         }
         else {
            pointer1++  // Left pointer increases when two sum is less than target
         }
      }
   }
   return false      // didn't fow two element whose sum makes target
}