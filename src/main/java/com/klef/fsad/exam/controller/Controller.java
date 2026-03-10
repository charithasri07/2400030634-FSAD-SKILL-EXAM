package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Payment;
import com.klef.fsad.exam.service.Service;

@RestController
@RequestMapping("/payment")
public class Controller 
{
    @Autowired
    Service service;

    @PostMapping("/add")
    public Payment addPayment(@RequestBody Payment p)
    {
        return service.addPayment(p);
    }

    @GetMapping("/viewall")
    public List<Payment> viewAllPayments()
    {
        return service.viewAllPayments();
    }
}