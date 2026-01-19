import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class MapSet {

	
	public static void main(String arg[]) {
		  Map<String, String> cityCode = new HashMap<String, String>();
	        cityCode.put("India", "Kolkata");
	        cityCode.put("Russia", "Moscow");
	        cityCode.put("USA", "New York");
	 
	        Iterator<String> iterator = cityCode.keySet().iterator();
	 
	        while (iterator.hasNext()) {
	            String country = iterator.next();
	            if ("India".equals(country)) {
	                cityCode.put("India", "Delhi");
	               // cityCode.put("Pakisthan", "Lahore");
	            }
	            System.out.println("Country : " + country + ", Capitol : " + cityCode.get(country));
	        }
	}
}
