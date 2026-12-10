name := "expressions-scala"
version := "0.4"
scalaVersion := "3.9.0"

scalacOptions ++= Seq(
  "-deprecation",
  "-feature",
  "-unchecked",
  "-language:strictEquality",
  "-Wunused:all",
  "-Wvalue-discard",
  "-Wnonunit-statement",
  "-Yexplicit-nulls",
  "-Wsafe-init"
) ++ Option.when(sys.env.contains("CI"))("-Werror")

libraryDependencies ++= Seq(
  "org.scala-lang.modules" %% "scala-parser-combinators" % "2.5.0",
  "org.json4s"             %% "json4s-native"            % "4.1.0-M8",
  "org.scalameta" %% "munit" % "1.3.6" % Test
)

enablePlugins(JavaAppPackaging)
enablePlugins(ScraiPlugin)
