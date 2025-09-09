package com.valkyrie.product_service.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.valkyrie.product_service.config.TokenConfig;
import com.valkyrie.product_service.model.Image;
import com.valkyrie.product_service.model.ImageDTO;
import com.valkyrie.product_service.model.Product;
import com.valkyrie.product_service.model.ProductDTO;
import com.valkyrie.product_service.repository.ImageRepository;
import com.valkyrie.product_service.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

@Service
public class ProductService {
    private ProductRepository productRepo;
    @Autowired
    private void setRepository(ProductRepository productRepo) {this.productRepo = productRepo;}

    private ImageRepository imageRepo;
    @Autowired
    private void setImageRepo(ImageRepository imageRepo) {this.imageRepo = imageRepo;}

    private TokenConfig config;
    @Autowired
    private void setConfig(TokenConfig config) {this.config = config;}

    private ProductDTO getProduct(Product product) {
        List<ImageDTO> imageDTOs = product.getImages().stream().map(
                i -> new ImageDTO().setData(i.getData())
                        .setName(i.getName()).setType(i.getType()).setId(i.getId())
        ).toList();

        return new ProductDTO().setDescription(product.getDescription())
                .setExpirationDate(product.getExpirationDate())
                .setManufacturingDate(product.getManufacturingDate())
                .setId(product.getId()).setName(product.getName())
                .setSellerId(product.getSellerId()).setImages(imageDTOs);
    }

    @Transactional
    public ResponseEntity<String> save(String token,
                                       List<MultipartFile> imageFiles,
                                       String productJsonString) throws IOException {
        String sellerId = config.getUsername(token);
        Product product = new ObjectMapper().readValue(
                new String(Base64.getDecoder().decode(productJsonString)), Product.class
        );
        List<Image> images = new ArrayList<>();

        for (MultipartFile imageFile : imageFiles) {
            images.add(
                    new Image().setData(imageFile.getBytes())
                            .setProduct(product).setType(imageFile.getContentType())
                            .setName(imageFile.getOriginalFilename())
            );
        }

        String uuid = UUID.randomUUID().toString();
        product.setId(uuid).setSellerId(sellerId).setImages(images);
        productRepo.save(product);

        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Product saved successfully.....");
    }

    @Transactional
    public ResponseEntity<String> update(String productId,
                                         Product product) {
        productId = new String(Base64.getDecoder().decode(productId));
        Product presentProduct = productRepo.findById(productId).orElse(null);

        if (presentProduct != null) {
            product.setId(productId).setSellerId(presentProduct.getSellerId());

            if (!presentProduct.toString().equals(product.toString())) {
                productRepo.save(product);

                return ResponseEntity.status(HttpStatus.ACCEPTED).body("The seller updated successfully...");
            } else {

                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("There is no changes to updated....");
            }

        } else {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("There is no such product with the give id...");
        }

    }

    @Transactional
    public ResponseEntity<String> updateImage(String productId,
                                              List<MultipartFile> imageFiles) throws IOException {
        productId = new String(Base64.getDecoder().decode(productId));
        Product presentProduct = productRepo.findById(productId).orElse(null);
        List<Image> images = new ArrayList<>();

        if (presentProduct == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Product not present");
        }

        imageRepo.deleteAllByProduct(presentProduct);

        for (MultipartFile imageFile : imageFiles) {
            images.add(
                    new Image().setName(imageFile.getOriginalFilename())
                            .setType(imageFile.getContentType())
                            .setData(imageFile.getBytes()).setProduct(presentProduct)
            );
        }

        imageRepo.saveAll(images);

        return ResponseEntity.status(HttpStatus.OK).body("image updated successfully....");
    }

    @Transactional
    public ResponseEntity<ProductDTO> findProductById(String productId) {
        Product product = productRepo.findById(
            new String(Base64.getDecoder().decode(productId))
        ).orElse(null);

        if (product == null) {return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);}

        return ResponseEntity.status(HttpStatus.OK).body(getProduct(product));
    }

    @Transactional
    public ResponseEntity<List<ProductDTO>> findProductBySellerId(String sellerId) {
        sellerId = new String(Base64.getDecoder().decode(sellerId));
        List<Product> products = productRepo.findAllBySellerId(sellerId);

        if (products.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }

        List<ProductDTO> productDTOs = products.stream().map(this::getProduct).toList();

        return ResponseEntity.status(HttpStatus.OK).body(productDTOs);
    }

    @Transactional
    public ResponseEntity<List<ProductDTO>> findProductsBySearchName(String searchName) {
        List<Product> products = productRepo.findAllProductBySearchName(searchName.toLowerCase());

        if (products.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }

        List<ProductDTO> productDTOs = products.stream().map(this::getProduct).toList();

        return ResponseEntity.status(HttpStatus.OK).body(productDTOs);
    }

    @Transactional
    public ResponseEntity<String> deleteAllProductBySellerId(String sellerId) {
        sellerId = new String(Base64.getDecoder().decode(sellerId));

        if (productRepo.findAllBySellerId(sellerId).isEmpty()) {
            return ResponseEntity.status(HttpStatus.OK).body("Already deleted.....");
        }

        productRepo.deleteAllBySellerId(sellerId);

        return productRepo.findAllBySellerId(sellerId).isEmpty()?
                ResponseEntity.status(HttpStatus.OK).body("Deleted successfully......") :
                ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Deletion is not successful...");
    }

    @Transactional
    public ResponseEntity<String> deleteProductById(String productId) {
        productId = new String(Base64.getDecoder().decode(productId));

        if (productRepo.findById(productId).orElse(null) == null) {
            return ResponseEntity.status(HttpStatus.OK).body("Already deleted.....");
        }

        productRepo.deleteById(productId);

        return productRepo.findById(productId).orElse(null) == null?
                ResponseEntity.status(HttpStatus.OK).body("Deleted successfully......") :
                ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Deletion is not successful...");
    }
}
