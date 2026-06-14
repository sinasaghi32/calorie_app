package com.nutrilens.api.repository;
import com.nutrilens.api.model.AppUser;import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;
public interface AppUserRepository extends JpaRepository<AppUser,Long>{Optional<AppUser> findByEmail(String email); boolean existsByEmail(String email);}
