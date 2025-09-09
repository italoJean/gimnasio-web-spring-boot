package com.spring_boot_gimnasio.configuration.app;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.web.config.EnableSpringDataWebSupport;

@Configuration
@EnableSpringDataWebSupport(pageSerializationMode = EnableSpringDataWebSupport.PageSerializationMode.VIA_DTO)
// PARA EL PAGEABLE NO TENGA CONFLICTOS AL MOMENTO DE FILTRAR Y NO SALGA EL WARNING
public class WebConfig {
}
