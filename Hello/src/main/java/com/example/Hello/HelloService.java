package com.example.Hello;

import org.springframework.stereotype.Service;

@Service
public class HelloService
{

    public String printTable(int n) {
        String result="";
        for (int i = 1; i <= 10; i++)
        {
            result += i+ " * " +n+ " = " + (i * n)+"\n";
        }
        return result;
    }

}
