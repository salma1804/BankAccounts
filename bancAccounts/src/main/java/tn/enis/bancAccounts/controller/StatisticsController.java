package tn.enis.bancAccounts.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import tn.enis.bancAccounts.service.ClientServiceImpl;

@Controller
@RequestMapping("/statistics")
public class StatisticsController {

    private final ClientServiceImpl clientService;

    public StatisticsController(ClientServiceImpl clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public String showStatistics(Model model) {
        model.addAttribute("stats", clientService.getStatistics());
        model.addAttribute("totalBankBalance", clientService.getTotalBankBalance());
        model.addAttribute("richestClient", clientService.getRichestClient());
        return "statistics";
    }
}