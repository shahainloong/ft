package com.shunhui.shop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Serves the corporate website pages. Two locales (zh / en) are exposed as URL
 * prefixes, mirroring the original docsify hash routes (#/zh/, #/en/products ...).
 */
@Controller
public class PageController {

    // ---- Chinese ----------------------------------------------------------

    @GetMapping("/")
    public String root() {
        return "redirect:/zh/";
    }

    @GetMapping({"/zh", "/zh/"})
    public String zhHome(Model model) {
        populate(model, "zh", "home", "顺汇机械 · SHUNHUI Machinery", true, "/en/");
        return "zh/index";
    }

    @GetMapping("/zh/products")
    public String zhProducts(Model model) {
        populate(model, "zh", "products", "产品中心 · 顺汇机械", false, "/en/products");
        return "zh/products";
    }

    @GetMapping("/zh/about")
    public String zhAbout(Model model) {
        populate(model, "zh", "about", "关于我们 · 顺汇机械", false, "/en/about");
        return "zh/about";
    }

    @GetMapping("/zh/contact")
    public String zhContact(Model model) {
        populate(model, "zh", "contact", "联系我们 · 顺汇机械", false, "/en/contact");
        return "zh/contact";
    }

    // ---- English ----------------------------------------------------------

    @GetMapping({"/en", "/en/"})
    public String enHome(Model model) {
        populate(model, "en", "home", "SHUNHUI Machinery", true, "/zh/");
        return "en/index";
    }

    @GetMapping("/en/products")
    public String enProducts(Model model) {
        populate(model, "en", "products", "Products · SHUNHUI Machinery", false, "/zh/products");
        return "en/products";
    }

    @GetMapping("/en/about")
    public String enAbout(Model model) {
        populate(model, "en", "about", "About · SHUNHUI Machinery", false, "/zh/about");
        return "en/about";
    }

    @GetMapping("/en/contact")
    public String enContact(Model model) {
        populate(model, "en", "contact", "Contact · SHUNHUI Machinery", false, "/zh/contact");
        return "en/contact";
    }

    // ---- shared -----------------------------------------------------------

    private void populate(Model model, String lang, String active, String title,
                          boolean home, String altUrl) {
        model.addAttribute("lang", lang);
        model.addAttribute("active", active);
        model.addAttribute("title", title);
        model.addAttribute("home", home);
        model.addAttribute("altUrl", altUrl);
    }
}
