package com.inventory.product;

import com.inventory.common.ConflictException;
import com.inventory.common.PageDto;
import com.inventory.product.dto.ProductRequestDto;
import com.inventory.product.dto.ProductResponseDto;
import io.quarkus.panache.common.Page;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class ProductService {

    private static final int DEFAULT_PAGE_SIZE = 50;
    private static final int MAX_PAGE_SIZE = 100;

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductResponseDto> findAll() {
        return productRepository.findAllActive().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public PageDto<ProductResponseDto> findPage(int page, int size) {
        int safeSize = Math.min(Math.max(1, size), MAX_PAGE_SIZE);
        int safePage = Math.max(0, page);
        Page p = Page.of(safePage, safeSize);
        List<Product> list = productRepository.findAllActive(p);
        long total = productRepository.countAllActive();
        int totalPages = (int) Math.ceil((double) total / safeSize);
        PageDto<ProductResponseDto> dto = new PageDto<>();
        dto.setContent(list.stream().map(this::toResponse).collect(Collectors.toList()));
        dto.setTotalElements(total);
        dto.setTotalPages(totalPages);
        dto.setNumber(safePage);
        dto.setSize(safeSize);
        return dto;
    }

    public ProductResponseDto findById(Long id) {
        Product p = productRepository.findByIdActive(id)
                .orElseThrow(() -> new NotFoundException("Product not found: " + id));
        return toResponse(p);
    }

    @Transactional
    public ProductResponseDto create(ProductRequestDto dto) {
        if (productRepository.existsByCodeExcludingId(dto.getCode(), null)) {
            throw new ConflictException("Product code already exists: " + dto.getCode());
        }
        Product p = new Product();
        p.setCode(dto.getCode());
        p.setName(dto.getName());
        p.setPrice(dto.getPrice() != null ? dto.getPrice() : BigDecimal.ZERO);
        productRepository.persist(p);
        return toResponse(p);
    }

    @Transactional
    public ProductResponseDto update(Long id, ProductRequestDto dto) {
        Product p = productRepository.findByIdActive(id)
                .orElseThrow(() -> new NotFoundException("Product not found: " + id));
        if (productRepository.existsByCodeExcludingId(dto.getCode(), id)) {
            throw new ConflictException("Product code already exists: " + dto.getCode());
        }
        p.setCode(dto.getCode());
        p.setName(dto.getName());
        p.setPrice(dto.getPrice() != null ? dto.getPrice() : BigDecimal.ZERO);
        productRepository.persist(p);
        return toResponse(p);
    }

    @Transactional
    public void softDelete(Long id) {
        Product p = productRepository.findByIdActive(id)
                .orElseThrow(() -> new NotFoundException("Product not found: " + id));
        p.setDeletedAt(Instant.now());
        productRepository.persist(p);
    }

    private ProductResponseDto toResponse(Product p) {
        ProductResponseDto dto = new ProductResponseDto();
        dto.setId(p.getId());
        dto.setCode(p.getCode());
        dto.setName(p.getName());
        dto.setPrice(p.getPrice());
        return dto;
    }
}
