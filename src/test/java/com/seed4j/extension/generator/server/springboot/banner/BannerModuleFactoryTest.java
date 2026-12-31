package com.seed4j.extension.generator.server.springboot.banner;

import static com.seed4j.test.Seed4JModulesAssertions.assertThatModule;
import static com.seed4j.test.Seed4JModulesFixture.testModuleProperties;

import com.seed4j.api.Seed4JModule;
import com.seed4j.extension.UnitTest;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class BannerModuleFactoryTest {

  @ParameterizedTest
  @ValueSource(
    strings = {
      "banner-seed4j-v2.txt", "banner-seed4j-v3.txt", "banner-seed4j-v7.txt", "banner-seed4j-v7-react.txt", "banner-seed4j-v7-vue.txt",
    }
  )
  void shouldAddBanner(String bannerFile) {
    Seed4JModule module = new BannerModuleFactory(bannerFile).buildModule(testModuleProperties());

    assertThatModule(module).hasFiles("src/main/resources/banner.txt");
  }
}
