package com.edinson.kalabalik.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.http.CacheControl;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.resource.PathResourceResolver;

import java.io.IOException;

// Serves the built React app from static/. Page addresses such as /u/eddie have no file behind them,
// so they get index.html and React Router shows the right page.
@Configuration
public class SpaConfig implements WebMvcConfigurer {

    // Tests point this at a small stand-in, so they don't need an npm build
    @Value("${app.frontend-location:classpath:/static/}")
    private String frontendLocation;

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/").setViewName("forward:/index.html");
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/**")
                .addResourceLocations(frontendLocation)
                // Browsers ask whether a file changed, so a new version shows up right after a deploy
                .setCacheControl(CacheControl.noCache())
                .resourceChain(true)
                .addResolver(new PathResourceResolver() {
                    @Override
                    protected Resource getResource(String resourcePath, Resource location) throws IOException {
                        Resource file = super.getResource(resourcePath, location);
                        if (file != null) {
                            return file;
                        }
                        // Missing files and unknown API addresses stay a 404
                        if (resourcePath.contains(".") || resourcePath.startsWith("api/")) {
                            return null;
                        }
                        return super.getResource("index.html", location);
                    }
                });
    }
}
