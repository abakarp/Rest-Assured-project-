package payloads;

public class AddProductToCartPayload 
{
	public static String postCorrectItem()
	{
		return "{\r\n"
				+ "  \"products\": [\r\n"
				+ "    {\r\n"
				+ "      \"productId\": 1,\r\n"
				+ "      \"quantity\": 10\r\n"
				+ "    },\r\n"
				+ "    {\r\n"
				+ "      \"productId\": 2,\r\n"
				+ "      \"quantity\": 20\r\n"
				+ "    }\r\n"
				+ "  ]\r\n"
				+ "}";
	}
	
	public static String postIncorrectItem()
	{
		return "{\r\n"
				+ "  \"products\": [\r\n"
				+ "    {\r\n"
				+ "      \"productId\": 1001,\r\n"
				+ "      \"quantity\": 10\r\n"
				+ "    },\r\n"
				+ "    {\r\n"
				+ "      \"productId\": 2,\r\n"
				+ "      \"quantity\": 20\r\n"
				+ "    }\r\n"
				+ "  ]\r\n"
				+ "}";
	}


}
