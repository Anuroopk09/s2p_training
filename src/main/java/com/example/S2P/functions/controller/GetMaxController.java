package com.example.S2P.functions.controller;

import com.example.S2P.functions.service.GetMax;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/values")
public class GetMaxController {

    @Autowired
    private GetMax getMax;


    @GetMapping("/max/{a}/{b}")
    public int getMax(@PathVariable int a, @PathVariable int b) {
        return getMax.getMax(a, b);
    }


    @GetMapping("/max3/{a}/{b}/{c}")
    public int getMaxFromThree(@PathVariable int a,
                               @PathVariable int b,
                               @PathVariable int c) {
        return getMax.getMaxFromThree(a, b, c);
    }


    @GetMapping("/min/{a}/{b}")
    public int getMin(@PathVariable int a, @PathVariable int b) {
        return getMax.getMin(a, b);
    }


    @GetMapping("/min3/{a}/{b}/{c}")
    public int getMinFromThree(@PathVariable int a, @PathVariable int b,@PathVariable int c) {
        return getMax.getMinFromThree(a, b, c);
    }
    @GetMapping("/flag")
    public String flag(@RequestParam int flag) {
        return getMax.screenFlag(flag);
    }
    @GetMapping("/dora")
    public String dora(@RequestParam int x, @RequestParam int y) {
        return getMax.moveDora(x, y);
    }
}