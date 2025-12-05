package game

class Game(
    private val randomNumberGenerator: RandomNumberGenerator,
    private val inputReader: UserInputReader
) {
    private var secretNumber: Int = 0
    private var attempts: Int = 0
    private var isRunning: Boolean = false

    fun start() {
        isRunning = true
        secretNumber = randomNumberGenerator.generate()
        attempts = 0
        println("Я загадал число от 1 до 100. Попробуйте угадать!")
        gameLoop()
    }

    private fun gameLoop() {
        while (isRunning) {
            print("Ваш вариант: ")
            val guess = inputReader.readIntOrNull()
            if (guess == null) {
                println("Введите корректное целое число.")
                continue
            }
            attempts++
            handleGuess(guess)
        }
    }

    private fun handleGuess(guess: Int) {
        when {
            guess < secretNumber -> println("Загаданное число больше.")
            guess > secretNumber -> println("Загаданное число меньше.")
            else -> {
                println("Поздравляю! Вы угадали число $secretNumber за $attempts попыток.")
                isRunning = false
            }
        }
    }
}