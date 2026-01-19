package com.example.smartSpend.repository;

import com.example.smartSpend.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {

    // Select * from Category where profileId = ??
    List<Category> findByProfileId(Long profileId);

    Optional<Category> findById(Long aLong);

    Optional<Category> findByCategoryName(String name);

    // Select * from Category where ProfileId = ? and id = ?
    List<Category> findByIdAndProfileId(Long id, Long profileId);

    // Select * from Category where ProfileId = ? and type = ?
    List<Category> findByTypeAndProfileId(String type, Long profileId);

    // select * from category where name = ? and profileId = ?
    boolean existsByCategoryNameAndProfileId(String name, Long profileId);

}
