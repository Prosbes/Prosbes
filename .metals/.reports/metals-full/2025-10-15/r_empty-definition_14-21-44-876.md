error id: file://<WORKSPACE>/blockmole.scala:
file://<WORKSPACE>/blockmole.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -BlockWindow.blockSize.
	 -BlockWindow.blockSize#
	 -BlockWindow.blockSize().
	 -scala/Predef.BlockWindow.blockSize.
	 -scala/Predef.BlockWindow.blockSize#
	 -scala/Predef.BlockWindow.blockSize().
offset: 2429
uri: file://<WORKSPACE>/blockmole.scala
text:
```scala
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
    val windowSize = (30,50)
    val blockSize = 10
    
    val window = new PixelWindow(
        width = windowSize._1 * blockSize,
        height = windowSize._2 * blockSize,
        title = "Digging Blockmole",
        background = Color.soil
    )

    def rectangle(leftTop: Pos)(size: (Int, Int))(color: JColor = JColor.gray): Unit =
        val (x0, y0) = leftTop           // startposition i block
        val (w, h) = size                // bredd och höjd i block

        for y <- y0 until (y0 + h) do
        for x <- x0 until (x0 + w) do
        block((x, y))(color)
    
    val maxWaitMillis = 10
        def waitForKey(): String =
        window.awaitEvent(maxWaitMillis)
        while window.lastEventType != PixelWindow.Event.KeyPressed do
        window.awaitEvent(maxWaitMillis) // skip other events
        println(s"KeyPressed: ${window.lastKey}")
        .lastKey
    
object Mole {
    def dig(): Unit =
        var x = BlockWindow.windowSize._1 / 2
        var y = BlockWindow.windowSize._2 / 2
        var quit = false
        while !quit do
            BlockWindow.block(x, y)(Color.mole)
            val key = BlockWindow.waitForKey()

            BlockWindow.block(x, y)(Color.tunnel)

            if key == "w" then molePos = (molePos._1, molePos._2 - 1) // upp
            else if key == "s" then molePos = (molePos._1, molePos._2 + 1) // ner
            else if key == "a" then molePos = (molePos._1 - 1, molePos._2) // vänster
            else if key == "d" then molePos = (molePos._1 + 1, molePos._2) // höger
            else if key == "q" then quit = true
        end while
}

def drawWorld(): Unit =
    BlockWindow.rectangle(0, 0)(size = (30, 4))(Color.grass)
    BlockWindow.rectangle(0, 4)(size = (30, 46))(Color.soil)




def block(pos: Pos)(color: JColor = JColor.gray): Unit =
  val (bx, by) = pos                     // block-koordinater
  val x = bx * BlockWindow.blockSize     // pixel-x = blockindex * blockstorlek
  val y = by * BlockWindow.blockSize     // pixel-y = blockindex * blockstorlek
  BlockWindow.window.fill(x, y, BlockWindow.b@@lockSize, BlockWindow.blockSize, color)




object Main:
    drawWorld()
    
    @main def run =
        drawWorld()
        Mole.dig()
        println("Tryck på en tangent för att avsluta...")
        scala.io.StdIn.readLine()

    






```


#### Short summary: 

empty definition using pc, found symbol in pc: 