package com.seed4j.extension.generator.server.springboot.startupreport;

import static com.seed4j.api.Seed4JModule.javaDependency;
import static com.seed4j.api.Seed4JModule.moduleBuilder;

import com.seed4j.api.Seed4JModule;
import com.seed4j.api.error.Assert;
import com.seed4j.api.javadependency.JavaDependency;
import com.seed4j.api.properties.Seed4JModuleProperties;

class SpringBootStartupReportModuleFactory {

  Seed4JModule buildModule(Seed4JModuleProperties properties) {
    Assert.notNull("properties", properties);

    return moduleBuilder(properties).javaDependencies().addDependency(startupReportDependency()).and().build();
  }

  // its version is declared in the versions file of this extension: src/main/resources/generator/seed4j-sample-extension-dependencies/pom.xml
  private static JavaDependency startupReportDependency() {
    return javaDependency()
      .groupId("com.maciejwalkowiak.spring")
      .artifactId("spring-boot-startup-report")
      .versionSlug("spring-boot-startup-report")
      .optional()
      .build();
  }
}
