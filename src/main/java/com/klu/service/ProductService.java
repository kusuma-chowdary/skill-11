package com.klu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.Product;
import com.klu.repository.ProductRepository;

@Service
public class ProductService {
 @Autowired
 private ProductRepository productRepository;
 
 public Product addProduct(Product product) {
  return productRepository.save(product);
 }
 public List<Product> getAllProducts(){
  return productRepository.findAll();
 }
 public Product getByProdductId(Long id) {
  return productRepository.findById(id).orElse(null);
 }
 public Product updateProduct(Long id, Product product) {
  Product existing=productRepository.findById(id).orElse(null);
  if(existing!=null) {
   existing.setName(product.getName());
   existing.setPrice(product.getPrice());
   existing.setQuantity(product.getQuantity());
   existing.setImageUrl(product.getImageUrl());
   productRepository.save(existing);
   return existing;
  }
  return null;
 }
 public void deleteProduct(Long id) {
  productRepository.deleteById(id);
 }

}