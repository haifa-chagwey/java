package com.haifachagwey.springcoredemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

public class FakeClass {

//    @Value("fakeAttribute")
    private String fakeAttribute;

    @Autowired
    public FakeClass(String fakeAttribute) {
        this.fakeAttribute = fakeAttribute;
    }
}
