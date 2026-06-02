// package com.api.seguranca.api.manutencao.controller;

// import java.util.List;

// import org.apache.catalina.startup.ClassLoaderFactory.Repository;
// import org.springframework.data.repository.query.Param;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;
// import com.api.seguranca.api.manutencao.service.ManutencaoService;

// import com.api.seguranca.api.manutencao.dto.ManutencaoDTO;
// import com.api.seguranca.api.manutencao.entity.ManutencaoEntity;

// import lombok.RequiredArgsConstructor;

// @RestController
// @RequestMapping("/manutencao")
// public class ManutencaoController {
//     private final ManutencaoService manutencaoService;

//     public ManutencaoController(ManutencaoService manutencaoService) {
//         this.manutencaoService = manutencaoService;

//     }

//     @GetMapping("/manutencao")
//     public ResponseEntity<List<ManutencaoDTO>> getCronogramaManutencao(){
//         return ResponseEntity.ok(manutencaoService.cronogramaManutencao());
//     }

//     @PostMapping("/manutencao")
//     public ManutencaoEntity criar(@RequestBody ManutencaoDTO dto){
//         return manutencaoService.salvarManutencao(dto);

//     }
    
// }
