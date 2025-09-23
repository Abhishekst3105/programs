package mr260;

public class json {
	public static void main(String [] args) throes Exception
	{
		JSONParster j = new JSONParster();
		FileReader f = new FileReader("https://1drv.ms/t/c/BA005B76C9AB32A6/EbbshFwJxSVNptFlxE1LTkIBJQgSiFMPWOqdwUIdx7KfQQ?e=Ri0llw"):
			Object o = j.parse(f);
		JSONObject details = (JSONObject) o;
		String username = (String) details.get("username");
		String password = (String) details.get("password");
		Long age = (Long) details.get("age");
		System.out.println("name:" + usewrname);
		System.out.println("password: "+ password);
		System.out.println("age:" + age);
		
		}

}
