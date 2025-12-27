package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.SupplierRepo;

@Service
public class SupplierServiceImpl implements SupplierService {

    @Autowired
    private SupplierRepo repo;

    // CREATE
    @Override
    public Supplier addSupplier(Supplier s) {
        return repo.save(s);
    }

    // READ ALL
    @Override
    public List<Supplier> getAllSuppliers() {
        return repo.findAll();
    }

    // READ ONE
    @Override
    public Supplier getSupplierById(int id) {
        return repo.findById(id).orElse(null);
    }

    // UPDATE
    @Override
    public Supplier updateSupplier(int id, Supplier s) {
        if (repo.existsById(id)) {
            s.setSupplierId(id);
            return repo.save(s);
        } else {
            return null; // Supplier not found
        }
    }

    // DELETE
    @Override
    public boolean deleteSupplier(int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false; // Supplier not found
    }
}
