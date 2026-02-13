package com.nitte.login_project.controller;

import com.nitte.login_project.entity.Product;
import com.nitte.login_project.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@CrossOrigin("*")
public class ProductController {

    @Autowired
    ProductRepo repo;
 @PostMapping("/send")
  public String sendProduct(@RequestBody Product fp)
  {

      Product nProduct=new Product();
      nProduct.setName(fp.getName());
      nProduct.setPrice(fp.getPrice());
      nProduct.setQuantity(fp.getQuantity());

      repo.save(nProduct);
      return "data saved";
  }



  @GetMapping("/read")
          public List<Product> readProduct()
  {
   List<Product> li=  repo.findAll();
   return li;
  }
}
