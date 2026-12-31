package com.seed4j.extension.generator.prettier.properties;

import static com.seed4j.extension.shared.slug.domain.Seed4jSampleExtensionModuleSlug.PRETTIER_PLUGIN_PROPERTIES;
import static com.seed4j.modules.shared.slug.Seed4JCoreModuleSlug.PRETTIER;

import com.google.auto.service.AutoService;
import com.seed4j.api.resource.Seed4JModuleOrganization;
import com.seed4j.api.resource.Seed4JModulePropertiesDefinition;
import com.seed4j.api.resource.Seed4JModuleResource;
import com.seed4j.api.resource.Seed4JModuleResourceProvider;
import com.seed4j.api.resource.Seed4JModuleServices;

@AutoService(Seed4JModuleResourceProvider.class)
public class PrettierPluginsModuleResource implements Seed4JModuleResourceProvider {

  @Override
  public Seed4JModuleResource get(Seed4JModuleServices services) {
    return Seed4JModuleResource.builder()
      .slug(PRETTIER_PLUGIN_PROPERTIES)
      .propertiesDefinition(Seed4JModulePropertiesDefinition.EMPTY)
      .apiDoc("Prettier", "Format .properties files with prettier")
      .organization(Seed4JModuleOrganization.builder().addDependency(PRETTIER).build())
      .tags("prettier")
      .factory(new PrettierPluginsModuleFactory()::buildPropertiesPluginModule);
  }
}
