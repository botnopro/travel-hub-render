package edu.uet.travel_hub.infrastructure.persistence.repository;

import edu.uet.travel_hub.infrastructure.persistence.entity.FollowEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaFollowRepository extends JpaRepository<FollowEntity, Long> {
    List<FollowEntity> findByFollowingId(Long followingId);
    List<FollowEntity> findByFollowerId(Long followerId);
    Optional<FollowEntity> findByFollowerIdAndFollowingId(Long followerId, Long followingId);
    boolean existsByFollowerIdAndFollowingId(Long followerId, Long followingId);
}
