package sistemadebazar.controller;

import sistemadebazar.model.OrgaoDonatario;
import sistemadebazar.service.OrgaoDonatarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/orgaos-donatarios")
public class OrgaoDonatarioController {

    @Autowired
    private OrgaoDonatarioService service;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("orgaos", service.buscarTodos());
        return "orgaos-donatarios/lista";
    }

    @GetMapping("/novo")
    public String novoFormulario(Model model) {
        model.addAttribute("orgao", new OrgaoDonatario());
        return "orgaos-donatarios/form";
    }

    @PostMapping
    public String salvar(@ModelAttribute OrgaoDonatario orgao, RedirectAttributes redirectAttributes) {
        service.salvar(orgao);
        redirectAttributes.addFlashAttribute("mensagem", "Órgão Donatário salvo com sucesso!");
        return "redirect:/orgaos-donatarios";
    }

    @GetMapping("/{id}/editar")
    public String editarFormulario(@PathVariable Integer id, Model model) {
        model.addAttribute("orgao", service.buscarPorId(id));
        return "orgaos-donatarios/form";
    }

    @PostMapping("/{id}")
    public String atualizar(@PathVariable Integer id, @ModelAttribute OrgaoDonatario orgao, 
                           RedirectAttributes redirectAttributes) {
        orgao.setId(id);
        service.atualizar(orgao);
        redirectAttributes.addFlashAttribute("mensagem", "Órgão Donatário atualizado com sucesso!");
        return "redirect:/orgaos-donatarios";
    }

    @GetMapping("/{id}/excluir")
    public String excluir(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        service.excluir(id);
        redirectAttributes.addFlashAttribute("mensagem", "Órgão Donatário excluído com sucesso!");
        return "redirect:/orgaos-donatarios";
    }
}