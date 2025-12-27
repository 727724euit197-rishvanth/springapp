package com.examly.springapp.service;

import com.examly.springapp.model.Comment;
import java.util.List;
import java.util.Optional;

public interface CommentService {
    Comment saveComment(Comment comment);
    List<Comment> findAllComments();
    Optional<Comment> findCommentById(Long id);
    Comment updateComment(Long id, Comment commentDetails);
    void deleteComment(Long id);
}
