package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Payment;
import com.klef.fsad.exam.repository.Repository;

@org.springframework.stereotype.Service
public class Service 
{
    @Autowired
    Repository repo;

    public Payment addPayment(Payment p)
    {
        return repo.save(p);
    }

    public List<Payment> viewAllPayments()
    {
        return repo.findAll();
    }
}