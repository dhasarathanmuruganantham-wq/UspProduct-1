package com.UseProductController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.PojoProduct.PojoProduct;

@RestController
public class UseProductController {
	   @Autowired
	   RestTemplate rt;
	  
	@GetMapping(value="/getAllProd") 
	public List<PojoProduct> getprodtax()
	{
		String url1="http://localhost:3000/pmp/api/getAll";
		String  url2="http://localhost:2000/gmp/api/gettax/";
		
	List<PojoProduct> x=rt.exchange(url1,HttpMethod.GET,null,new ParameterizedTypeReference <List<PojoProduct>>() {}).getBody();


	x.forEach(y->{
		Integer tax=rt.exchange(url2+y.getHsncode(),HttpMethod.GET,null,Integer.class).getBody();
	     
		y.setProductprice(y.getProductprice()+y.getProductprice()*tax/100);
		
	});
	    return x; 
	}
	   
}
