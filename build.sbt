name := "ScalaO"

version := "0.1"

scalaVersion := "3.7.2"

// lägger till alla jar-filer i lib/
Compile / unmanagedJars ++= {
  val base = baseDirectory.value
  (base / "lib" * "*.jar").classpath
}
