package com.example.demo.security;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.example.demo.dao.StaffDetailsRepository;
import com.example.demo.model.StaffDetails;

@Component
public class SecurityUserDetailsService implements UserDetailsService {

    @Autowired
    private StaffDetailsRepository staffDetailsRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
    {
    	 System.out.println("[UserDetailsService-StaffService] loadUserByUsername() called with username: " + username);

        if("AUTHENTICATION-SERVICE".equals(username) || "PATIENT-SERVICE".equals(username) || "APPOINTMENT-SERVICE".equals(username) || "BED-SERVICE".equals(username))
        {
        	System.out.println(" [UserDetailsService-StaffService] Detected INTERNAL SERVICE user");	
        	// This is not a real user, so we don’t look in DB.
        	List<GrantedAuthority> authoritiesBySpring = new ArrayList<>();
        	
        	 authoritiesBySpring.add(new SimpleGrantedAuthority("INTERNAL_SERVICE"));
        	 UserDetails internalUser = User.builder()
                     .username(username)
                     .password("") 
                     .authorities(authoritiesBySpring)
                     .build();

             System.out.println(" [UserDetailsService-StaffService] Returning internal user with authorities: " + internalUser.getAuthorities());
             return internalUser;

        }
        else
        {
        	StaffDetails staffDetails = staffDetailsRepository.findByStaffId(username);

            if (staffDetails == null) 
            {
            	System.out.println("[UserDetailsService-StaffService] No staff found for ID: " + username);
                throw new UsernameNotFoundException("User not found with staffId: " + username);
            }
            System.out.println("[UserDetailsService-StaffService] Found staff: " + staffDetails.getFirstName() 
            + " | Role: " + staffDetails.getRole());
            List<GrantedAuthority> authoritiesBySpring = new ArrayList<>();

            authoritiesBySpring.add(new SimpleGrantedAuthority("ROLE_" + staffDetails.getRole()));

            System.out.println("[UserDetailsService-StaffService] Authorities created: " + authoritiesBySpring);
            UserDetails springUser = User.builder()
                    .username(staffDetails.getStaffId())
                    .password("") 
                    .authorities(authoritiesBySpring)
                    .build();

            System.out.println(" [UserDetailsService-StaffService] Final UserDetails created: " 
                    + springUser.getUsername() + " | Authorities: " + springUser.getAuthorities());

            return springUser;
            
        }
        
    }  
     
    

}
