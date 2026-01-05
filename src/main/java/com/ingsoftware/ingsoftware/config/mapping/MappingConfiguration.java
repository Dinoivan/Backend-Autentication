package com.ingsoftware.ingsoftware.config.mapping;


import com.ingsoftware.ingsoftware.domain.mapping.AdminMapper;
import com.ingsoftware.ingsoftware.domain.mapping.CitizenMapper;
import com.ingsoftware.ingsoftware.domain.mapping.UserMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration("enhancedModelMapperConfiguration")
public class MappingConfiguration {

    @Bean
    public EnhancedModelMapper modelMapper() {
        return new EnhancedModelMapper();
    }

    @Bean
    public AdminMapper adminMapper(){
        return new AdminMapper();
    }

    @Bean
    public CitizenMapper citizenMapper(){
        return new CitizenMapper();
    }

    @Bean
    public UserMapper usersMapper(){
        return new UserMapper();
    }
}
