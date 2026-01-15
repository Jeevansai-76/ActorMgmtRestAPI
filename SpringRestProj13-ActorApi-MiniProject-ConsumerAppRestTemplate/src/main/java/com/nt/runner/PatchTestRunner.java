package com.nt.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

//@Component
public class PatchTestRunner implements CommandLineRunner {

	@Autowired
	private RestTemplate template;
	
	@Override
	public void run(String... args) throws Exception {
		//endpoint url
		String endpointURL = "http://localhost:7777/SpringRestProj10-ActorApi-MiniProject/actor-api/updateRemuneration/{id}/{hikePercent}";
		//register the request factory
		template.setRequestFactory(new HttpComponentsClientHttpRequestFactory());
		//invoke the service
		ResponseEntity<String> resp = template.exchange(endpointURL, HttpMethod.PATCH, null, String.class, 1000,15.0);
		//get the details
		System.out.println("Get Status code::"+resp.getStatusCode());
		System.out.println("Result is::"+resp.getBody());
		
		System.exit(0);
	}

}
