case class Pt(x: Int = 0, y: Int = 0):
    def moved(dx: Int = 0, dy: Int = 0): Pt = Pt(x + dx, y + dy)


class MutablePt(private var p: (Int, Int) = (0, 0)):
    def x: Int = p._1
    def y: Int = p._2
    def move(dx: Int = 0, dy: Int = 0) = { p = (x + dx, y + dy); this }
    override def toString = s"MPt($x,$y)"

@main def run(): Unit =
    val p3 = MutablePt() 
    println(p3) // MPt(5,6)