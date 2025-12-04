package com.fullstack.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ArithmaticApplicationTest {
    ArithmaticApplication arithmaticApplication =new ArithmaticApplication();

    @Test

    public void addTest(){

        Assertions.assertEquals(9,arithmaticApplication.add(3,6));

    }

    @Test

    public  void multiplayTest(){

        Assertions.assertEquals(15,arithmaticApplication.multiplay(5,3));

    }

    @Test

    public  void subtractTest(){

        Assertions.assertEquals(2,arithmaticApplication.subtract(5,3));

    }

    @Disabled // used to ignore the testcases
    @Test

    public  void divideTest(){

// Add correct expected for passed the TestCases
        Assertions.assertEquals(15,arithmaticApplication.divide(10,2));

    }
}
