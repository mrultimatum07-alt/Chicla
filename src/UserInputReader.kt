package game

class UserInputReader {
    fun readIntOrNull(): Int? {
        val line = readLine() ?: return null
        return line.toIntOrNull()
    }
}