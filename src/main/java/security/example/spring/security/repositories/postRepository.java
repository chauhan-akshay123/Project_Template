package security.example.spring.security.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import security.example.spring.security.entity.Post;

@Repository
public interface postRepository extends JpaRepository<Post, Long> {
}
