package org.biller.modules.user.repository;

import java.sql.SQLException;
import java.util.Optional;
import java.util.List;
import org.biller.modules.user.model.User;

public interface UserRepository {

    User create(String username, String email, String password)
        throws SQLException;

    Optional<User> findById(long id)
        throws SQLException;

    Optional<User> findByUsername(String username)
        throws SQLException;

    List<User> findAll() throws SQLException;

    boolean updateUsername(long id, String newName)
        throws SQLException;

    boolean existsByUsername(String username)
        throws SQLException;

}