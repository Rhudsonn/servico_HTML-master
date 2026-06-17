package com.zheiri.servicos.cliente;


import com.zheiri.servicos.cliente.dtos.ClienteDtoCadastro;
import com.zheiri.servicos.cliente.service.ClienteService;
import com.zheiri.servicos.excecoes.DuplicateResourceException;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
public class ControllerCliente {

    private final ClienteService clienteService;

    public ControllerCliente(ClienteService clienteService) {
        this.clienteService = clienteService;
    }



    @GetMapping("/cadastrarCliente")
    public String cliente(Model model){
        model.addAttribute("cliente", new ClienteDtoCadastro());
        return "cadastrarCliente";
    }

    @PostMapping("/cadastrarCliente")
    public String cadastarCliente(@Valid @ModelAttribute("cliente") ClienteDtoCadastro cadastroDto, BindingResult resultado, Model model, RedirectAttributes redirectAttributes){

        if (resultado.hasErrors()) {
            return "cadastrarCliente";
        }

        try{
            clienteService.CriarCliente(cadastroDto);
            redirectAttributes.addFlashAttribute("mensagem", "Cliente cadastrado com sucesso!");
            return "redirect:/home";
        }catch (DuplicateResourceException e){
            model.addAttribute("erro", e.getMessage());
            return "cadastrarCliente";
        }

    }


}
