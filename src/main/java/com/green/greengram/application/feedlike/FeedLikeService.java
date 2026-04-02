package com.green.greengram.application.feedlike;

import com.green.greengram.application.feedlike.model.FeedLikeReq;
import com.green.greengram.entity.Feed;
import com.green.greengram.entity.FeedLike;
import com.green.greengram.entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class FeedLikeService {
    private final FeedLikeMapper feedLikeMapper;
    private final FeedLikeRepository feedLikeRepository;

    public boolean toggleFeedLike(FeedLikeReq req) {
        User user = new User();
        user.setId( req.getSignedUserId() );

        Feed feed = new Feed();
        feed.setId( req.getFeedId() );

        FeedLike feedLike = feedLikeRepository.findByFeedAndUser(feed, user);

        if(feedLike == null){
            FeedLike newLike = new FeedLike(feed, user);
            feedLikeRepository.save(newLike);
            return true;
        }

        feedLikeRepository.delete(feedLike);
        return false;

    }
}
