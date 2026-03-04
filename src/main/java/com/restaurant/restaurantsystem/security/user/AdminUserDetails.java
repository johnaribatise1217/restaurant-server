package com.restaurant.restaurantsystem.security.user;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.restaurant.restaurantsystem.model.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdminUserDetails implements UserDetails{
  private Long id;
  private String email;
  private String password;
  private Collection<GrantedAuthority> authorities;

  public static AdminUserDetails buildAdminUserDetails(User user){
    List<GrantedAuthority> authorities = Collections.singletonList(
      new SimpleGrantedAuthority(user.getRole().name())
    );

    return new AdminUserDetails(
      user.getId(),
      user.getEmail(),
      user.getPassword(),
      authorities
    );
  }

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return authorities;
  }

  @Override
  public @Nullable String getPassword() {
    return password;
  }

  @Override
  public String getUsername() {
    return email;
  }

}
