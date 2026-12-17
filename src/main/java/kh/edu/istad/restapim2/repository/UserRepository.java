package kh.edu.istad.restapim2.repository;

import kh.edu.istad.restapim2.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static javax.swing.text.html.HTML.Tag.SELECT;

public interface UserRepository extends JpaRepository<User, UUID> {

    @Query(value = """
        SELECT EXISTS (
            SELECT 1
            FROM m2_users
            WHERE username = :username
        )
        """, nativeQuery = true)
    boolean existsByUsername(@Param("username") String username);
//    /**
//     * SELECT EXISTS(
//     *     SELECT *
//     *     FROM m2_users
//     *     WHERE id = '2dddbea3-6799-481a-be05-db67665a8238'
//     * );
//     */
//    boolean existsByUsername(String username);

    // Expected result -> Single -> Optional<SingleObject>
    Optional<User> findByUsername(String username);

    Optional<User> findByUsernameAndIsActive(String username, Boolean isActive);

    // Expected result -> List
    List<User> findByIsActive(Boolean isActive);

}