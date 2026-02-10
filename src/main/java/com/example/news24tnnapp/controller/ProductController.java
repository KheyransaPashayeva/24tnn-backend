package com.example.news24tnnapp.controller;

import com.example.news24tnnapp.model.request.ProductRequest;
import com.example.news24tnnapp.model.response.ProductResponse;
import com.example.news24tnnapp.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // URL: POST /api/v1/products
    @PostMapping
    @Operation(summary = "Yeni məhsul yarat", description = "Ad və Təsvir çoxdillidir (Map).")
    public ResponseEntity<ProductResponse> createProduct(@RequestBody ProductRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.createProduct(request));
    }

    // 2. ID İLƏ GƏTİR (GET)
    // URL: GET /api/v1/products/5
    @GetMapping("/{id}")
    @Operation(summary = "Məhsulu ID ilə gətir")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    // 3. FİLTRLƏMƏK (Kateqoriya və Brend)
    // URL: GET /api/v1/products?categoryId=2&brand=Samsung
    // Və ya sadəcə: GET /api/v1/products?categoryId=2
    @GetMapping
    @Operation(summary = "Məhsulları Gətir", description = "Kateqoriya, Brend, Səhifələmə və Sıralama ilə")
    public ResponseEntity<Page<ProductResponse>> getProducts(
            @RequestParam Long categoryId,
            @RequestParam(required = false) String brand,
            @RequestParam(defaultValue = "0") int page,       // Default: 0-cı səhifə
            @RequestParam(defaultValue = "10") int size,      // Default: 10 məhsul
            @RequestParam(defaultValue = "id_desc") String sort // Default: Ən yenilər
    ) {
        // Service-in yeni metodunu çağırırıq
        return ResponseEntity.ok(productService.getAllProductsCategoryAndBrand(categoryId, brand, page, size, sort));
    }

    // 4. MÜQAYİSƏ (Comparison)
    // URL: GET /api/v1/products/compare?ids=1,5,8
    @GetMapping("/compare")
    @Operation(summary = "Müqayisə üçün məhsullar", description = "Seçilən ID-lərin siyahısını göndər.")
    public ResponseEntity<List<ProductResponse>> getProductsForComparison(@RequestParam List<Long> ids) {
        return ResponseEntity.ok(productService.getProductsForComparison(ids));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Məhsulu yenilə")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable Long id,
            @RequestBody ProductRequest request) {

        return ResponseEntity.ok(productService.updateProduct(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Məhsulu sil")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok("Məhsul uğurla silindi. ID: " + id);
    }
}