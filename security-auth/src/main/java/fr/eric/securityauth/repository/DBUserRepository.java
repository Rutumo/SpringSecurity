package fr.eric.securityauth.repository;

import fr.eric.securityauth.model.DBUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DBUserRepository extends JpaRepository<DBUser,Integer> {

    public DBUser findByUsername(String username);
}
