package com.jguzman.service.impl;

import com.jguzman.dto.ProductDTO;
import com.jguzman.exception.ResourceNotFoundException;
import com.jguzman.mapper.ProductMapper;
import com.jguzman.model.Product;
import com.jguzman.repository.ProductRepository;
import com.jguzman.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public List<ProductDTO> findAll() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toDto)
                .toList();
    }

    @Override
    public ProductDTO findById(Long id) {
        Product product = this.findProductById(id);
        return productMapper.toDto(product);
    }

    @Override
    public ProductDTO create(ProductDTO productDTO) {
        Product product = productMapper.toEntity(productDTO);
        Product saved = productRepository.save(product);
        return productMapper.toDto(saved);
    }

    @Override
    public ProductDTO update(Long id, ProductDTO productDTO) {
        Product product = this.findProductById(id);

        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setUnitPrice(productDTO.getPrice());
        product.setStock(productDTO.getStock());
        return productMapper.toDto(productRepository.save(product));
    }

    @Override
    public void delete(Long id) {
        Product product = this.findProductById(id);
        productRepository.delete(product);

    }

    private Product findProductById(Long id){
        Product product = productRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Product", id));
        return product;
    }
}
