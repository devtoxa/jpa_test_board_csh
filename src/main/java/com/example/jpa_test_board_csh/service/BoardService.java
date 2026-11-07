package com.example.jpa_test_board_csh.service;

import com.example.jpa_test_board_csh.entity.Board;
import com.example.jpa_test_board_csh.repository.BoardRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardService {
    private final BoardRepository boardRepository;

    public Board save(Board board) {
        return boardRepository.save(board);
    }

    public Page<Board> findAll(String field, String word, Pageable pageable) {
        Page<Board> boards = boardRepository.findAll(pageable);
        if (field.equals("title")) {
            boards = boardRepository.findByTitleContaining(word, pageable);
        } else if (field.equals("id")) {
            boards = boardRepository.findByContentContaining(word, pageable);
        }
        return boards;
    }

    public long count(String field, String word) {
        long count = boardRepository.count(); //검색 아님
        if (field.equals("title")) {
            count = boardRepository.cntTitleSearch(word);
        } else if (field.equals("content")) {
            count = boardRepository.cntContentSearch(word);
        }
        return count;
    }

    @Transactional
    public Board findById(Long id) {
        Board board = boardRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("not found : " + id));
        //조회수 증가
        board.setHitCount(board.getHitCount() + 1);
        return board;
    }

    public void delete(Long id) {
        boardRepository.deleteById(id);
    }

    @Transactional
    public void update(Board board) {
        //title, content  수정
        Board b = boardRepository.findById(board.getId()).get();
        b.setTitle(board.getTitle());
        b.setContent(board.getContent());
    }
}
