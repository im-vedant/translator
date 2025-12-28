import sttp.client3.*
import sttp.client3.circe.*
import io.circe.generic.auto.*
import io.circe.parser.*
import scala.io.StdIn


case class Payload (
  model: String,
  prompt: String,
  stream: Boolean,
  system: String
)
case class APIResponse(
  response: String,
)
@main
def main(): Unit = {
  while(true) {
    print("Enter text to translate: ")
    val text = StdIn.readLine().trim()
    print("Enter target language: ")
    val targetLanguage = StdIn.readLine().trim()
    translate(text, targetLanguage)
  }

}

def translate(text: String, targetLanguage: String): Unit = {
  println("Translating...")
  val backend = HttpClientSyncBackend()
  val request = basicRequest
    .post(uri"http://localhost:11434/api/generate")
    .body(
      Payload(
        "llama3.1:8b",
        text,
        false,
        s"Translate the following text to $targetLanguage"
      )
    )

    val response = request.send(backend)
    response.body match {
      case Left(error) => println(error)
      case Right(body) =>
        decode[APIResponse](body) match {
          case Left(err) => println(err)
          case Right(parsed) => println(s"Output: ${parsed.response}")
        }
        
    }
}
