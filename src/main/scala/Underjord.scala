@main def main(): Unit = {
    // Entry point for the program
    // You can add code here if needed
}

object Underjord:
    var x = 0
    var y = 1

    object Mullvaden:
        var x = Underjord.x + 10
        var y = Underjord.y + 9

    object Masken:
        private var x = Mullvaden.x
        var y = Mullvaden.y + 190
        def ärMullvadsmat: Boolean = x == Mullvaden.x && y == Mullvaden.y
