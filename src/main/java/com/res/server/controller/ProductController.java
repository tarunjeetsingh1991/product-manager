package com.res.server.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.res.server.data.Product;
import com.res.server.services.ProductService;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController 
{
	@Autowired
	ProductService service;

	public ProductController(ProductService service) 
	{
		this.service = service; 
	} 
	
	//create product
	
	@PostMapping
	public Product createProduct(@RequestBody Product p)
	{
		return service.addProduct(p);
	}
	
	//get products
	
	@GetMapping
	public List<Product> getAll()
	{
		return service.getAll();
	}
	
	
	//delete product
	
	@DeleteMapping
	public void deleteProduct(@PathVariable String id)
	{
		service.delete(id);
	}
}
