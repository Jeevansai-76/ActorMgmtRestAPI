package com.nt.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.nt.vo.ActorVO;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

//@Component
public class FindAllTestRunner implements CommandLineRunner {

	@Autowired
	private RestTemplate template;
	
	@Override
	public void run(String... args) throws Exception {
		//endpoint url
		String endpointURL = "http://localhost:7777/SpringRestProj10-ActorApi-MiniProject/actor-api/fetchAll";
		//consume the endpoint
		ResponseEntity<String> resp = template.getForEntity(endpointURL, String.class);
		//get the result
		String json_content = resp.getBody();
		System.out.println("result is::"+json_content);
		System.out.println("resp status code::"+resp.getStatusCode());
		System.out.println("resp headers::"+resp.getHeaders());
		System.out.println("=========================");
		ResponseEntity<String> resp1 = template.exchange(endpointURL, HttpMethod.GET, null, String.class);
		System.out.println("result is :::"+resp1.getBody());
		System.out.println("status code is :::"+resp1.getStatusCode());
		System.out.println("status code is :::"+resp1.getHeaders());
		//convert Json content to List<ActorVO> class object data
		ObjectMapper mapper = new ObjectMapper();
		List<ActorVO> listVO = mapper.readValue(json_content, new TypeReference<List<ActorVO>>() {});
		listVO.forEach(System.out::println);
		
		System.exit(0);
	}

}
