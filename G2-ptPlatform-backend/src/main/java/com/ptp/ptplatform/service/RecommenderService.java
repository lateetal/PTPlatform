package com.ptp.ptplatform.service;

import com.ptp.ptplatform.entity.TORRENT;
import java.util.*;


public interface RecommenderService {
    List<TORRENT> recommendForUser(String username, int limit);
    List<TORRENT> getSimilarTorrents(Integer torrentId, int limit);
    List<TORRENT> getPopularTorrents(int limit);

    void markRecommendationAsShown(String username, Integer torrentId);
    void markRecommendationAsClicked(String username, Integer torrentId);
}
