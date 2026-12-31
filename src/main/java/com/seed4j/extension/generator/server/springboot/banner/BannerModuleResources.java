package com.seed4j.extension.generator.server.springboot.banner;

import static com.seed4j.extension.shared.slug.domain.Seed4jSampleExtensionFeatureSlug.BANNER;
import static com.seed4j.modules.shared.slug.Seed4JCoreModuleSlug.SPRING_BOOT;

import com.seed4j.api.resource.Seed4JModuleOrganization;
import com.seed4j.api.resource.Seed4JModulePropertiesDefinition;
import com.seed4j.api.resource.Seed4JModuleResource;
import com.seed4j.api.resource.Seed4JModuleSlugFactory;

final class BannerModuleResources {

  private BannerModuleResources() {}

  static Seed4JModuleResource banner(Seed4JModuleSlugFactory slug, String description, String bannerFile) {
    return Seed4JModuleResource.builder()
      .slug(slug)
      .propertiesDefinition(Seed4JModulePropertiesDefinition.EMPTY)
      .apiDoc("Spring Boot - Banner", description)
      .organization(Seed4JModuleOrganization.builder().feature(BANNER).addDependency(SPRING_BOOT).build())
      .tags("server", "spring", "spring-boot", "banner")
      .factory(new BannerModuleFactory(bannerFile)::buildModule);
  }
}
