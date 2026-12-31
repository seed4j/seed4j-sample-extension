package com.seed4j.extension.generator.server.springboot.banner;

import static com.seed4j.api.Seed4JModule.from;
import static com.seed4j.api.Seed4JModule.moduleBuilder;
import static com.seed4j.api.Seed4JModule.toSrcMainResources;

import com.seed4j.api.Seed4JModule;
import com.seed4j.api.error.Assert;
import com.seed4j.api.file.Seed4JSource;
import com.seed4j.api.properties.Seed4JModuleProperties;

class BannerModuleFactory {

  private static final Seed4JSource SOURCE = from("server/springboot/banner");

  private final String bannerFile;

  BannerModuleFactory(String bannerFile) {
    Assert.notBlank("bannerFile", bannerFile);

    this.bannerFile = bannerFile;
  }

  Seed4JModule buildModule(Seed4JModuleProperties properties) {
    Assert.notNull("properties", properties);

    // @formatter:off
    return moduleBuilder(properties)
      .files()
        .add(SOURCE.file(bannerFile), toSrcMainResources().append("banner.txt"))
        .and()
      .build();
    // @formatter:on
  }
}
