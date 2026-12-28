package com.mapit.sup.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import org.springframework.web.servlet.resource.ResourceUrlEncodingFilter;

import jakarta.annotation.PostConstruct;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    // images base dir (local / staging / prod )
    @Value("${inventory.image.base-dir}")
    private String inventoryImageBaseDir;
    
    @Value("${odop.image.base-path}")
    private String odopImageBasePath;

    @Value("${document.upload.productImages}")
    private String productImagesPath;

    
    @Value("${feedback.images.upload-dir}")
    private String feedbackPath;
    
    @Value("${document.upload.categoryImages}")
    private String categoryImagePath;
    
    @Value("${service.document.base-dir}")
    private String serviceDocumentBaseDir;

    @PostConstruct
    public void init() {
     //   System.out.println("WebConfig ACTIVE, inventoryImageBaseDir = " + inventoryImageBaseDir);
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        // ---------- 1) INVENTORY IMAGES FROM FILE SYSTEM ----------
        // URL pattern: /images/inventory/{inventoryId}/{fileName}
    	//folder:=/data/aajiveeka/uploads/staging/inventory/{inventoryId}/{fileName}
        // Folder:      <inventory.image.base-dir>/{inventoryId}/{fileName}
        //
        // Example:
        // inventory.image.base-dir=D:/aajiveekaMart/uploads/local/inventory
        // URL:  /images/inventory/5/image1.jpg
        // Path: D:/aajiveekaMart/uploads/local/inventory/5/image1.jpg

        String basePath = inventoryImageBaseDir;
        if (!basePath.endsWith("/") && !basePath.endsWith("\\")) {
            basePath = basePath + "/";
        }
       
        String basePath1 = odopImageBasePath;
        if (!basePath1.endsWith("/") && !basePath1.endsWith("\\")) {
            basePath1 = basePath1 + "/";
        }
        
        String basePath2 = productImagesPath;
        if (!basePath2.endsWith("/") && !basePath2.endsWith("\\")) {
            basePath2 = basePath2 + "/";
        }
        
        String feedback = feedbackPath;
        if (!feedback.endsWith("/") && !feedback.endsWith("\\")) {
        	feedback = feedback + "/";
        }
        
        
        String categoryImage = categoryImagePath;
        if (!categoryImage.endsWith("/") && !categoryImage.endsWith("\\")) {
        	categoryImage = categoryImage + "/";
        }
        
        registry
        
            .addResourceHandler("/images/inventory/**")
            .addResourceLocations("file:" + basePath)
            .setCachePeriod(0);
        
        
        //-------odop images 
        registry
        .addResourceHandler("/images/**")
      //.addResourceLocations("file:D:/aajiveekaMart/uploads/local/image/")
        .addResourceLocations("file:" + basePath1)
        .setCachePeriod(0);

        
        //product-images 
        registry.addResourceHandler("/product-images/**")
        .addResourceLocations("file:" + basePath2 + "/");
        

      //feedback-images 
        registry.addResourceHandler("/feedback-images/**")
        .addResourceLocations("file:" + feedback + "/");
        
        //category images 
        registry.addResourceHandler("/category-images/**")
        .addResourceLocations("file:" + categoryImage + "/");
        // ---------- 2) EXISTING STATIC RESOURCES (CSS/JS/IMAGES) ----------
        registry
            .addResourceHandler("/**")
            .addResourceLocations("classpath:/static/")
            .setCachePeriod(0);
        
     // Expose the Swagger JSON document path
        registry.addResourceHandler("swagger-ui.html")
          .addResourceLocations("classpath:/META-INF/resources/");
        
        // Expose all static assets (JS/CSS)
        registry.addResourceHandler("/webjars/**")
          .addResourceLocations("classpath:/META-INF/resources/webjars/");
        
        registry.addResourceHandler("/images/inventory/**")
        .addResourceLocations("file:" + inventoryImageBaseDir + "/");
        
        registry.addResourceHandler(
                "/service-documents/**")
                .addResourceLocations(
                        "file:" +
                        serviceDocumentBaseDir +
                        "/");
     
    }

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        

        registry.addViewController("/{path:[^\\.]*}")
                .setViewName("forward:/index.html");

        registry.addViewController("/**/{path:[^\\.]*}")
                .setViewName("forward:/index.html");
    }

    // ---------- I18N INTERCEPTOR ----------
    @Bean
    public LocaleChangeInterceptor localeChangeInterceptor() {
        LocaleChangeInterceptor lci = new LocaleChangeInterceptor();
        lci.setParamName("lang");
        return lci;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(localeChangeInterceptor());
    }

    // ---------- RESOURCE URL ENCODING FILTER ----------
    @Bean
    public ResourceUrlEncodingFilter resourceUrlEncodingFilter() {
        return new ResourceUrlEncodingFilter();
    }
}
