package tn.enis.bancAccounts.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import tn.enis.bancAccounts.repository.AccountRepository;
import tn.enis.bancAccounts.service.TransactionServiceImpl;

@Controller
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionServiceImpl transactionService;
    private final AccountRepository accountRepository;

    public TransactionController(TransactionServiceImpl transactionService,
                                 AccountRepository accountRepository) {
        this.transactionService = transactionService;
        this.accountRepository = accountRepository;
    }

    // ── Show transfer form ──────────────────────────────────────────────
    @GetMapping("/transfer")
    public String showTransferForm(Model model) {
        model.addAttribute("accounts", accountRepository.findAll());
        return "transfer";
    }

    // ── Process transfer ────────────────────────────────────────────────
    @PostMapping("/transfer")
    public String doTransfer(@RequestParam Integer fromAccountId,
                             @RequestParam Integer toAccountId,
                             @RequestParam double amount,
                             @RequestParam(required = false) String description,
                             RedirectAttributes redirectAttributes) {
        try {
            transactionService.transfer(fromAccountId, toAccountId, amount, description);
            redirectAttributes.addFlashAttribute("success", "Transfer successful!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/transactions/transfer";
    }

    // ── Show history for one account ────────────────────────────────────
    @GetMapping("/history/{accountId}")
    public String showHistory(@PathVariable Integer accountId, Model model) {
        model.addAttribute("transactions", transactionService.getHistory(accountId));
        model.addAttribute("accountId", accountId);
        return "transaction-history";
    }

    // ── Show ALL transactions ───────────────────────────────────────────
    @GetMapping
    public String showAll(Model model) {
        model.addAttribute("transactions", transactionService.findAll());
        return "transactions";
    }
}