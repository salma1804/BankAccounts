package tn.enis.bancAccounts.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import tn.enis.bancAccounts.dto.AccountDto;
import tn.enis.bancAccounts.entity.AccountType;
import tn.enis.bancAccounts.service.AccountServiceImpl;


@Controller
@RequestMapping("/accounts")
public class AccountController {

    private final AccountServiceImpl accountService;

    public AccountController(AccountServiceImpl accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/save")
    public String save(@RequestParam String accountNumber,
                       @RequestParam double balance,
                       @RequestParam AccountType type,
                       @RequestParam int clientId) {
        accountService.save(new AccountDto(0, accountNumber, balance, type, clientId));
        return "redirect:/clients/" + clientId + "/accounts";
    }

    @PostMapping("/delete/requestparam")
    @ResponseBody
    public String delete(@RequestParam int id, @RequestParam int clientId) {
        accountService.delete(id);
        return "success";
    }
}
