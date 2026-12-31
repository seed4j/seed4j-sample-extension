package com.seed4j.extension.shared.dependencies.infrastructure.secondary;

import static com.seed4j.extension.shared.dependencies.domain.Seed4jSampleExtensionNodePackagesVersionSource.SEED4J_SAMPLE_EXTENSION;

import com.google.auto.service.AutoService;
import com.seed4j.api.resource.Seed4JDependenciesVersions;
import com.seed4j.api.resource.Seed4JDependenciesVersionsProvider;

/**
 * The dependencies versions files of the modules of this extension: they are used first for its modules, and
 * seed4j-core-modules files are used for the versions they don't declare.
 */
@AutoService(Seed4JDependenciesVersionsProvider.class)
public class Seed4jSampleExtensionDependenciesVersions implements Seed4JDependenciesVersionsProvider {

  private static final String DEPENDENCIES = "/generator/seed4j-sample-extension-dependencies/";

  @Override
  public Seed4JDependenciesVersions get() {
    return Seed4JDependenciesVersions.builder()
      .maven(DEPENDENCIES + "pom.xml")
      .npm(SEED4J_SAMPLE_EXTENSION, DEPENDENCIES + "seed4j-sample-extension/package.json")
      .build();
  }
}
