package com.seed4j.extension.shared.dependencies.infrastructure.secondary;

import static org.assertj.core.api.Assertions.assertThat;

import com.seed4j.api.resource.Seed4JDependenciesVersions;
import com.seed4j.extension.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class Seed4jSampleExtensionDependenciesVersionsTest {

  @Test
  void shouldDeclareExistingFiles() {
    Seed4JDependenciesVersions versions = new Seed4jSampleExtensionDependenciesVersions().get();

    List<String> paths = new ArrayList<>();
    versions.maven().ifPresent(paths::add);
    paths.addAll(versions.npm().values());

    assertThat(paths)
      .hasSize(2)
      .allSatisfy(path -> assertThat(getClass().getResource(path)).as(path).isNotNull());
  }
}
