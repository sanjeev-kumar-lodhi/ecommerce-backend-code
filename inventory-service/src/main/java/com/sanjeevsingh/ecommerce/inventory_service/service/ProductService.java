package com.sanjeevsingh.ecommerce.inventory_service.service;

import com.sanjeevsingh.ecommerce.inventory_service.dto.OrderRequestDto;
import com.sanjeevsingh.ecommerce.inventory_service.dto.OrderRequestItemDto;
import com.sanjeevsingh.ecommerce.inventory_service.dto.ProductDto;
import com.sanjeevsingh.ecommerce.inventory_service.entity.Product;
import com.sanjeevsingh.ecommerce.inventory_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
    private final ModelMapper modelMapper;
    private final ProductRepository productRepository;

    public List<ProductDto> getAllInventory() {
        log.info("Fetching all inventory items ");
        List<Product> products=productRepository.findAll();
        return products.
                stream()
                .map((element) -> modelMapper.map(element, ProductDto.class))
                .collect(Collectors.toList());
    }

    public ProductDto getInventoryById(Long productId) {
        log.info("Fetching Product with Id :"+productId);
        Product product=productRepository.findById(productId)
                .orElseThrow(()-> new RuntimeException("Product not found with Id : "+productId));
        return modelMapper.map(product,ProductDto.class);

    }

    @Transactional
    public Double reduceStocks(OrderRequestDto orderRequestDto) {
        log.info("Reducing the stocks");
        Double totalPrice = 0.0;

        for(OrderRequestItemDto orderRequestItemDto : orderRequestDto.getItems()){
            Long productId = orderRequestItemDto.getProductId();
            Integer quantity = orderRequestItemDto.getQuantity();

            Product product = productRepository.findById(productId).
                    orElseThrow(()-> new RuntimeException("Product not find with id : "+productId));

            if(product.getStock()<quantity){
                throw new RuntimeException("product cannot be  fulfill for given quantity");
            }
            product.setStock(product.getStock()-quantity);
            productRepository.save(product);
            totalPrice += quantity*product.getPrice();
        }
        return totalPrice;
    }
}
