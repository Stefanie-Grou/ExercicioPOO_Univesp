package com.example.demo;

import com.example.demo.menu.MenuCaller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Runner implements CommandLineRunner {

    @Autowired
    private MenuCaller menuCaller;

    @Override
    public void run(String... args) throws Exception {
        menuCaller.entryMenyOption();
    }
}
