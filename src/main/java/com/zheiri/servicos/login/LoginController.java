package com.zheiri.servicos.login;




import com.zheiri.servicos.excecoes.ResourceNotFoundException;
import com.zheiri.servicos.login.dtos.LoginDto;
import com.zheiri.servicos.login.service.LoginService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping("/")
    public String getIndex(){
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String getLogin(){
        return "login";
    }

    @GetMapping("/home")
    public String getHome(){
        return "home";
    }


    @PostMapping("/login")
    public String realizarLogin(String userName, String senha, Model model, RedirectAttributes redirectAttributes){
        try {
            LoginDto loginDto = new LoginDto();
            loginDto.setUserName(userName);
            loginDto.setSenha(senha);

            LoginDto login = loginService.realizarLogin(loginDto);

            redirectAttributes.addFlashAttribute("login", login);
            return "redirect:/home";
        }catch (ResourceNotFoundException e){
            model.addAttribute("erro",e.getMessage());
            return "login";
        }
        }


}
