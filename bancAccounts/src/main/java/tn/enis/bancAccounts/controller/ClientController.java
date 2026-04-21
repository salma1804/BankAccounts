package tn.enis.bancAccounts.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import tn.enis.bancAccounts.dto.ClientDto;
import tn.enis.bancAccounts.service.ClientServiceImpl;


@Controller
@RequestMapping("/clients")
public class ClientController {

    private final ClientServiceImpl clientService;

    public ClientController(ClientServiceImpl clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public String findAll(Model model) {
        model.addAttribute("clients", clientService.findAll());
        model.addAttribute("client", new ClientDto());
        return "clients";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute ClientDto clientDto) {
        clientService.save(clientDto);
        return "redirect:/clients";
    }

    @PostMapping("/delete/requestparam")
    @ResponseBody
    public String delete(@RequestParam int id) {
        clientService.delete(id);
        return "success";
    }

    @GetMapping("/{id}/accounts")
    public String viewAccounts(@PathVariable int id, Model model) {
        model.addAttribute("client", clientService.findById(id));
        model.addAttribute("accountTypes", tn.enis.bancAccounts.entity.AccountType.values());
        return "accounts";
    }
    // Add these two methods to ClientController

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        model.addAttribute("client", clientService.findById(id));
        return "edit-client";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute ClientDto clientDto) {
        clientService.save(clientDto); // save() handles both create and update (JPA merges by id)
        return "redirect:/clients";
    }
}
