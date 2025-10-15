package com.Library.vniirt.security;

import com.Library.vniirt.entity.Employee;
import com.Library.vniirt.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@Service
@Setter
public class EmployeeUserDetailsService implements UserDetailsService {

    private final EmployeeRepository employeeRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Employee employee = employeeRepository.findByUsername(username)
                .orElseThrow(() -> {
                    log.error("user not found: " + username);
                    return new UsernameNotFoundException("User not found" + username);
                });


        log.info("user found: " + username);
        return new EmployeeUserDetails(employee);

    }
}