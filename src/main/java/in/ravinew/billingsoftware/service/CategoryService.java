package in.ravinew.billingsoftware.service;

import in.ravinew.billingsoftware.io.CategoryRequest;
import in.ravinew.billingsoftware.io.CategoryResponse;

import java.util.List;

public interface CategoryService {
    CategoryResponse add(CategoryRequest request);

    List<CategoryResponse> read();

    void delete(String categoryId);
}
