package com.example.product.service;

import com.example.product.domain.Product;
import com.example.product.dto.request.ProductRequestDto;
import com.example.product.dto.response.ProductResponseDto;
import com.example.product.repository.ProductRepository;
import com.example.seller.domain.Seller;
import com.example.seller.repository.SellerRepository;
import com.example.store.domain.Store;
import com.example.store.repository.StoreRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ProductService {

    private final SellerRepository sellerRepository;
    private final StoreRepository storeRepository;
    private final ProductRepository productRepository; // 의존성 주입 (일을 처리하는 도구들만 받아옴)


    // ================================================================================
    // 1. createProduct
    // ================================================================================
    public void createProduct( // ProductResponse X
            Long userId,
            ProductRequestDto request
    ) {

        // ==========================================
        // (verify) 1. Find a seller by userId
        // ==========================================
         Seller seller = sellerRepository
                    .findByCustomer_CustomerIdAndCustomer_DeletedFalse(userId)
                    .orElseThrow(() ->
                            new RuntimeException("Not a valid seller.")
                    );

        // ==========================================
        // (verify) 2. Find a store by seller object
        // ==========================================
        storeRepository.findBySeller(seller)
                .orElseThrow(() ->
                        new RuntimeException("No registered store found.")
                );

        // ==========================================
        // 3. Create a new Product entity
        // ==========================================
        Product product = new Product(
                seller.getSellerId(),
                request.getTitle(),
                request.getMainCategory(),
                request.getAverageRating(),
                request.getRatingNumber(),
                request.getPrice(),
                request.getImages(),
                request.getDescription()
        );

        productRepository.save(product);
        }


    // ================================================================================
    // 2. View products
    // ================================================================================

    // getStoreProducts() = view entire product
    @Transactional(readOnly = true)
    public List<ProductResponseDto> getStoreProducts(Long storeId) {

        Store store = storeRepository.findById(storeId)
                .orElseThrow(() ->
                        new RuntimeException("This store does not exist.")
                );

        List<Product> products =
                productRepository.findBySellerId(store.getSeller().getSellerId());

        return products.stream()
                .map(ProductResponseDto::new)
                .toList();
    }

    // getProduct() = view individual product details
    @Transactional(readOnly = true)
    public ProductResponseDto getProduct(Long itemId) {

        Product product = productRepository.findById(itemId)
                .orElseThrow(() ->
                        new RuntimeException("This product does not exist.")
                );

        return new ProductResponseDto(product);
    }
}

//    // =========================
//    // 상품 이미지 저장
//    // =========================
//    private String saveImage(MultipartFile image) {
//
//        // 1. 사진이 없는 경우
//        if (image == null || image.isEmpty()) {
//            return null;
//        }
//
//
//        try {
//
//            // 2. 사진을 저장할 폴더
//            Path uploadDirectory =
//                    Paths.get("uploads/products");
//
//
//            // 3. 폴더가 없으면 자동 생성
//            Files.createDirectories(uploadDirectory);
//
//
//            // 4. 파일 이름이 겹치지 않도록 UUID 생성
//            String fileName =
//                    UUID.randomUUID()
//                            + "_"
//                            + image.getOriginalFilename();
//
//
//            // 5. 최종 저장 위치
//            Path filePath =
//                    uploadDirectory.resolve(fileName);
//
//
//            // 6. 실제 파일 저장
//            image.transferTo(filePath);
//
//
//            // 7. DB에 저장할 이미지 URL 반환
//            return "/uploads/products/" + fileName;
//
//
//        } catch (IOException e) {
//
//            throw new RuntimeException(
//                    "이미지 저장에 실패했습니다."
//            );
//        }
//    }