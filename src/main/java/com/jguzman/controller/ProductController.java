package com.jguzman.controller;

import com.jguzman.dto.ApiResponse;
import com.jguzman.dto.ProductDTO;
import com.jguzman.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;


    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductDTO>>> findAll(){
        return ResponseEntity.ok(ApiResponse.ok(productService.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductDTO>> findById(@PathVariable("id") Long id){
        return ResponseEntity.ok(ApiResponse.ok(productService.findById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProductDTO>> create(@RequestBody ProductDTO productDTO){

        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(productService.create(productDTO)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductDTO>> update(@PathVariable("id") Long id, @RequestBody ProductDTO productDTO){
        return ResponseEntity.ok(ApiResponse.ok(productService.update(id, productDTO)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") Long id){
        productService.delete(id);

        ApiResponse apiResponse = ApiResponse.<Void>builder()
                .success(true)
                .status(200)
                .message("Product deleted succesfully")
                .build();



        return ResponseEntity.ok(apiResponse);
    }


}
