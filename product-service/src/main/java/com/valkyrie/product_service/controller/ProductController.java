package com.valkyrie.product_service.controller;

import com.valkyrie.product_service.model.Product;
import com.valkyrie.product_service.model.ProductDTO;
import com.valkyrie.product_service.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/product")
public class ProductController {
    private ProductService service;
    @Autowired
    private void setService(ProductService service) {this.service = service;}

    @PostMapping("/save-product")
    public ResponseEntity<String> save(@RequestParam String token,
                                       @RequestPart List<MultipartFile> imageFiles,
                                       @RequestParam String productJsonString) throws IOException {
        return service.save(token, imageFiles, productJsonString);
    }

    @PostMapping("/update-product")
    public ResponseEntity<String> update(@RequestParam String productId,
                                         @RequestBody Product product) {
        return service.update(productId, product);
    }

    @PostMapping("/update-product-images")
    public ResponseEntity<String> update(@RequestParam String productId,
                                         @RequestPart List<MultipartFile> imageFiles) throws IOException {
        return service.updateImage(productId, imageFiles);
    }

    @GetMapping("/find-product-by-id")
    public ResponseEntity<ProductDTO> findById(@RequestParam String productId) {
        return service.findProductById(productId);
    }
    

    @GetMapping("/find-products-by-seller-id")
    public ResponseEntity<List<ProductDTO>> findProductsById(@RequestParam String sellerId) {
        return service.findProductBySellerId(sellerId);
    }

    @GetMapping("/find-products-by-search-word")
    public ResponseEntity<List<ProductDTO>> findProductsByWord(@RequestParam String searchWord){
        return service.findProductsBySearchName(searchWord);
    }

    @DeleteMapping("/delete-products-by-seller-id")
    public ResponseEntity<String> deleteProductsBySellerId(@RequestParam String sellerId) {
        return service.deleteAllProductBySellerId(sellerId);
    }

    @DeleteMapping("/delete-product-by-id")
    public ResponseEntity<String> deleteProductById(@RequestParam String id) {
        return service.deleteProductById(id);
    }
}
