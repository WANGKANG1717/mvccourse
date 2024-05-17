package com.xjd.course.mvccourse.repository;

import com.xjd.course.mvccourse.model.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface TestRepository extends JpaRepository<Test,Integer> {

    @Query(value = "select test from Test")
    List<String> getTestData();
}
