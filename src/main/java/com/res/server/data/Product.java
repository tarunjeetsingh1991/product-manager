package com.res.server.data;

import lombok.*;

@Data
@Builder
public class Product 
{
	String productId, name, description;
	double price;
}
