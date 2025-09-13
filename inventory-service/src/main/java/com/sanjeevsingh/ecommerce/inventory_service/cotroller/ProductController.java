package com.sanjeevsingh.ecommerce.inventory_service.cotroller;

import com.sanjeevsingh.ecommerce.inventory_service.clients.OrdersFeignClient;
import com.sanjeevsingh.ecommerce.inventory_service.dto.OrderRequestDto;
import com.sanjeevsingh.ecommerce.inventory_service.dto.ProductDto;
import com.sanjeevsingh.ecommerce.inventory_service.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;
//    private final DiscoveryClient discoveryClient;
//    private final RestClient restClient;
    private final OrdersFeignClient ordersFeignClient;

    @GetMapping("/fetchOrders")
    public String fetchFromOrderService(HttpServletRequest httpServletRequest){
        log.info(httpServletRequest.getHeader("x-custom-header"));
//        ServiceInstance orderService = (ServiceInstance) discoveryClient.getInstances("order-service").getFirst();
//       return restClient.get()
//               .uri(orderService.getUri()+"/core/helloOrders")
//               .retrieve()
//               .body(String.class);

        return ordersFeignClient.helloOrders();
    }

    @GetMapping()
    public ResponseEntity<List<ProductDto>> getAllInventory(){
        return ResponseEntity.ok(productService.getAllInventory());
    }

    @GetMapping("{productId}")
    public ResponseEntity<ProductDto> getInventoryById(@PathVariable Long productId){
        return ResponseEntity.ok(productService.getInventoryById(productId));
    }

    @PutMapping("/reduce-stocks")
    public ResponseEntity<Double> reduceStocks(@RequestBody OrderRequestDto orderRequestDto){
        Double price = productService.reduceStocks(orderRequestDto);
        return ResponseEntity.ok(price);
    }
}
