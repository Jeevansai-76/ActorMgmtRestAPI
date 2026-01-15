package com.nt.runner;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.web.client.RestTemplate;

import com.nt.vo.ActorVO;

import tools.jackson.databind.ObjectMapper;

//@Component
public class SaveTestRunner implements CommandLineRunner {
	
	@Autowired	
	private RestTemplate template;

	@Override
	public void run(String... args) throws Exception {
		//endpoint url
		String endpointURL = "http://localhost:7777/SpringRestProj10-ActorApi-MiniProject/actor-api/save";
		//convert java object data to json content
		ActorVO vo = new ActorVO();
		vo.setAname("alia");vo.setAddrs("mumbai");
		vo.setDob(LocalDate.of(1990, 10, 30));
		vo.setRemuneration(77.0);
		
		ObjectMapper mapper = new ObjectMapper();
		String json_body = mapper.writeValueAsString(vo);
		System.out.println("json content::"+json_body);
		
		//prepare Http headers
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		
		//prepare HttpEntity object having headers,body
		HttpEntity<String> entity = new HttpEntity<String>(json_body, headers); 
		
		//consume the endpoint
		ResponseEntity<String> resp = template.exchange(endpointURL, HttpMethod.POST, entity, String.class);
		System.out.println("result is::"+resp.getBody());
		System.out.println("Http status code::"+resp.getStatusCode());
		System.out.println("Http headers::"+resp.getHeaders());
	}

}
