package com.foxsoft.jobing.category.repository;

import com.foxsoft.jobing.category.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category,Long> {

}
