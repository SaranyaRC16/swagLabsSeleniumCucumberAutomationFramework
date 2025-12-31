package com.swaglabs.automation.utils;

import java.util.HashMap;
import java.util.Map;

public class SearchContext {
	
	Map<String, Object> map = new HashMap<String, Object>();
	
	public Object getContext(String key) {
		return map.get(key);
	}
	
	public void setContext(String key, Object value) {
		map.put(key, value);
	}
	
	
	public void clear() {
		map.clear();
	}
	
	public boolean contains(String key) {
		return map.containsKey(key);
	}

}
