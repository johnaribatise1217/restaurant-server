package com.restaurant.restaurantsystem.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name="user_table")
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper=true)
public class User extends BaseEntity {
  private String email;
  private boolean isVerified;

  private String password;

  @Enumerated(EnumType.STRING)
  private UserRole role;

  @ManyToOne()
  @JoinColumn(name="restaurant_id")
  private Restaurant restaurant;

  @OneToOne(mappedBy="user", cascade=CascadeType.ALL, orphanRemoval=true)
  @JoinColumn(name="user_profile_id")
  private UserProfile userProfile;
}
