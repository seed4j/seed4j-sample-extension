package com.seed4j.extension.generator.server.springboot.banner;

import static com.seed4j.extension.generator.server.springboot.banner.BannerModuleResources.banner;
import static com.seed4j.extension.shared.slug.domain.Seed4jSampleExtensionModuleSlug.BANNER_SEED4J_V7_REACT;

import com.google.auto.service.AutoService;
import com.seed4j.api.resource.Seed4JModuleResource;
import com.seed4j.api.resource.Seed4JModuleResourceProvider;
import com.seed4j.api.resource.Seed4JModuleServices;

@AutoService(Seed4JModuleResourceProvider.class)
public class BannerSeed4JV7ReactModuleResource implements Seed4JModuleResourceProvider {

  @Override
  public Seed4JModuleResource get(Seed4JModuleServices services) {
    return banner(BANNER_SEED4J_V7_REACT, "Add banner Seed4J v7 for React", "banner-seed4j-v7-react.txt");
  }
}
