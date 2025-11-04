package blockbattle

import java.awt.Color

object Main:

  @main def run(): Unit =
    // Skapa fönster med 30x20 block och blockstorlek 14 pixlar
    val bw = new BlockWindow((30, 20), "Mullvadens värld", 14)

    // Rita några block
    bw.setBlock(Pos(5, 5), Color.GREEN)
    bw.setBlock(Pos(6, 5), Color.GREEN)
    bw.setBlock(Pos(7, 5), Color.GREEN)
    bw.setBlock(Pos(10, 10), Color.BLUE)

    // Eventloop
    var quit = false
    while !quit do
      val e = bw.nextEvent()

      e match
        case BlockWindow.Event.Undefined => // gör inget
        case BlockWindow.Event.WindowClosed =>
          println("Fönstret stängdes — avslutar...")
          quit = true
        case other =>
          println(s"Händelse: $other")

      BlockWindow.delay(200)

    println("Programmet avslutat.")