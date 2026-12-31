package com.seed4j.extension.generator.server.springboot.startupreport;

import static com.seed4j.test.Seed4JModulesAssertions.assertThatModuleWithFiles;
import static com.seed4j.test.Seed4JModulesAssertions.pomFile;

import com.seed4j.api.Seed4JModule;
import com.seed4j.api.properties.Seed4JModuleProperties;
import com.seed4j.extension.UnitTest;
import com.seed4j.test.Seed4JModulesFixture;
import com.seed4j.test.TestFileUtils;
import org.junit.jupiter.api.Test;

@UnitTest
class SpringBootStartupReportModuleFactoryTest {

  private final SpringBootStartupReportModuleFactory factory = new SpringBootStartupReportModuleFactory();

  @Test
  void shouldAddStartupReportDependency() {
    Seed4JModuleProperties properties = Seed4JModulesFixture.propertiesBuilder(TestFileUtils.tmpDirForTest()).build();

    Seed4JModule module = factory.buildModule(properties);

    // @formatter:off
    assertThatModuleWithFiles(module, pomFile())
      .hasFile("pom.xml")
        .containing("<artifactId>spring-boot-startup-report</artifactId>")
        .containing("<spring-boot-startup-report.version>0.2.0</spring-boot-startup-report.version>");
    // @formatter:on
  }
}
