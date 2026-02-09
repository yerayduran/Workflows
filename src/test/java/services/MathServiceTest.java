package services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MathServiceTest {

    private  MathService service;

    @BeforeEach
    void setp(){
        service = new MathService();
    }

    @Test
    void testSuma(){
        int res = MathService.sumar(2, 3);

        assertEquals(5, res);
    }
}