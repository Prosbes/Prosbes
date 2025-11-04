object HelloScala {
  def main(args: Array[String]): Unit = {
    println("Hej från Scala! 👋")

    // En enkel variabel och loop
    val namn = "Alex"
    val nummer = List(1, 2, 3, 4, 5)

    println(s"Hej, $namn! Här är några nummer:")
    for (n <- nummer) {
      println(s"- $n kvadrerat är ${n * n}")
    }

    // En liten funktion
    def summera(a: Int, b: Int): Int = a + b

    println(s"3 + 4 = ${summera(3, 4)}")
  }
}