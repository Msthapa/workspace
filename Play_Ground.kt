fun main() {
   val playGround = SampleCodeGround()
     val input = "ProgressIsTheWayToWin"
     val result = playGround.MaxSubstringWithUniqueCharacters(input)
   print("result size = ${result.first}, unique character subString = ${result.second}")
}


class SampleCodeGround() {

   fun MaxSubstringWithUniqueCharacters(input : String): Pair<String, Int> {
      var result = StringBuilder()
      var size = 0
      var pointer1 = 0
      var pointer2 = 0
     
      val characterAppearanceMap = mutableMapOf<Char,Boolean>()

      for(index in 0 until input.length){
         if(characterAppearanceMap[input[index]]?:false){
            characterAppearanceMap[input[index]] = true
         }else {
            val charAppearedAt = result.indexOf(input[index])
            for(element in result.subSequence(0, charAppearedAt+1)){
               characterAppearanceMap.remove(element)
               pointer2++
            }
            result.delete(0, charAppearedAt+1)
         }
         result.append(input[index])
         if(size < result.length) {
            size = result.length
            pointer1 = pointer2
         }
      }

      return Pair(input.substring(pointer1, pointer1+size), size)
   }
}