package blockmole
import java.awt.{Color=>JColor}
import introprog.PixelWindow


type Pos = (Int, Int)

object Color {
    val black = new JColor( 0, 0, 0)
    val mole = new JColor( 51, 51, 0)
    val soil = new JColor(153, 102, 51)
    val tunnel = new JColor(204, 153, 102)
    val grass = new JColor( 25, 130, 35)
}


object BlockWindow:
    val windowSize = (50,50)
    val blockSize = 10
    
    val window = new PixelWindow(
        width = windowSize._1 * blockSize,
        height = windowSize._2 * blockSize,
        title = "Digging Blockmole",
    )

    def block(pos: Pos)(color: JColor = JColor.gray): Unit =
        val (bx, by) = pos                     //block x, block y
        val x = bx * BlockWindow.blockSize     
        val y = by * BlockWindow.blockSize     
        BlockWindow.window.fill(x, y, BlockWindow.blockSize, BlockWindow.blockSize, color)


    def rectangle(leftTop: Pos)(size: (Int, Int))(color: JColor = JColor.gray): Unit =
        val (x0, y0) = leftTop           // startposition i rectangle
        val (w, h) = size                

        for y <- y0 until (y0 + h) do
            for x <- x0 until (x0 + w) do
                block((x, y))(color)
    
    val maxWaitMillis = 10

        def waitForKey(): String =
            window.awaitEvent(maxWaitMillis)
            while window.lastEventType != PixelWindow.Event.KeyPressed do
            window.awaitEvent(maxWaitMillis)
            window.lastKey
    
object Mole {
    def dig(): Unit =
        var x = BlockWindow.windowSize._1/2
        var y = BlockWindow.windowSize._2/2
        var quit = false
        while !quit do
            BlockWindow.block(x, y)(Color.mole)
            var molePos: Pos = (x, y)
            val key = BlockWindow.waitForKey()

            BlockWindow.block(x, y)(Color.tunnel)

            if key == "w" then y-=1
            else if key == "s" then y+=1
            else if key == "a" then x-=1
            else if key == "d" then x+=1
            else if key == "q" then quit = true
        end while
}

def drawWorld(): Unit =
    BlockWindow.rectangle(0, 0)(size = (50, 4))(Color.grass)
    BlockWindow.rectangle(0, 4)(size = (50, 46))(Color.soil)

@main def run =
    drawWorld()
    Mole.dig()
