package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Supplier;

public interface SupplierService {
public Supplier addSupplier(Supplier s);
public List<Supplier> getAllSuppliers();
public Supplier getSupplierById(int id);
public Supplier updateSupplier(int id, Supplier s);
public boolean deleteSupplier(int id);
}
