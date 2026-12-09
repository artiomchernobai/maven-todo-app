package com.example.todo.category;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.net.URI;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@Tag(name = "Категории")
@RequestMapping("/api/categories")
class CategoryController {

    private final CategoryService categories;

    CategoryController(CategoryService categories) {
        this.categories = categories;
    }

    @Operation(summary = "Список категорий")
    @GetMapping
    List<CategoryResponse> list() {
        return categories.list();
    }

    @Operation(summary = "Получить категорию")
    @GetMapping("/{id}")
    CategoryResponse get(@PathVariable long id) {
        return categories.get(id);
    }

    @Operation(summary = "Создать категорию")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<CategoryResponse> create(@Valid @RequestBody CategoryRequest request) {
        CategoryResponse category = categories.create(request.name(), request.color());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(category.id()).toUri();
        return ResponseEntity.created(location).body(category);
    }

    @Operation(summary = "Изменить категорию и её цвет")
    @PutMapping("/{id}")
    CategoryResponse update(@PathVariable long id, @Valid @RequestBody CategoryRequest request) {
        return categories.update(id, request.name(), request.color());
    }

    @Operation(summary = "Удалить пустую категорию")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    ResponseEntity<Void> delete(@PathVariable long id) {
        categories.delete(id);
        return ResponseEntity.noContent().build();
    }

    record CategoryRequest(
            @Schema(example = "Учёба") @NotBlank @Size(max = 100) String name,
            @Schema(example = "#2288CC")
            @Pattern(regexp = "#[0-9a-fA-F]{6}", message = "must use the #RRGGBB format") String color
    ) {
    }
}
