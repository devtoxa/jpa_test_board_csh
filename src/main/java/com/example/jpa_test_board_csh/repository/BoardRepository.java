package com.example.jpa_test_board_csh.repository;


import com.example.jpa_test_board_csh.entity.Board;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface BoardRepository extends JpaRepository<Board, Long> {
    Page<Board> findByTitleContaining(String word, Pageable pageable);

    Page<Board> findByContentContaining(String word, Pageable pageable);

    @Query(value = "select count(*) from board where title like concat('%', :word,'%')", nativeQuery = true)
    long cntTitleSearch(@Param("word") String word);

    @Query(value = "select count(*) from board where content like concat('%',:word,'%')", nativeQuery = true)
    long cntContentSearch(@Param("word") String word);


}
