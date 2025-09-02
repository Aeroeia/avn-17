package com.aer.service;

import baidu.UidGenerator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
class ApplicationTest {
    @Autowired
    private UidGenerator uidGenerator;
    @Test
    public void idGeneratorTest(){
        String uid = Long.toBinaryString(uidGenerator.getUid());
        System.out.println(uid);
        System.out.println(uid.length());
        String id = Long.toBinaryString(uidGenerator.getId());
        System.out.println(id);
        System.out.println(id.length());
        System.out.println(uidGenerator.getOrderNumber(2131241231L, 4));
    }
}