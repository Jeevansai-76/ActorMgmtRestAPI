package com.nt.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.nt.vo.ActorVO;

import tools.jackson.databind.ObjectMapper;

//@Component
public class FindByIdTestRunner implements CommandLineRunner {
	
	@Autowired
	private RestTemplate template;

	@Override
	public void run(String... args) throws Exception {
		//endpoint url
		String endpointURL = "http://localhost:7777/SpringRestProj10-ActorApi-MiniProject/actor-api/fetchById/{id}";
		//consume the endpoint
		ResponseEntity<String> resp = template.getForEntity(endpointURL, String.class, 1000);
		//get the result
		String json_content = resp.getBody();
		System.out.println("result is::"+json_content);
		System.out.println("response status code::"+resp.getStatusCode());
		System.out.println("response headers::"+resp.getHeaders());
		System.out.println("===========================");
		String json_content1 = template.getForObject(endpointURL, String.class, 1000);
		System.out.println("result is::"+json_content1);
		//convert json object into java object
		ObjectMapper mapper = new ObjectMapper();
		ActorVO vo = mapper.readValue(json_content1, ActorVO.class);
		System.out.println("ActorVO Data::"+vo);
		System.out.println("===========================");
		ResponseEntity<String> resp1 = template.exchange(endpointURL, HttpMethod.GET, null, String.class, 1000);
		System.out.println("result is::"+resp1.getBody());
		System.out.println("resp status code::"+resp1.getStatusCode());
		System.out.println("resp headers::"+resp.getHeaders());
		System.out.println("===========================");
		ResponseEntity<ActorVO> resp2 = template.exchange(endpointURL, HttpMethod.GET, null, ActorVO.class, 1000);
		ActorVO vo1 = resp2.getBody();
		System.out.println("result is::"+vo1);
		System.out.println("resp status code::"+resp2.getStatusCode());
		System.out.println("resp headers::"+resp2.getHeaders());
		System.out.println("===========================");
		ResponseEntity<ActorVO> resp3 = template.getForEntity(endpointURL, ActorVO.class, 1000);
		ActorVO vo2 = resp2.getBody();
		System.out.println("result is::"+vo2);
		System.out.println("resp status code::"+resp3.getStatusCode());
		System.out.println("resp headers::"+resp3.getHeaders());
		
	}

}
