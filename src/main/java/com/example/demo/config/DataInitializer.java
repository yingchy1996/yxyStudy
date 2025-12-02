package com.example.demo.config;

import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        // 初始化管理员账户
        if (userRepository.findByUsername("admin") == null) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("admin123"); // 默认密码
            admin.setEmail("admin@supermarket.com");
            admin.setRole("admin");
            userRepository.save(admin);
            System.out.println("创建默认管理员账户：admin/admin123");
        }

        // 初始化商品数据
        if (productRepository.count() == 0) {
            System.out.println("初始化测试商品数据...");

            Product p1 = new Product();
            p1.setName("红富士苹果");
            p1.setDescription("新鲜红富士苹果，产自山东，甜脆多汁");
            p1.setPrice(8.99);
            p1.setStock(50);
            p1.setImageUrl("/images/apple.jpg");
            productRepository.save(p1);

            Product p2 = new Product();
            p2.setName("海南香蕉");
            p2.setDescription("海南特产香蕉，香甜软糯");
            p2.setPrice(4.99);
            p2.setStock(100);
            p2.setImageUrl("/images/banana.jpg");
            productRepository.save(p2);

            Product p3 = new Product();
            p3.setName("蒙牛纯牛奶");
            p3.setDescription("蒙牛纯牛奶250ml，营养丰富");
            p3.setPrice(5.50);
            p3.setStock(80);
            p3.setImageUrl("/images/milk.jpg");
            productRepository.save(p3);

            Product p4 = new Product();
            p4.setName("康师傅红烧牛肉面");
            p4.setDescription("康师傅红烧牛肉面，经典口味");
            p4.setPrice(3.50);
            p4.setStock(120);
            p4.setImageUrl("/images/noodle.jpg");
            productRepository.save(p4);

            Product p5 = new Product();
            p5.setName("金龙鱼大米");
            p5.setDescription("金龙鱼优质大米，5kg装");
            p5.setPrice(45.90);
            p5.setStock(30);
            p5.setImageUrl("/images/rice.jpg");
            productRepository.save(p5);

            Product p6 = new Product();
            p6.setName("可口可乐");
            p6.setDescription("可口可乐330ml，冰镇更佳");
            p6.setPrice(2.80);
            p6.setStock(200);
            p6.setImageUrl("/images/cola.jpg");
            productRepository.save(p6);

            System.out.println("测试商品数据初始化完成！");
        } else {
            System.out.println("数据库中已有商品数据，跳过初始化");
        }
    }
}