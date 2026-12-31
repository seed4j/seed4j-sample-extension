package com.seed4j.extension.generator.server.springboot.banner;

import static org.assertj.core.api.Assertions.assertThat;

import com.seed4j.api.resource.Seed4JModuleApiDoc;
import com.seed4j.api.resource.Seed4JModuleResource;
import com.seed4j.api.resource.Seed4JModuleResourceProvider;
import com.seed4j.extension.UnitTest;
import com.seed4j.test.FakeSeed4JModuleServices;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class BannerModuleResourcesTest {

  private static Stream<Arguments> banners() {
    return Stream.of(
      Arguments.of(new BannerSeed4JV2ModuleResource(), "banner-seed4j-v2", "Add banner Seed4J v2"),
      Arguments.of(new BannerSeed4JV3ModuleResource(), "banner-seed4j-v3", "Add banner Seed4J v3"),
      Arguments.of(new BannerSeed4JV7ModuleResource(), "banner-seed4j-v7", "Add banner Seed4J v7 for Angular"),
      Arguments.of(new BannerSeed4JV7ReactModuleResource(), "banner-seed4j-v7-react", "Add banner Seed4J v7 for React"),
      Arguments.of(new BannerSeed4JV7VueModuleResource(), "banner-seed4j-v7-vue", "Add banner Seed4J v7 for Vue")
    );
  }

  @ParameterizedTest
  @MethodSource("banners")
  void shouldDescribeBanner(Seed4JModuleResourceProvider provider, String slug, String description) {
    Seed4JModuleResource resource = provider.get(new FakeSeed4JModuleServices());

    assertThat(resource.slug().get()).isEqualTo(slug);
    assertThat(resource.apiDoc()).isEqualTo(new Seed4JModuleApiDoc("Spring Boot - Banner", description));
  }
}
