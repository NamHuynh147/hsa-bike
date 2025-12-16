package ceb.model;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;

public interface MemberRepository extends CrudRepository<Member, String>{
    @Transactional
    @Modifying
    @Query(value = "UPDATE Member SET Role = :role WHERE MemberId = :id", nativeQuery = true)
    public int updateRole(@Param("id") String id, @Param("role") Role role);
    public Member findByEmail(String email);
}