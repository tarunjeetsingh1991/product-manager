package com.res.server.services;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.res.server.data.Product;

@Service
public class ProductService 
{
	List<Product> list = new ArrayList<>();
	
	public ProductService()
	{
		list.add(
				Product.builder()
				.name("Demo Product 1")
				.productId(UUID.randomUUID().toString())
				.description("This is demo product 1")
				.price(12345.12)
				.build()
				);
	}
	public Product addProduct(Product p)
	{
		p.setProductId(UUID.randomUUID().toString());
		list.add(p);
		return p;
	}
	
	public List<Product> getAll()
	{
		return list;
	}
	
	public void delete(String id)
	{
		list.removeIf(p->p.getProductId().equals(id));
	}
}
