package com.example.S2P.arrays.controller;

import com.example.S2P.arrays.service.ArrayOperationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/products")
public class ArrayOperationController {
    @Autowired
    private final ArrayOperationService service;
    public ArrayOperationController(ArrayOperationService service){
        this.service=service;
    }

    @PostMapping("/reverse")
    public ArrayList<Integer> reverseArray(@RequestBody int[] arr) {
        return service.reverseArray(arr);
    }


    @PostMapping("/even")
    public ArrayList<Integer> countEvenNumbers(@RequestBody int[] arr) {
        return service.countEvenNumbers(arr);
    }


    @PostMapping("/search/{target}")
    public int searchElement(@RequestBody int[] arr, @PathVariable int target) {
        return service.searchElement(arr, target);
    }


    @PostMapping("/duplicate/{num}")
    public int duplicatesInArray(@RequestBody int[] arr, @PathVariable int num) {
        return service.duplicatesInArray(arr, num);
    }

    @PostMapping("/sum")
    public int fruitShop(@RequestBody int[] arr) {
        return (int) service.fruitShop(arr);
    }
}
