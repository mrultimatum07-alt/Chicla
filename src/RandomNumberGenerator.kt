package game

import kotlin.random.Random

class RandomNumberGenerator(
    private val min: Int,
    private val max: Int
) {
    init {
        require(min < max) {
            "Минимальное значение должно быть меньше максимального."
        }
    }

    fun generate(): Int {
        return Random.nextInt(from = min, until = max + 1)
    }
}