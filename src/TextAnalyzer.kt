import java.io.File
import kotlin.text.split

class TextAnalyzer(file: File) {
    val content: String = file.readText()
    val wordsamount = content.split("\\s+".toRegex())
    val uniwords = wordsamount.toSet().size
    val freq = wordsamount.groupingBy{it}.eachCount()
    val max = freq.values.maxOrNull()
    val popularword = freq.filterValues {it==max}.keys
    var length: Double = 0.0
    var midlength: Double = 0.0
    init{
        for(i in freq.keys){
            length = length + i.length
        }
        midlength = length / wordsamount.size
        println("Файл существует: ${if (file.exists()) "да" else "нет"}")
        println("Содержимое файла: \n$content ")
        println("===================================")
        println("Слов: ${wordsamount.size}")
        println("Уникальных слов: $uniwords")
        println("Чаще всего повторяется слово ${popularword} - $max раз")
        println("Средняя длинна слова: ${midlength}")
    }
}