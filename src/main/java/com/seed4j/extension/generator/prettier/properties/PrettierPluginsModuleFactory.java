package com.seed4j.extension.generator.prettier.properties;

import static com.seed4j.api.Seed4JModule.moduleBuilder;
import static com.seed4j.api.Seed4JModule.packageName;
import static com.seed4j.extension.shared.dependencies.domain.Seed4jSampleExtensionNodePackagesVersionSource.SEED4J_SAMPLE_EXTENSION;
import static com.seed4j.modules.shared.lintstaged.LintStagedShortcuts.preCommitActions;
import static com.seed4j.modules.shared.lintstaged.LintStagedShortcuts.preCommitCommands;
import static com.seed4j.modules.shared.lintstaged.LintStagedShortcuts.stagedFilesFilter;

import com.seed4j.api.Seed4JModule;
import com.seed4j.api.error.Assert;
import com.seed4j.api.properties.Seed4JModuleProperties;

class PrettierPluginsModuleFactory {

  Seed4JModule buildPropertiesPluginModule(Seed4JModuleProperties properties) {
    Assert.notNull("properties", properties);

    // @formatter:off
    return moduleBuilder(properties)
      .packageJson()
        .addDevDependency(packageName("prettier-plugin-properties"), SEED4J_SAMPLE_EXTENSION)
        .and()
      // the lint-staged shortcuts come from the toolkit of seed4j-core-modules
      .with(preCommitActions(stagedFilesFilter("*.properties"), preCommitCommands("prettier --write")))
      .build();
    // @formatter:on
  }
}
