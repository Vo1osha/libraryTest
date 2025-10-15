package com.Library.vniirt.config;

import com.Library.vniirt.entity.Employee;
import com.Library.vniirt.entity.Role;
import com.Library.vniirt.repository.EmployeeRepository;
import com.Library.vniirt.repository.RoleRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;
@Component
@RequiredArgsConstructor
public class DataInitializer {
    private final RoleRepository roleRepository;
    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;


    @PostConstruct
    public void init() {
        if (roleRepository.count() == 0) {
            Role adminRole = new Role();
            adminRole.setName("ADMIN");
            roleRepository.save(adminRole);

            Role userRole = new Role();
            userRole.setName("USER");
            roleRepository.save(userRole);
        }

        if (employeeRepository.count() == 0) {
            Employee admin = new Employee();
            admin.setUsername("admin");
            admin.setFullName("Калинина Анастасия Алексеевна");
            admin.setPost("Техник");
            admin.setDepartment("028");
            admin.setPassword(passwordEncoder.encode("admin"));


            Role adminRole = roleRepository.findByName("ADMIN").get();
            admin.setRoles(Set.of(adminRole));

            Employee user = new Employee();
            user.setUsername("user");
            user.setFullName("Петров Петрович Петров");
            user.setPassword(passwordEncoder.encode("user"));
            Role usernRole = roleRepository.findByName("USER").get();
            user.setRoles(Set.of(usernRole));

            employeeRepository.save(user);
            employeeRepository.save(admin);


            Employee tester = new Employee();
            tester.setUsername("tester");
            tester.setFullName("tester");
            tester.setPassword(passwordEncoder.encode("tester"));

            tester.setRoles(Set.of(usernRole));

            employeeRepository.save(tester);
        }
    }
}
