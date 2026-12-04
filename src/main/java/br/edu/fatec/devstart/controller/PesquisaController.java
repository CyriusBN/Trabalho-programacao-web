package br.edu.fatec.devstart.controller;

import br.edu.fatec.devstart.model.HistoricoPesquisa;
import br.edu.fatec.devstart.model.Inscricao;
import br.edu.fatec.devstart.repository.HistoricoPesquisaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/modulos/pesquisa")
public class PesquisaController {

    private final HistoricoPesquisaRepository historicoRepository;

    public PesquisaController(HistoricoPesquisaRepository historicoRepository) {
        this.historicoRepository = historicoRepository;
    }

    @GetMapping
    public String exibirFormularioPesquisa(Model model) {
        model.addAttribute("termo", "");
        model.addAttribute("buscou", false);
        model.addAttribute("resultados", Collections.emptyList());
        model.addAttribute("historico", historicoRepository.findTop10ByOrderByDataHoraDesc());
        return "pesquisa";
    }

    @GetMapping("/resultados")
    public String buscarResultados(
            @RequestParam(name = "termo", required = false) String termo,
            Model model) {

        String termoLimpo = (termo != null) ? termo.trim() : "";
        List<Inscricao> resultados = Collections.emptyList();
        boolean buscou = false;

        if (!termoLimpo.isEmpty()) {
            buscou = true;
            resultados = historicoRepository.buscarInscricoes(termoLimpo);

            HistoricoPesquisa registro = new HistoricoPesquisa();
            registro.setTermoBusca(termoLimpo);
            registro.setQuantidadeResultados(resultados.size());
            registro.setDataHora(LocalDateTime.now());
            historicoRepository.save(registro);
        }

        model.addAttribute("termo", termoLimpo);
        model.addAttribute("buscou", buscou);
        model.addAttribute("resultados", resultados);
        model.addAttribute("historico", historicoRepository.findTop10ByOrderByDataHoraDesc());

        return "pesquisa";
    }

    @PostMapping("/limpar-historico")
    public String limparHistorico() {
        historicoRepository.deleteAll();
        return "redirect:/modulos/pesquisa";
    }
}