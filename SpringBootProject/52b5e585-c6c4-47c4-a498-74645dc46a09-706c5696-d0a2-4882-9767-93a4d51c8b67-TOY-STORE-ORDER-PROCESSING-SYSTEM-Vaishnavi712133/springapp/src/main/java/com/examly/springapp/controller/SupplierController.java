package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Supplier;
import com.examly.springapp.service.SupplierService;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    @Autowired
    private SupplierService service;

    // CREATE
    @PostMapping
    public ResponseEntity<Supplier> add(@RequestBody Supplier s) {
        Supplier savedSupplier = service.addSupplier(s);
        return new ResponseEntity<>(savedSupplier, HttpStatus.CREATED);
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Supplier>> getAll() {
        List<Supplier> suppliers = service.getAllSuppliers();
        return new ResponseEntity<>(suppliers, HttpStatus.OK);
    }

    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable int id) {
        Supplier supplier = service.getSupplierById(id);
        if (supplier != null) {
            return new ResponseEntity<>(supplier, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Supplier with ID " + id + " not found.", HttpStatus.NOT_FOUND);
        }
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody Supplier s) {
        Supplier updated = service.updateSupplier(id, s);
        if (updated != null) {
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Supplier with ID " + id + " not found.", HttpStatus.NOT_FOUND);
        }
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        boolean deleted = service.deleteSupplier(id);
        if (deleted) {
            return new ResponseEntity<>("Supplier with ID " + id + " has been deleted successfully.", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Supplier with ID " + id + " not found.", HttpStatus.NOT_FOUND);
        }
    }
}
