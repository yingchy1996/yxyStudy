package com.example.demo.controller;

import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private ProductService productService;

    // 图片上传目录 - 修改为使用项目根目录下的uploads文件夹
    private String uploadDir = "uploads/";

    // 检查是否为管理员
    private boolean isAdmin(HttpSession session) {
        User user = (User) session.getAttribute("user");
        return user != null && "admin".equals(user.getRole());
    }

    // 管理员仪表板
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/";
        }

        model.addAttribute("products", productService.getAllProducts());
        return "admin/dashboard";
    }

    // 添加商品页面
    @GetMapping("/product/add")
    public String addProductPage(HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/";
        }
        return "admin/add_product";
    }

    // 处理添加商品
    @PostMapping("/product/add")
    public String addProduct(Product product,
                             @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
                             HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/";
        }

        try {
            // 处理图片上传
            if (imageFile != null && !imageFile.isEmpty()) {
                String fileName = saveImage(imageFile);
                product.setImageUrl("/" + uploadDir + fileName);
            }

            productService.saveProduct(product);
            return "redirect:/admin/dashboard";
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", "添加商品失败: " + e.getMessage());
            return "admin/add_product";
        }
    }

    // 编辑商品页面
    @GetMapping("/product/edit/{id}")
    public String editProductPage(@PathVariable Integer id, HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/";
        }

        Product product = productService.getProductById(id);
        if (product == null) {
            return "redirect:/admin/dashboard";
        }

        model.addAttribute("product", product);
        return "admin/edit_product";
    }

    // 处理编辑商品
    @PostMapping("/product/edit")
    public String editProduct(Product product,
                              @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
                              HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/";
        }

        try {
            // 处理图片上传
            if (imageFile != null && !imageFile.isEmpty()) {
                String fileName = saveImage(imageFile);
                product.setImageUrl("/" + uploadDir + fileName);
            }

            productService.saveProduct(product);
            return "redirect:/admin/dashboard";
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", "编辑商品失败: " + e.getMessage());
            model.addAttribute("product", product);
            return "admin/edit_product";
        }
    }

    // 保存图片的方法 - 修复路径问题
    private String saveImage(MultipartFile imageFile) throws IOException {
        // 获取项目根目录
        String projectRoot = System.getProperty("user.dir");
        String fullUploadDir = projectRoot + "/src/main/resources/static/uploads/";

        // 创建上传目录
        File dir = new File(fullUploadDir);
        if (!dir.exists()) {
            boolean created = dir.mkdirs();
            if (!created) {
                throw new IOException("无法创建上传目录: " + fullUploadDir);
            }
        }

        // 生成唯一文件名
        String originalFileName = imageFile.getOriginalFilename();
        String fileExtension = "";
        if (originalFileName != null && originalFileName.contains(".")) {
            fileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));
        }
        String fileName = UUID.randomUUID().toString() + fileExtension;

        // 保存文件
        File file = new File(dir, fileName);
        imageFile.transferTo(file);

        // 返回相对路径（不是绝对路径）
        return "/uploads/" + fileName;
    }

    // 删除商品
    @GetMapping("/product/delete/{id}")
    public String deleteProduct(@PathVariable Integer id, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/";
        }

        // 这里可以添加删除逻辑，但需要先处理订单关联等问题
        // 暂时只重定向到管理页面
        return "redirect:/admin/dashboard";
    }
}