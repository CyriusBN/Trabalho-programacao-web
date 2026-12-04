package br.edu.fatec.devstart;

import br.edu.fatec.devstart.model.HistoricoPesquisa;
import br.edu.fatec.devstart.model.Inscricao;
import br.edu.fatec.devstart.repository.HistoricoPesquisaRepository;
import br.edu.fatec.devstart.repository.InscricaoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:localizador_test;DB_CLOSE_DELAY=-1")
class LocalizadorInscricoesTests {

    @Autowired
    private WebApplicationContext contexto;

    @Autowired
    private HistoricoPesquisaRepository historicoRepository;

    @Autowired
    private InscricaoRepository inscricaoRepository;

    private MockMvc mvc;

    @BeforeEach
    void preparar() {
        mvc = MockMvcBuilders.webAppContextSetup(contexto).build();
        historicoRepository.deleteAll();
        inscricaoRepository.deleteAll();

        Inscricao primeira = new Inscricao();
        primeira.setNome("Maria Oliveira");
        primeira.setEmail("maria.oliveira@fatec.sp.gov.br");
        primeira.setNivel("Iniciante");
        primeira.setAceitaCertificado(true);
        primeira.setTelefone("12999991111");
        inscricaoRepository.save(primeira);

        Inscricao segunda = new Inscricao();
        segunda.setNome("Bruno Souza");
        segunda.setEmail("bruno.souza@email.com");
        segunda.setNivel("Intermediario");
        segunda.setAceitaCertificado(false);
        segunda.setTelefone(null);
        inscricaoRepository.save(segunda);
    }

    @Test
    void deveAbrirFormularioPesquisa() throws Exception {
        mvc.perform(get("/modulos/pesquisa"))
                .andExpect(status().isOk())
                .andExpect(view().name("pesquisa"))
                .andExpect(model().attribute("buscou", false))
                .andExpect(model().attribute("termo", ""))
                .andExpect(model().attributeExists("resultados", "historico"));

        assertThat(historicoRepository.count()).isZero();
    }

    @Test
    void deveTratarTermoVazioOuEspacosSemErro() throws Exception {
        mvc.perform(get("/modulos/pesquisa/resultados").param("termo", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("pesquisa"))
                .andExpect(model().attribute("buscou", false))
                .andExpect(model().attribute("termo", ""));

        mvc.perform(get("/modulos/pesquisa/resultados").param("termo", "   "))
                .andExpect(status().isOk())
                .andExpect(view().name("pesquisa"))
                .andExpect(model().attribute("buscou", false));

        assertThat(historicoRepository.count()).isZero();
    }

    @Test
    void deveBuscarMariaERegistrarTermoConsultado() throws Exception {
        mvc.perform(get("/modulos/pesquisa/resultados").param("termo", "Maria"))
                .andExpect(status().isOk())
                .andExpect(view().name("pesquisa"))
                .andExpect(model().attribute("buscou", true))
                .andExpect(model().attribute("termo", "Maria"));

        List<HistoricoPesquisa> historico = historicoRepository.findAll();
        assertThat(historico).hasSize(1);
        assertThat(historico.get(0).getTermoBusca()).isEqualTo("Maria");
        assertThat(historico.get(0).getQuantidadeResultados()).isEqualTo(1);
        assertThat(historico.get(0).getDataHora()).isNotNull();
    }

    @Test
    void deveBuscarPorEmailTelefoneENivel() {
        assertThat(historicoRepository.buscarInscricoes("bruno.souza")).hasSize(1);
        assertThat(historicoRepository.buscarInscricoes("99999")).hasSize(1);
        assertThat(historicoRepository.buscarInscricoes("Intermediario")).hasSize(1);
    }

    @Test
    void deveRegistrarBuscaSemResultados() throws Exception {
        mvc.perform(get("/modulos/pesquisa/resultados").param("termo", "Inexistente"))
                .andExpect(status().isOk())
                .andExpect(view().name("pesquisa"))
                .andExpect(model().attribute("buscou", true));

        List<HistoricoPesquisa> historico = historicoRepository.findAll();
        assertThat(historico).hasSize(1);
        assertThat(historico.get(0).getQuantidadeResultados()).isZero();
    }

    @Test
    void deveLimparHistoricoDePesquisas() throws Exception {
        mvc.perform(get("/modulos/pesquisa/resultados").param("termo", "Maria"))
                .andExpect(status().isOk());
        assertThat(historicoRepository.count()).isEqualTo(1);

        mvc.perform(post("/modulos/pesquisa/limpar-historico"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/modulos/pesquisa"));

        assertThat(historicoRepository.count()).isZero();
    }
}