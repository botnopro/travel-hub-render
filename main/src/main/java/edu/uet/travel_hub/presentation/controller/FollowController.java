package edu.uet.travel_hub.presentation.controller;

import edu.uet.travel_hub.application.usecases.FollowUseCase;
import edu.uet.travel_hub.domain.dto.response.UserFollowResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class FollowController {

    private final FollowUseCase followUseCase;

    // MOCK_CURRENT_USER_ID is just for bypassing auth context temporarily
    private final Long MOCK_CURRENT_USER_ID = 1L;

    @GetMapping("/{userId}/followers")
    public ResponseEntity<List<UserFollowResponse>> getFollowers(@PathVariable Long userId) {
        return ResponseEntity.ok(followUseCase.getFollowers(MOCK_CURRENT_USER_ID, userId));
    }

    @GetMapping("/{userId}/following")
    public ResponseEntity<List<UserFollowResponse>> getFollowing(@PathVariable Long userId) {
        return ResponseEntity.ok(followUseCase.getFollowing(MOCK_CURRENT_USER_ID, userId));
    }

    @PostMapping("/{targetUserId}/follow")
    public ResponseEntity<Void> followUser(@PathVariable Long targetUserId) {
        followUseCase.followUser(MOCK_CURRENT_USER_ID, targetUserId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{targetUserId}/follow")
    public ResponseEntity<Void> unfollowUser(@PathVariable Long targetUserId) {
        followUseCase.unfollowUser(MOCK_CURRENT_USER_ID, targetUserId);
        return ResponseEntity.ok().build();
    }
}
