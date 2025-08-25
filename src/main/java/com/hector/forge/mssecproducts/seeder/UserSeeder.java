package com.hector.forge.mssecproducts.seeder;

import com.hector.forge.mssecproducts.model.Rol;
import com.hector.forge.mssecproducts.model.User;
import com.hector.forge.mssecproducts.repositories.RolRepository;
import com.hector.forge.mssecproducts.repositories.UserRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserSeeder {

    private final UserRepository userRepository;
    private final RolRepository rolRepository;

    @PostConstruct
    public void init(){
            Rol rol1 = new Rol();
            rol1.setName("ADMIN");
            rolRepository.save(rol1);

            Rol rol2 = new Rol();
            rol2.setName("USER");
            rolRepository.save(rol2);

            User user1 = new User();
            user1.setName("Hector");
            user1.setSurname("Hernandez");
            user1.setDni("73904013");
            user1.setPhone("910658335");
            user1.setEmail("hector@gmail.com");
            user1.setPassword("contra1234");
            user1.setActive(true);
            user1.setRol(rolRepository.findByName("ADMIN").get());
            userRepository.save(user1);

            User user2 = new User();
            user2.setName("Jhon");
            user2.setSurname("Doe");
            user2.setDni("77889987");
            user2.setPhone("987345123");
            user2.setEmail("doe@gmail.com");
            user2.setPassword("xd393s");
            user2.setActive(true);
            user2.setRol(rolRepository.findByName("USER").get());
            userRepository.save(user2);
    }
}
