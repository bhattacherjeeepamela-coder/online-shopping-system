package com.nielit.shop;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@Controller
public class ShopController {
    @Autowired private ProductRepo productRepo;
    @Autowired private OrderRepo orderRepo;
    @Autowired private ComplainRepo complainRepo;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("products", productRepo.findAll());
        model.addAttribute("orders", orderRepo.findAll());
        model.addAttribute("complains", complainRepo.findAll());
        return "index";
    }

    @PostMapping("/add-product")
    public String addProduct(@RequestParam String pdName, @RequestParam String category,
                             @RequestParam String description, @RequestParam Double price,
                             @RequestParam Integer stockQty, @RequestParam String sellerName) {
        productRepo.save(new Product(null, pdName, category, description, price, stockQty, sellerName));
        return "redirect:/";
    }

    @PostMapping("/place-order")
    public String placeOrder(@RequestParam Long pdId, @RequestParam String customerName,
                             @RequestParam Integer quantity, @RequestParam String payMode) {
        Product p = productRepo.findById(pdId).orElseThrow();
        if (p.stockQty >= quantity) {
            p.stockQty -= quantity;
            productRepo.save(p);
            CustomerOrder o = new CustomerOrder();
            o.customerName = customerName; o.productName = p.pdName;
            o.quantity = quantity; o.totalAmt = p.price * quantity;
            o.payMode = payMode;
            o.transactionRef = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            orderRepo.save(o);
        }
        return "redirect:/";
    }

    @PostMapping("/file-complain")
    public String fileComplain(@RequestParam Long orderId, @RequestParam String customerName, @RequestParam String issueType) {
        Complain c = new Complain();
        c.orderId = orderId; c.customerName = customerName; c.issueType = issueType;
        complainRepo.save(c);
        return "redirect:/";
    }

    @PostMapping("/approve-refund/{id}")
    public String approveRefund(@PathVariable Long id) {
        Complain c = complainRepo.findById(id).orElseThrow();
        c.status = "RESOLVED"; c.refundStatus = "REFUND_PROCESSED";
        complainRepo.save(c);
        return "redirect:/";
    }
}
