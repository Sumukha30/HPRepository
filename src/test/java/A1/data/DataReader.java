package A1.data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.testng.annotations.DataProvider;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.base.Charsets;
//import java.nio.charset.StandardCharsets;

public class DataReader {
//	@DataProvider(name = "getData")
	public List<HashMap<String, String>> getJsonDataToMap() throws IOException
	{
		//read json to string
		String jsonContent = FileUtils.readFileToString(new File(System.getProperty("user.dir")+"//src//test//java//A1//data//PurchaseOrder.json"),
				StandardCharsets.UTF_8);
		//sting to hashmap using jackson databinding
		ObjectMapper mapper= new ObjectMapper();
		
		List<HashMap<String,String>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){
		});
		//{map}{map1}
		return data;
	}
	
}
