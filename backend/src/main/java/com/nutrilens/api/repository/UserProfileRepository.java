package com.nutrilens.api.repository;
import com.nutrilens.api.model.*;import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;
public interface UserProfileRepository extends JpaRepository<UserProfile,Long>{Optional<UserProfile> findByUser(AppUser user);}
