package com.nt.runner;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.nt.vo.ActorVO;

import tools.jackson.databind.ObjectMapper;

//@Component
public class PutTestRunner implements CommandLineRunner {

	@Autowired
	private RestTemplate template;
	
	@Override
	public void run(String... args) throws Exception {
		//endpoint url
		String endpointURL = "http://localhost:7777/SpringRestProj10-ActorApi-MiniProject/actor-api/updateActor";
		//prepare json content for request body
		ActorVO vo = new ActorVO();
		vo.setAid(1003);vo.setAname("Balayya Babu");vo.setAddrs("film nagar, Hyderabd");
		vo.setRemuneration(50.0);vo.setDob(LocalDate.of(1970, 10, 25));
		ObjectMapper mapper = new ObjectMapper();
		String json_content = mapper.writeValueAsString(vo);
		//prepare headers
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		//prepare HttpEntity object having json body and headers
		HttpEntity<String> entity = new HttpEntity<String>(json_content, headers);
		//invoke the service 
		ResponseEntity<String> resp = template.exchange(endpointURL, HttpMethod.PUT, entity, String.class);
		//get the details
		System.out.println("response status code ::"+resp.getStatusCode());
		System.out.println("response body(result) ::"+resp.getBody());
				
		System.exit(0);
	}

}
