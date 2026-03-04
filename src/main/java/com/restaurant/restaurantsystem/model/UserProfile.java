package com.restaurant.restaurantsystem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name="user_profile_table")
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper=true)
public class UserProfile extends BaseEntity {
  private String firstName;
  private String lastName;
  private String phoneNumber;
  private String profileImage = "https://res.cloudinary.com/demmgc49v/image/upload/v1695969739/default-avatar_scnpps.jpg";

  @OneToOne
  @JoinColumn(name="user_id")
  private User user;
}
