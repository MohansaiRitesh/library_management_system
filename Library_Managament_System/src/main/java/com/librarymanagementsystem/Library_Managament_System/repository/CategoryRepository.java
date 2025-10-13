package com.librarymanagementsystem.Library_Managament_System.repository;

import com.librarymanagementsystem.Library_Managament_System.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {
}