package com.boot.configuration.properties;

import com.boot.configuration.properties.beans.Property;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesBindingPostProcessor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
//@EnableConfigurationProperties
/*No need to write this annotation from spring boot 3.4 onwards*/
public class SpringBootConfigurationPropertiesApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringBootConfigurationPropertiesApplication.class, args);
		Property property = context.getBean("property", Property.class);
		System.out.println(property);
		//ConfigurationPropertiesBindingPostProcessor
	}

}
