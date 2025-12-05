package game

fun main() {
    println("Добро пожаловать в игру 'Угадай число'!")
    val randomGenerator = RandomNumberGenerator(1, 100)
    val game = Game(randomGenerator, UserInputReader())
    game.start()
    println("Спасибо за игру!")
}