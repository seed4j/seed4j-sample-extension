package com.seed4j.extension.generator.server.springboot.startupreport;

import static com.seed4j.extension.shared.slug.domain.Seed4jSampleExtensionModuleSlug.SPRING_BOOT_STARTUP_REPORT;
import static com.seed4j.modules.shared.slug.Seed4JCoreModuleSlug.SPRING_BOOT;

import com.google.auto.service.AutoService;
import com.seed4j.api.resource.Seed4JModuleOrganization;
import com.seed4j.api.resource.Seed4JModulePropertiesDefinition;
import com.seed4j.api.resource.Seed4JModuleResource;
import com.seed4j.api.resource.Seed4JModuleResourceProvider;
import com.seed4j.api.resource.Seed4JModuleServices;

@AutoService(Seed4JModuleResourceProvider.class)
public class SpringBootStartupReportModuleResource implements Seed4JModuleResourceProvider {

  @Override
  public Seed4JModuleResource get(Seed4JModuleServices services) {
    return Seed4JModuleResource.builder()
      .slug(SPRING_BOOT_STARTUP_REPORT)
      .propertiesDefinition(Seed4JModulePropertiesDefinition.EMPTY)
      .apiDoc(
        "Spring Boot",
        "Generates an interactive Spring Boot application startup report that lets you understand what contributes to the application startup time and perhaps helps to optimize it"
      )
      .organization(Seed4JModuleOrganization.builder().addDependency(SPRING_BOOT).build())
      .tags("server", "spring", "spring-boot")
      .factory(new SpringBootStartupReportModuleFactory()::buildModule);
  }
}
