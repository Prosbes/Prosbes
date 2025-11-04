error id: 3CC5E9C4AADE91D753605C84EA001770
file://<WORKSPACE>/src/main/scala/Shuffle/deck.scala
### java.lang.IndexOutOfBoundsException: -1

occurred in the presentation compiler.



action parameters:
offset: 1123
uri: file://<WORKSPACE>/src/main/scala/Shuffle/deck.scala
text:
```scala
package poker
import scala.util.Random
import scala.collection.immutable.ArraySeq

class Deck private (val initCards: ArraySeq[Card]):
  private var cards: Array[Card] = initCards.toArray

  def reset(): Unit = cards = initCards.toArray

  def apply(i: Int): Card = cards(i)

  def toSeq: ArraySeq[Card] = cards.to(ArraySeq)

  def show: String = cards.map(_.show).mkString(" ")

  def peek(n: Int): ArraySeq[Card] = 
    cards.take(n).to(ArraySeq)

  def remove(n: Int): ArraySeq[Card] =
    val init = peek(n)
    cards = cards.drop(n)
    init
  end remove

  def prepend(moreCards: Card*): Unit = 
    cards = (moreCards ++ cards).toArray

  /** Swaps cards at position a and b. */
  def swap(a: Int, b: Int): Unit = 
    val temp = cards(a)
    cards(a) = cards(b)
    cards(b) = temp
    



  /** Randomly reorders the cards in this deck. */
  def shuffle(): Unit = 
    val random = new Random()
    for i <- cards.indices.reverse do
      val j = random.nextInt(i + 1)
      swap(i, j)


  def tally(): Unit = 
    val tally = Array (0)(12)
    var i=0
    while i < cards.length do
      val count = 
      tally[@@] = count
      i += 1
    end while






object Deck:
  def apply(cards: Seq[Card]): Deck = new Deck(cards.to(ArraySeq))

  /** Creates a new full Deck with 52 cards in rank and suit order. */
  def full(): Deck =
    val cards = for
      suit <- Card.Suit.values
      rank <- Card.Rank.values
    yield Card(rank, suit)
    Deck(cards)

    
```


presentation compiler configuration:
Scala version: 3.7.2-bin-nonbootstrapped
Classpath:
<WORKSPACE>/.bloop/scalao/bloop-bsp-clients-classes/classes-Metals-Qw7Usz1hSbO2kaANPJeUSg== [exists ], <HOME>/Library/Caches/bloop/semanticdb/com.sourcegraph.semanticdb-javac.0.11.1/semanticdb-javac-0.11.1.jar [exists ], <WORKSPACE>/lib/introprog_3-1.4.0.jar [exists ], <HOME>/Library/Caches/Coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala3-library_3/3.7.2/scala3-library_3-3.7.2.jar [exists ], <HOME>/Library/Caches/Coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala-library/2.13.16/scala-library-2.13.16.jar [exists ], <WORKSPACE>/.bloop/scalao/bloop-bsp-clients-classes/classes-Metals-Qw7Usz1hSbO2kaANPJeUSg==/META-INF/best-effort [missing ]
Options:
-Xsemanticdb -sourceroot <WORKSPACE> -Ywith-best-effort-tasty




#### Error stacktrace:

```
scala.collection.LinearSeqOps.apply(LinearSeq.scala:129)
	scala.collection.LinearSeqOps.apply$(LinearSeq.scala:128)
	scala.collection.immutable.List.apply(List.scala:79)
	dotty.tools.dotc.util.Signatures$.applyCallInfo(Signatures.scala:244)
	dotty.tools.dotc.util.Signatures$.computeSignatureHelp(Signatures.scala:104)
	dotty.tools.dotc.util.Signatures$.signatureHelp(Signatures.scala:88)
	dotty.tools.pc.SignatureHelpProvider$.signatureHelp(SignatureHelpProvider.scala:46)
	dotty.tools.pc.ScalaPresentationCompiler.signatureHelp$$anonfun$1(ScalaPresentationCompiler.scala:482)
```
#### Short summary: 

java.lang.IndexOutOfBoundsException: -1