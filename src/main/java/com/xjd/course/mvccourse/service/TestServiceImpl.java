package com.xjd.course.mvccourse.service;

import com.xjd.course.mvccourse.repository.TestRepository;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class TestServiceImpl implements TestService{

    @Resource
    private TestRepository testRepository;


    public List<String> getTestData() {
        return testRepository.getTestData();
    }
}
