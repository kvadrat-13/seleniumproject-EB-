package portfolio;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
public final class Fixture {
 private Fixture(){}
 public static String url() throws java.io.IOException {try(var stream=Fixture.class.getResourceAsStream("/shop.html")){if(stream==null)throw new java.io.IOException("Fixture missing");return "data:text/html;charset=utf-8;base64,"+Base64.getEncoder().encodeToString(stream.readAllBytes());}}
}