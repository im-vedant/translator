val scala3Version = "3.7.1"

lazy val root = project
  .in(file("."))
  .settings(
    name := "translator",
    version := "0.1.0-SNAPSHOT",
    scalaVersion := scala3Version,
    libraryDependencies ++= Seq(
      "org.scalameta" %% "munit" % "1.0.0" % Test,
      "com.softwaremill.sttp.client3" %% "core" % "3.9.5",
      "com.softwaremill.sttp.client3" %% "circe" % "3.9.5",
      "io.circe" %% "circe-generic" % "0.14.6",
      "io.circe" %% "circe-parser" % "0.14.6",
      "org.llm4s" %% "core" % "0.1.16"
    )
  )
