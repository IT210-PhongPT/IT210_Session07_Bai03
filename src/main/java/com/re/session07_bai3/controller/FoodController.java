package com.re.session07_bai3.controller;

import com.re.session07_bai3.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/merchant/food")
public class FoodController {

    /** In-memory storage - thay thế Database */
    private static final List<Food> foodList = new ArrayList<>();

    /** Thư mục lưu ảnh trên server vật lý */
    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";

    /** Định dạng ảnh được chấp nhận */
    private static final List<String> ALLOWED_EXTENSIONS = Arrays.asList("jpg", "jpeg", "png");

    // @ModelAttribute: tự động inject vào Model của mọi request trong Controller này
    @ModelAttribute("categories")
    public List<String> populateCategories() {
        return Arrays.asList("Khai vị", "Món chính", "Đồ uống", "Tráng miệng", "Topping");
    }

    // GET: Hiển thị form thêm món
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("food", new Food());
        return "food-add";
    }

    // POST: Xử lý thêm món mới
    @PostMapping("/add")
    public String handleAddFood(
            @RequestParam("name")     String name,
            @RequestParam("category") String category,
            @RequestParam("price")    double price,
            @RequestParam("image")    MultipartFile file,
            Model model) {

        // --- Bẫy 1: Quên đính kèm ảnh ---
        if (file.isEmpty()) {
            model.addAttribute("error", "Vui lòng chọn file ảnh cho món ăn.");
            return "food-add";
        }

        // --- Bẫy 2: Sai định dạng file ---
        String originalFilename = file.getOriginalFilename();
        String extension = getExtension(originalFilename);
        if (!ALLOWED_EXTENSIONS.contains(extension.toLowerCase())) {
            model.addAttribute("error",
                    "Định dạng file không hợp lệ. Chỉ chấp nhận: .jpg, .jpeg, .png");
            return "food-add";
        }

        // --- Bẫy 3: Giá tiền âm ---
        if (price < 0) {
            model.addAttribute("error", "Giá tiền phải lớn hơn hoặc bằng 0.");
            return "food-add";
        }

        // --- Lưu file vào C:/RikkeiFood_Temp/ ---
        String savedPath = UPLOAD_DIR + originalFilename;
        try {
            File uploadDir = new File(UPLOAD_DIR);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs(); // Tạo thư mục nếu chưa tồn tại
            }
            file.transferTo(new File(savedPath));
        } catch (IOException e) {
            model.addAttribute("error", "Lỗi khi lưu file: " + e.getMessage());
            return "food-add";
        }

        // --- Tạo đối tượng Food và thêm vào danh sách tĩnh ---
        Food newFood = new Food(name, category, price, savedPath);
        foodList.add(newFood);

        // --- Xác nhận: In thông tin ra console ---
        System.out.println("=== Đã thêm món mới ===");
        System.out.println("Thông tin: " + newFood);
        System.out.println("Tổng số món hiện tại: " + foodList.size());
        System.out.println("=======================");

        // Chuyển hướng về danh sách (hoặc trang thành công)
        model.addAttribute("success", "Thêm món \"" + name + "\" thành công!");
        model.addAttribute("totalFoods", foodList.size());
        return "food-add";
    }

    // Tiện ích: Lấy phần mở rộng của tên file
    private String getExtension(String filename) {
        if (filename == null || !filename.contains(".")) {
            return "";
        }
        return filename.substring(filename.lastIndexOf('.') + 1);
    }
}