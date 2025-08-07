package sistemadebazar.controller;

import sistemadebazar.model.OrgaoFiscalizador;
import sistemadebazar.service.OrgaoFiscalizadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/orgaos-fiscalizadores")
public class OrgaoFiscalizadorController {

    @Autowired
    private OrgaoFiscalizadorService service;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("orgaos", service.buscarTodos());
        return "orgaos-fiscalizadores/lista";
    }

    @GetMapping("/novo")
    public String novoFormulario(Model model) {
        model.addAttribute("orgao", new OrgaoFiscalizador());
        return "orgaos-fiscalizadores/form";
    }

    @PostMapping
    public String salvar(@ModelAttribute OrgaoFiscalizador orgao, RedirectAttributes redirectAttributes) {
        service.salvar(orgao);
        redirectAttributes.addFlashAttribute("mensagem", "Órgão Fiscalizador salvo com sucesso!");
        return "redirect:/orgaos-fiscalizadores";
    }

    @GetMapping("/{id}/editar")
    public String editarFormulario(@PathVariable Integer id, Model model) {
        model.addAttribute("orgao", service.buscarPorId(id));
        return "orgaos-fiscalizadores/form";
    }

    @PostMapping("/{id}")
    public String atualizar(@PathVariable Integer id, @ModelAttribute OrgaoFiscalizador orgao, 
                           RedirectAttributes redirectAttributes) {
        orgao.setId(id);
        service.atualizar(orgao);
        redirectAttributes.addFlashAttribute("mensagem", "Órgão Fiscalizador atualizado com sucesso!");
        return "redirect:/orgaos-fiscalizadores";
    }

    @GetMapping("/{id}/excluir")
    public String excluir(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        service.excluir(id);
        redirectAttributes.addFlashAttribute("mensagem", "Órgão Fiscalizador excluído com sucesso!");
        return "redirect:/orgaos-fiscalizadores";
    }
}