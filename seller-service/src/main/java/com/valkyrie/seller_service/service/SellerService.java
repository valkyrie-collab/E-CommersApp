package com.valkyrie.seller_service.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.valkyrie.seller_service.config.TokenConfig;
import com.valkyrie.seller_service.feign.ProductFeignController;
import com.valkyrie.seller_service.model.*;
import com.valkyrie.seller_service.repository.DocumentRepository;
import com.valkyrie.seller_service.repository.ImageRepository;
import com.valkyrie.seller_service.repository.SellerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Base64;
import java.util.List;

@Service
public class SellerService {
    private SellerRepository repo;
    @Autowired
    private void setRepo(SellerRepository repo) {this.repo = repo;}

    private ImageRepository imageRepo;
    @Autowired
    private void setImageRepo(ImageRepository imageRepo) {this.imageRepo = imageRepo;}

    private DocumentRepository docRepo;
    @Autowired
    private void setDocRepo(DocumentRepository docRepo) {this.docRepo = docRepo;}

    private TokenConfig config;
    @Autowired
    private void setConfig(TokenConfig config) {this.config = config;}

    private ProductFeignController feign;
    @Autowired
    private void setFeign(ProductFeignController feign) {this.feign = feign;}

    public ResponseEntity<String> save(String token,
                                       MultipartFile imageFile,
                                       MultipartFile documentFile,
                                       String sellerJsonString) throws IOException {
        String username = config.getUsername(token);
        Seller seller = new ObjectMapper().readValue(
                new String(Base64.getDecoder().decode(sellerJsonString)), Seller.class
        );
        Image image = new Image().setName(imageFile.getOriginalFilename())
                .setType(imageFile.getContentType()).setSeller(seller)
                .setData(imageFile.getBytes());
        Document document = new Document().setName(documentFile.getOriginalFilename())
                .setType(documentFile.getContentType()).setSeller(seller)
                .setData(documentFile.getBytes());
        seller.setId(username).setImage(image).setDocument(document);

        if (repo.findById(username).orElse(null) != null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Cannot add already existing user....");
        }

        repo.save(seller);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Seller saved succcessfully.....");
    }

    public ResponseEntity<String> update(String token,
                                         String sellerJsonString) throws IOException {
        String username = config.getUsername(token);
        Seller seller = new ObjectMapper().readValue(
                new String(Base64.getDecoder().decode(sellerJsonString)), Seller.class
        );

        seller.setId(username);
        Seller presentSeller = repo.findById(username).orElse(null);

        if (presentSeller != null) {

            if (!presentSeller.toString().equals(seller.toString())) {
                repo.save(seller);

                return ResponseEntity.status(HttpStatus.ACCEPTED).body("update successful...");
            } else {

                return ResponseEntity.status(HttpStatus.OK).body("Nothing to update");
            }

        } else {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No seller with Id present...");
        }

    }

    public ResponseEntity<String> updateImage(String token, MultipartFile imageFile) throws IOException {
        String username = config.getUsername(token);
        Seller seller = repo.findById(username).orElse(null);

        if (seller == null) {return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No such seller present..");}

        Image image = new Image().setData(imageFile.getBytes())
                .setName(imageFile.getOriginalFilename())
                .setType(imageFile.getContentType()).setSeller(seller);
        imageRepo.deleteProfileImageBySellerId(seller.getId());
        imageRepo.save(image);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("image updated successfully......");
    }

    public ResponseEntity<String> updateDocument(String token, MultipartFile documentFile) throws IOException {
        String username = config.getUsername(token);
        Seller seller = repo.findById(username).orElse(null);

        if (seller == null) {return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No such seller present...");}

        Document document = new Document().setData(documentFile.getBytes())
                .setName(documentFile.getOriginalFilename())
                .setType(documentFile.getContentType()).setSeller(seller);
        docRepo.deleteDocumentBySellerId(seller.getId());
        docRepo.save(document);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("document updated succesfully....");
    }

    //product dto left by using feign
    public ResponseEntity<SellerDTO> findSeller(String token) {
        String username = config.getUsername(token);
        Seller seller = repo.findById(username).orElse(null);

        if (seller == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new SellerDTO().setUsername("null Seller"));
        }

        ResponseEntity<List<ProductDTO>> response = feign.findProductsById(
                Base64.getEncoder().encodeToString(username.getBytes())
        );

        if (!response.getStatusCode().equals(HttpStatusCode.valueOf(200))) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new SellerDTO().setUsername("response error"));
        }

        if (response.getBody() == null || response.getBody().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new SellerDTO().setUsername("null response body"));
        }

        DocumentDTO documentDTO = new DocumentDTO().setData(seller.getDocument().getData())
                .setId(seller.getDocument().getId()).setName(seller.getDocument().getName())
                .setType(seller.getDocument().getType());
        ImageDTO imageDTO = new ImageDTO().setId(seller.getImage().getId())
                .setData(seller.getImage().getData()).setType(seller.getImage().getType())
                .setName(seller.getImage().getName());
        SellerDTO sellerDTO = new SellerDTO().setProductDTOs(response.getBody())
                .setDocument(documentDTO).setImage(imageDTO).setUsername(username)
                .setAddress(seller.getAddress()).setEmail(seller.getEmail())
                .setFirstName(seller.getFirstName()).setSecondName(seller.getSecondName())
                .setNumber(seller.getNumber());

        return ResponseEntity.status(HttpStatus.OK).body(sellerDTO);
    }

    //delete all product by seller Id by using feign
    public ResponseEntity<String> removeProducts(String token) {
        ResponseEntity<String> response = feign.deleteProductsBySellerId(
                Base64.getEncoder().encodeToString(config.getUsername(token).getBytes())
        );

        if (!response.getStatusCode().equals(HttpStatusCode.valueOf(200))) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("products not deleted");
        }

        return ResponseEntity.status(HttpStatus.OK).body(response.getBody());
    }

    public ResponseEntity<String> removeSeller(String token) {
        String username = config.getUsername(token);

        if (repo.findById(username).orElse(null) == null) {
            return ResponseEntity.status(HttpStatus.OK).body("The Seller has already been removed successfully...");
        }

        //delete all product by seller id by using feign
        ResponseEntity<String> response = feign.deleteProductsBySellerId(
                Base64.getEncoder().encodeToString(username.getBytes())
        );

        if (!response.getStatusCode().equals(HttpStatusCode.valueOf(200))) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("products not deleted");
        }

        repo.deleteById(username);

        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Delete successfully..");
    }
}
