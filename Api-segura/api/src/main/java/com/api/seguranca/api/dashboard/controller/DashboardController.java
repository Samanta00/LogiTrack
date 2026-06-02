package com.api.seguranca.api.dashboard.controller;


import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import com.api.seguranca.api.dashboard.dto.DashboardDTO;
import com.api.seguranca.api.dashboard.dto.ProjecaoFinanceiraDTO;
import com.api.seguranca.api.dashboard.dto.RankingVeiculoDTO;
import com.api.seguranca.api.dashboard.dto.VolumePorCategoriaDTO;
import com.api.seguranca.api.dashboard.service.DashboardService;
import com.api.seguranca.api.viagem.entity.ViagemEntity;
import com.api.seguranca.api.manutencao.dto.ManutencaoDTO;
import com.api.seguranca.api.manutencao.entity.ManutencaoEntity;
import com.api.seguranca.api.manutencao.service.ManutencaoService;


@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final DashboardService service;
    private final ManutencaoService manutencaoService;

    public DashboardController(DashboardService service, ManutencaoService manutencaoService) {
        this.service = service;
        this.manutencaoService = manutencaoService;
    }

    @GetMapping
    public ResponseEntity<DashboardDTO> getDashboard() {
        return ResponseEntity.ok(service.getDashboard());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DashboardDTO> getTotalPercorridoVeiculo(@PathVariable Long id){
        return ResponseEntity.ok(service.somarKmPorVeiculo(id));
    }
    @GetMapping("/categoria/{tipo}")
    public ResponseEntity<VolumePorCategoriaDTO> retornoVolumePorCategoria(@PathVariable String tipo){
        return ResponseEntity.ok(service.retornoVolumePorCategoria(tipo));
    }
    @GetMapping("/manutencao")
    public ResponseEntity<List<ManutencaoDTO>> getCronogramaManutencao(){
        return ResponseEntity.ok(manutencaoService.cronogramaManutencao());
    }
    @PostMapping("/manutencao")
    public ManutencaoEntity criar(@RequestBody ManutencaoDTO dto){
        return manutencaoService.salvarManutencao(dto);
    }
    @GetMapping("/ranking")
    public ResponseEntity<RankingVeiculoDTO> getRanking() {
        return ResponseEntity.ok(service.getVeiculoMaisUtilizado());
    }
    @GetMapping("/projecao")
    public ResponseEntity<ProjecaoFinanceiraDTO> getProjecaoFinanceira() {
        return ResponseEntity.ok(service.getProjecaoFinanceiraMes());
    }
        
}