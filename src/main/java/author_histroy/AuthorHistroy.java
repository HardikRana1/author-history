package author_histroy;
import java.io.IOException;
import java.net.*;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.*;
import com.google.gson.*;
public class AuthorHistroy {

	
	private static final String Base_URL = "https://jsonmock.hackerrank.com/api";
	private static final HttpClient CLIENT = HttpClient.newHttpClient();
	
	public static List<String> getAuthorHistroy(String authorName) throws IOException, InterruptedException
	{
		 List<String> histroy = new ArrayList<>();
		 String encodedAuthor = URLEncoder.encode(authorName, StandardCharsets.UTF_8);
		 
		 JsonObject userResponse = fetchJson(Base_URL + "/article_users?username="+ encodedAuthor); 
		 JsonArray users = userResponse.getAsJsonArray("data");
		 if(users != null && users.size() > 0)
		 {
			 String about = getText(users.get(0).getAsJsonObject(), "about");
			 if(about != null)
			 {
				 histroy.add(about);
			 }
		 }
		 
		 
		 //second url
		 String articleUrl = Base_URL + "/articles?author=" + encodedAuthor;
		 int page = 1;
		 int totalPage = 1;
		  while(page <= totalPage)
		  {
			  JsonObject result = fetchJson(articleUrl + "&page=" + page);
			   JsonElement tp = result.get("total_pages");
			   totalPage = (tp == null || tp.isJsonNull()) ? 0 : tp.getAsInt();
			   
			   JsonArray articles = result.getAsJsonArray("data"); 
			   if(articles != null)
			   {
				   for (JsonElement element : articles)
				   {
					   JsonObject article = element.getAsJsonObject();
					   String title = getText(article, "title");
					   if(title == null)
					   {
						   title = getText(article, "story_title");
					   }
					   if(title != null)
					   {
						   histroy.add(title);
					   }
				   }
			   }
			   page++;
		  }
		  return histroy;
		 
	}
	
	private static String getText(JsonObject obj, String field)
	{
		
		JsonElement el = obj.get(field);
		if(el == null || el.isJsonNull())
		{
			return null;
		}
		String value = el.getAsString();
		return value.trim().isEmpty()? null: value;
	}
	private static JsonObject fetchJson(String url) throws IOException, InterruptedException
	{
		HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
		HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
		if(response.statusCode() != 200)
		{
			throw new IOException();
		}
		return JsonParser.parseString(response.body()).getAsJsonObject();
	}
	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		String author = args.length > 0 ? args[0] : "epaga";
		List<String> history = getAuthorHistroy(author);
		history.forEach(System.out::println);

	}

}
