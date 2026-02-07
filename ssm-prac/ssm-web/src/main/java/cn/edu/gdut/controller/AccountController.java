package cn.edu.gdut.controller;

import cn.edu.gdut.entity.Account;
import cn.edu.gdut.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/account")
public class AccountController {
    @Autowired
    private AccountService accountService;

    @GetMapping("/list")
    public String showAccountList(Model model) {
        List<Account> accountList = accountService.showAccountList();
        model.addAttribute("accountList", accountList);
        return "accountList";
    }

    @GetMapping("/AddPage")
    public String toAddPage() {
        return "addForm";
    }

    @PostMapping("/add")
    public String addAccount(Account account) {
        accountService.addAccount(account);
        return "redirect:/account/list";
    }
}
