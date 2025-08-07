package sistemadebazar.controller;

import sistemadebazar.model.Produto;
import sistemadebazar.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService service;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("produtos", service.buscarTodos());
        return "produtos/lista";
    }

    @GetMapping("/novo")
    public String novoFormulario(Model model) {
        model.addAttribute("produto", new Produto());
        return "produtos/form";
    }

    @PostMapping
    public String salvar(@ModelAttribute Produto produto, RedirectAttributes redirectAttributes) {
        service.salvar(produto);
        redirectAttributes.addFlashAttribute("mensagem", "Categoria de produto salva com sucesso!");
        return "redirect:/produtos";
    }

    @GetMapping("/{codigo}/editar")
    public String editarFormulario(@PathVariable Integer codigo, Model model) {
        model.addAttribute("produto", service.buscarPorId(codigo));
        return "produtos/form";
    }

    @PostMapping("/{codigo}")
    public String atualizar(@PathVariable Integer codigo, @ModelAttribute Produto produto, 
                           RedirectAttributes redirectAttributes) {
        produto.setCodigo(codigo);
        service.atualizar(produto);
        redirectAttributes.addFlashAttribute("mensagem", "Categoria de produto atualizada com sucesso!");
        return "redirect:/produtos";
    }

    @GetMapping("/{codigo}/excluir")
    public String excluir(@PathVariable Integer codigo, RedirectAttributes redirectAttributes) {
        service.excluir(codigo);
        redirectAttributes.addFlashAttribute("mensagem", "Categoria de produto excluída com sucesso!");
        return "redirect:/produtos";
    }
}