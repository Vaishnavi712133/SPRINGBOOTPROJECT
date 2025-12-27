// // package com.examly.springapp.service;

// // import java.util.List;
// // import com.examly.springapp.model.Product;

// // public interface ProductService {

// //     Product addProduct(Product product);

// //     List<Product> getAllProducts();

// //     Product getProductById(Long productId);

// //     Product updateProduct(Long productId, Product product);

// //     void deleteProduct(Long productId);
// // }
// package com.examly.springapp.service;

// import java.util.List;
// import com.examly.springapp.model.Product;

// public interface ProductService {

//     Product addProduct(Product product);

//     List<Product> getAllProducts();

//     Product getProductById(Long productId);

//     Product updateProduct(Long productId, Product product);

//     void deleteProduct(Long productId);
// }
package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Product;

public interface ProductService {

    Product addProduct(Product product);

    List<Product> getAllProducts();

    Product getProductById(Long productId);

    Product updateProduct(Long productId, Product product);

    void deleteProduct(Long productId);
}
