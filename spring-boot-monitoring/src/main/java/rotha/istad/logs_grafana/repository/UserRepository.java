package rotha.istad.logs_grafana.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rotha.istad.logs_grafana.domain.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
