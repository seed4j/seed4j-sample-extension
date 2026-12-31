package com.seed4j.extension.generator.prettier.properties;

import static com.seed4j.test.Seed4JModulesAssertions.assertThatModuleWithFiles;
import static com.seed4j.test.Seed4JModulesAssertions.lintStagedConfigFile;
import static com.seed4j.test.Seed4JModulesAssertions.packageJsonFile;

import com.seed4j.api.Seed4JModule;
import com.seed4j.api.properties.Seed4JModuleProperties;
import com.seed4j.extension.UnitTest;
import com.seed4j.test.Seed4JModulesFixture;
import com.seed4j.test.TestFileUtils;
import org.junit.jupiter.api.Test;

@UnitTest
class PrettierPluginsModuleFactoryTest {

  private final PrettierPluginsModuleFactory factory = new PrettierPluginsModuleFactory();

  @Test
  void shouldBuildPropertiesPluginModule() {
    Seed4JModuleProperties properties = Seed4JModulesFixture.propertiesBuilder(TestFileUtils.tmpDirForTest()).build();

    Seed4JModule module = factory.buildPropertiesPluginModule(properties);

    // @formatter:off
    assertThatModuleWithFiles(module, packageJsonFile(), lintStagedConfigFile())
      .hasFile("package.json")
        .containing("\"prettier-plugin-properties\": \"0.3.0\"")
        .and()
      .hasFile(".lintstagedrc.cjs")
        .containing("'*.properties': 'prettier --write'");
    // @formatter:on
  }
}
