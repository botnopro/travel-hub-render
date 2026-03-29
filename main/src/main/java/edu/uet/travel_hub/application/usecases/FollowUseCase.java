package edu.uet.travel_hub.application.usecases;

import edu.uet.travel_hub.domain.dto.response.UserFollowResponse;
import java.util.List;

public interface FollowUseCase {
    List<UserFollowResponse> getFollowers(Long currentUserId, Long targetUserId);
    List<UserFollowResponse> getFollowing(Long currentUserId, Long targetUserId);
    void followUser(Long currentUserId, Long targetUserId);
    void unfollowUser(Long currentUserId, Long targetUserId);
}
