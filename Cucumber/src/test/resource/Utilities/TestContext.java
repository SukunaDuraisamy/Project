package Utilities;

import java.util.HashMap;
import java.util.Map;

public class TestContext {

	private Map<String,Object> current_context;

	public TestContext() {
		current_context = new HashMap<>();
	}
	
	public void set(String key,Object value)
	{
		current_context.put(key, value);
	}
	
	public Object get(String Key)
	{
		return current_context.get(Key);
	}
}
