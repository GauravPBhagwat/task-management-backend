package com.ios.backend.repositories;
import com.ios.backend.entities.Sprint;
import org.springframework.data.jpa.repository.JpaRepository;
public interface SprintRepository extends JpaRepository<Sprint, Long> {

}
