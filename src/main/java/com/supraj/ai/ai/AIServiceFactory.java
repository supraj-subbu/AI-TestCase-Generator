	package com.supraj.ai.ai;
	
	import com.supraj.ai.config.Config;
	
	public class AIServiceFactory {
	
	    public static AIService getAIService() {
	
	        String provider = Config.get("ai.provider");
	
	        if (provider == null) {
	            provider = "mock";
	        }
	
	        switch (provider.toLowerCase()) {
	
	            case "openai":
	                return new OpenAIService();
	
	            case "mock":
	            default:
	                return new MockAIService();
	            case "gemini":
	                return new GeminiAIService();
	        
	        }
	        
	        
	    }
	}