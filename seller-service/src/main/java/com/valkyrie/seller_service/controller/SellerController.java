package com.valkyrie.seller_service.controller;

import com.valkyrie.seller_service.model.SellerDTO;
import com.valkyrie.seller_service.service.SellerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/seller")
public class SellerController {
    private SellerService service;
    @Autowired
    private void setService(SellerService service) {this.service = service;}

    @PostMapping("/save-seller")
    public ResponseEntity<String> save(@RequestParam String token,
                                       @RequestPart MultipartFile imageFile,
                                       @RequestPart MultipartFile documentFile,
                                       @RequestParam String sellerJsonString) throws IOException {
        return service.save(token, imageFile, documentFile, sellerJsonString);
    }

    @PostMapping("/update-seller")
    public ResponseEntity<String> update(@RequestParam String token,
                                         @RequestParam String sellerJsonString) throws IOException {
        return service.update(token, sellerJsonString);
    }

    @PostMapping("/update-image")
    public ResponseEntity<String> updateImage(@RequestParam String token,
                                              @RequestPart MultipartFile imageFile) throws IOException {
        return service.updateImage(token, imageFile);
    }

    @PostMapping("/update-document")
    public ResponseEntity<String> updateDocument(@RequestParam String token,
                                                 @RequestParam MultipartFile documentFile) throws IOException {
        return service.updateDocument(token, documentFile);
    }

    //find seller
    @GetMapping("/find-seller")
    public ResponseEntity<SellerDTO> findSeller(@RequestParam String token) {return service.findSeller(token);}

    //delete products
    @DeleteMapping("/remove-products")
    public ResponseEntity<String> removeProducts(@RequestParam String token) {return service.removeProducts(token);}

    @DeleteMapping("/remove-seller")
    public ResponseEntity<String> deleteSeller(@RequestParam String token) {return service.removeSeller(token);}
}
