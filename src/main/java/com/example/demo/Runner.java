package com.example.demo;

import com.example.demo.menu.MenuCaller;
import org.springframework.boot.CommandLineRunner;

public class Runner implements CommandLineRunner {

    private MenuCaller menuCaller;

    Runner(MenuCaller menuCaller) {
        this.menuCaller = menuCaller;
    }

    @Override
    public void run(String... args) throws Exception {
        menuCaller.printMenuOptions();
    }
}
