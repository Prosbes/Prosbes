package blockBattle

class BlockWindow(
    val nbrOfBlocks: (Int, Int),
    val title: String = "BLOCK WINDOW",
    val blockSize: Int = 14
):

    import introprog.PixelWindow
    val pixelWindow = new PixelWindow(nbrOfBlocks._1 * blockSize, nbrOfBlocks._2 * blockSize, title)

    def setBlock(pos: Pos, color: java.awt.Color): Unit = 
        pixelWindow.fill(pos.x * blockSize, pos.y * blockSize, blockSize, blockSize, color)

    def getBlock(pos: Pos): java.awt.Color = 
         pixelWindow.getPixel(pos.x * blockSize, pos.y * blockSize)


    def write(
        text: String,
        pos: Pos,
        color: java.awt.Color,
        textSize: Int = blockSize
    ): 
    Unit = pixelWindow.drawText(text, pos.x * blockSize, pos.y * blockSize, color, textSize)
    
    def nextEvent(maxWaitMillis: Int = 10): BlockWindow.Event.EventType = 
        import BlockWindow.Event._
        pixelWindow.awaitEvent(maxWaitMillis)
        pixelWindow.lastEventType match
            case PixelWindow.Event.KeyPressed => KeyPressed(pixelWindow.lastKey)
            case PixelWindow.Event.WindowClosed => WindowClosed
            case _ => Undefined


object BlockWindow:
    def delay(millis: Int): Unit = Thread.sleep(millis)

    object Event:
        trait EventType
        case class KeyPressed(key: String) extends EventType
        case object WindowClosed extends EventType
        case object Undefined extends EventType



case class Pos(x: Int, y: Int):
  // Flytta med en tupel (dx, dy)
  def moved(d: (Int, Int)): Pos = Pos(x + d._1, y + d._2)

case class KeyControl(left: String, right: String, up: String, down: String) {
    def direction(key: String): (Int, Int) = {
        if (key == left) (-1, 0)
        else if (key == right) (1, 0)
        else if (key == up) (0, -1)
        else if (key == down) (0, 1)
        else (0, 0)
    }

    def has(key: String): Boolean = {
        key == left || key == right || key == up || key == down
    }
}

class Mole(
    val name: String,
    var pos: Pos,
    var dir: (Int, Int),
    val color: java.awt.Color,
    val keyControl: KeyControl
):
    var points = 0

    override def toString =
        s"Mole[name=$name, pos=$pos, dir=$dir, points=$points]"

   /** Om keyControl.has(key) så uppdateras riktningen dir enligt keyControl */
    def setDir(key: String): Unit =
        if keyControl.has(key) then
            dir = keyControl.direction(key)

    /** Uppdaterar dir till motsatta riktningen. */
    def reverseDir(): Unit =
        dir = (-dir._1, -dir._2)

    /** Uppdaterar pos så att den blir nextPos */
    def move(): Unit =
        pos = nextPos

    /** Ger nästa position enligt riktningen dir utan att uppdatera pos */
    def nextPos: Pos =
        pos.moved(dir)