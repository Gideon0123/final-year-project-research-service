package com.example.RESEARCH_SERVICE.utils;

import com.example.RESEARCH_SERVICE.entity.CurrentUser;
import com.example.RESEARCH_SERVICE.service.CurrentUserService;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Component("myPapersCacheKeyGenerator")
public class MyPapersCacheKeyGenerator implements KeyGenerator {

    private final CurrentUserService currentUserService;

    public MyPapersCacheKeyGenerator(CurrentUserService currentUserService) {
        this.currentUserService = currentUserService;
    }

    @Override
    public Object generate(Object target, Method method, Object... params) {
        CurrentUser user = currentUserService.getCurrentUser();

        int page = (int) params[0];
        int size = (int) params[1];
        String sortBy = (String) params[2];
        String sortDirection = (String) params[3];

        return "user:" + user.getId()
                + ":page:" + page
                + ":size:" + size
                + ":sort:" + sortBy
                + ":dir:" + sortDirection;
    }
}