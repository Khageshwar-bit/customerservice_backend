package com.alpha.customerservice;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

@SpringBootApplication
public class CustomerserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerserviceApplication.class, args);
	}

   
	@Bean   
	public RestTemplate restTemplate() {
		return new RestTemplate();
	} 
	

//	  @Bean
//	    public RedisTemplate<String, Object> redisTemplate(    
//	            RedisConnectionFactory factory) {
//
//	        RedisTemplate<String, Object> template = new RedisTemplate<>();
//
//	        template.setConnectionFactory(factory);
//
//	        template.setKeySerializer(new StringRedisSerializer());
//
//	        template.setValueSerializer(
//	                new GenericJackson2JsonRedisSerializer()
//	        );
//
//	        template.setHashKeySerializer(new StringRedisSerializer());
//
//	        template.setHashValueSerializer(
//	                new GenericJackson2JsonRedisSerializer()
//	        );
//
//	        return template;
//	    }
	
	@Bean
	public RedisTemplate<String, Object> redisTemplate(
	        RedisConnectionFactory factory) {

	    ObjectMapper objectMapper = new ObjectMapper();

	    objectMapper.registerModule(new JavaTimeModule());

	    GenericJackson2JsonRedisSerializer serializer =
	            new GenericJackson2JsonRedisSerializer(objectMapper);

	    RedisTemplate<String, Object> template = new RedisTemplate<>();

	    template.setConnectionFactory(factory);

	    template.setKeySerializer(new StringRedisSerializer());
	    template.setValueSerializer(serializer);

	    template.setHashKeySerializer(new StringRedisSerializer());
	    template.setHashValueSerializer(serializer);

	    template.afterPropertiesSet();

	    return template;
	}

}
