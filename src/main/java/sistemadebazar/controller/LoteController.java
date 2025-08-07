package sistemadebazar.controller;

import sistemadebazar.model.Lote;
import sistemadebazar.service.LoteService;
import sistemadebazar.service.OrgaoFiscalizadorService;
import sistemadebazar.service.OrgaoDonatarioService;
import sistemadebazar.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/lotes")
public class LoteController {

    @Autowired
    private LoteService service;

    @Autowired
    private OrgaoFiscalizadorService orgaoFiscalizadorService;

    @Autowired
    private OrgaoDonatarioService orgaoDonatarioService;

    @Autowired
    private ProdutoService produtoService;

    @GetMapping
    public String listar(@RequestParam(required = false) Integer orgaoFiscalizadorId,
                         @RequestParam(required = false) Integer orgaoDonatarioId,
                         Model model) {

        List<Lote> lotes;

        // FILTRO COMBINADO: fiscalizador E donatário
        if (orgaoFiscalizadorId != null && orgaoDonatarioId != null) {
            lotes = service.buscarPorAmbosOrgaos(orgaoFiscalizadorId, orgaoDonatarioId);
        }
        // FILTRO INDIVIDUAL: só fiscalizador
        else if (orgaoFiscalizadorId != null) {
            lotes = service.buscarPorOrgaoFiscalizador(orgaoFiscalizadorId);
        }
        // FILTRO INDIVIDUAL: só donatário
        else if (orgaoDonatarioId != null) {
            lotes = service.buscarPorOrgaoDonatario(orgaoDonatarioId);
        }
        // SEM FILTRO: todos os lotes
        else {
            lotes = service.buscarTodos();
        }

        model.addAttribute("lotes", lotes);
        model.addAttribute("orgaosFiscalizadores", orgaoFiscalizadorService.buscarTodos());
        model.addAttribute("orgaosDonatarios", orgaoDonatarioService.buscarTodos());
        model.addAttribute("orgaoFiscalizadorId", orgaoFiscalizadorId);
        model.addAttribute("orgaoDonatarioId", orgaoDonatarioId);

        return "lotes/lista";
    }

    @GetMapping("/novo")
    public String novoFormulario(Model model) {
        model.addAttribute("lote", new Lote());
        model.addAttribute("orgaosFiscalizadores", orgaoFiscalizadorService.buscarTodos());
        model.addAttribute("orgaosDonatarios", orgaoDonatarioService.buscarTodos());
        model.addAttribute("produtos", produtoService.buscarTodos());
        return "lotes/form";
    }

    @PostMapping
    public String salvar(@ModelAttribute Lote lote, RedirectAttributes redirectAttributes) {
        service.salvar(lote);
        redirectAttributes.addFlashAttribute("mensagem", "Lote salvo com sucesso!");
        return "redirect:/lotes";
    }

    @GetMapping("/{id}/editar")
    public String editarFormulario(@PathVariable Integer id, Model model) {
        Lote lote = service.buscarPorId(id);

        // Preparar lista de IDs dos produtos para o formulário
        List<Integer> produtoIds = new ArrayList<>();
        if (lote.getProdutos() != null) {
            for (var produto : lote.getProdutos()) {
                produtoIds.add(produto.getCodigo());
            }
        }
        lote.setProdutoIds(produtoIds);

        model.addAttribute("lote", lote);
        model.addAttribute("orgaosFiscalizadores", orgaoFiscalizadorService.buscarTodos());
        model.addAttribute("orgaosDonatarios", orgaoDonatarioService.buscarTodos());
        model.addAttribute("produtos", produtoService.buscarTodos());
        return "lotes/form";
    }

    @PostMapping("/{id}")
    public String atualizar(@PathVariable Integer id, @ModelAttribute Lote lote, 
                           RedirectAttributes redirectAttributes) {
        lote.setId(id);
        service.atualizar(lote);
        redirectAttributes.addFlashAttribute("mensagem", "Lote atualizado com sucesso!");
        return "redirect:/lotes";
    }

    @GetMapping("/{id}/excluir")
    public String excluir(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        service.excluir(id);
        redirectAttributes.addFlashAttribute("mensagem", "Lote excluído com sucesso!");
        return "redirect:/lotes";
    }

    @GetMapping("/{id}")
    public String detalhes(@PathVariable Integer id, Model model) {
        Lote lote = service.buscarPorId(id);
        model.addAttribute("lote", lote);
        return "lotes/detalhes";
    }
}