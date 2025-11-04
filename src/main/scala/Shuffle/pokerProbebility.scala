package poker

import scala.collection.immutable.ArraySeq

object PokerProbability:

  /**
   * For a given number of iterations, shuffles a deck, draws a hand and
   * returns a sequence with the frequency of each hand category.
   * Prints a dot every dotStep iteration
   */
  def register(n: Long, deck: Deck, dotStep: Long = 1e6.toLong): ArraySeq[Int] = 
    // 1. Skapa en lokal, FÖRÄNDERLIG (mutable) array för att lagra frekvenserna.
    //    En vanlig Array är snabbast för att uppdatera värden i en loop.
    //    Storleken bestäms av antalet kategorier i HandCategory.
    val frequencies = Array.fill(Hand.Category.values.length)(0)

    println(s"Simulering startad")
    
    // 2. Huvudloopen som körs 'n' gånger.
    for i <- 1L to n do
      // 3. Utför en spelomgång
      deck.shuffle()
      val hand = Hand.from(deck)      // Skapa en hand med 'from'
      val category = hand.category     // Kategorisera handen med 'category'
      
      // 4. Uppdatera rätt räknare i vår lokala array.
      //    'category.ordinal' ger oss det unika indexet för kategorin.
      frequencies(category.ordinal) += 1
    
    // 6. Efter loopen är klar, städa upp och returnera resultatet.
    println("\nSimulering slutförd.")
    
    // 7. Konvertera den lokala, muterbara Array:en till en OFÖRÄNDERLIG (immutable)
    //    ArraySeq innan den returneras. Detta uppfyller kravet i uppgiften.
    frequencies.to(ArraySeq)
  end register

  @main def simulate: Unit = 
    val defaultIter = 5
    val in = scala.io.StdIn.readLine(s"number of million iterations ($defaultIter): ")
    val n = (in.toIntOption.getOrElse(defaultIter) * 1e6).toLong
    val deck = Deck.full()
    val t0 = System.currentTimeMillis()
    val frequencies = register(n, deck)
    for c <- Hand.Category.values do
        val name = c.toString
        val percentages = frequencies(c.ordinal).toDouble / n * 100
        println(f"$name%16s $percentages%10.6f%%")
    end for
    val secs = (System.currentTimeMillis() - t0)/1000.0
    println:
      f"\n*** Total execution time: $secs%3.2f seconds"