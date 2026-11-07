package com.example.jpa_test_board_csh.service;

import com.example.jpa_test_board_csh.entity.Board;
import com.example.jpa_test_board_csh.entity.Comment;
import com.example.jpa_test_board_csh.repository.BoardRepository;
import com.example.jpa_test_board_csh.repository.CommentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    //댓글 삭제

    //댓글 추가
    public void save(Comment comment) {
        commentRepository.save(comment);
    }


    public List<Comment> findAllByBoardId(Long boardId) {
        return commentRepository.findAllByBoardId(boardId);
    }

    public Long countByBoardId(long boardId) {
        return commentRepository.countByBoardId(boardId);
    }

    public void deleteById(long id) {
        commentRepository.deleteById(id);
    }

//    //댓글개수
//    public long count(long num) {
//        //Board의 replyCnt 를 리턴
//        return boardRepository.findById(num).get().getReplyCnt();
//    }

//    @Transactional
//    public Comment deleteByCnum(long cnum) {
//        Comment c = commentRepository.findByCnum(cnum);
//        Board b = boardRepository.findByNum(c.getBoard().getNum());
//        commentRepository.deleteByCnum(cnum);
//        return c;
//    }
}
