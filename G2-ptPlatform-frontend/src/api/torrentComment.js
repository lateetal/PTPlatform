import { api } from './auth';

export const likeTorrentComment = (commentId) => {
  return api.post(`/torrent/comments/${commentId}/like`);
};

export const getCommentReplies = (commentId) => {
  return api.get(`/torrent/comments/${commentId}/replies`);
};

export const addCommentReply = (commentId, replyData) => {
  return api.post(`/torrent/comments/${commentId}/replies`, replyData);
};