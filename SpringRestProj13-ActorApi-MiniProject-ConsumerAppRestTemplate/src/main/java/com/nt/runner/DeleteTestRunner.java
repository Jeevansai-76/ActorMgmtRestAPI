package com.nt.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class DeleteTestRunner implements CommandLineRunner {
	
	@Autowired
	private RestTemplate template;

	@Override
	public void run(String... args) throws Exception {
		//endpoint URL
		String endpointURL = "http://localhost:7777/SpringRestProj10-ActorApi-MiniProject/actor-api/delete/{start}/{end}";
		
		//invoke the service
		ResponseEntity<String> resp = template.exchange(endpointURL, HttpMethod.DELETE, null, String.class, 100.0,200.0);
		//get the details
		System.out.println("response status code ::"+resp.getStatusCode());
		System.out.println("response body(result) ::"+resp.getBody());
				
		System.exit(0);
	}

}
