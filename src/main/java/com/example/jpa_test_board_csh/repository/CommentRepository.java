package com.example.jpa_test_board_csh.repository;

import com.example.jpa_test_board_csh.entity.Board;
import com.example.jpa_test_board_csh.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository
        extends JpaRepository<Comment,Long> {

    Long countByBoardId(Long boardId);

    List<Comment> findAllByBoardId(Long id);

    List<Comment> board(Board board);
}
