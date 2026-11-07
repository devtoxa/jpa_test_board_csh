package com.example.jpa_test_board_csh.controller;

import com.example.jpa_test_board_csh.entity.Board;
import com.example.jpa_test_board_csh.entity.User;
import com.example.jpa_test_board_csh.service.BoardService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@RequiredArgsConstructor
public class BoardController {
    private final BoardService boardService;

    @GetMapping("/board")
    public String write(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "/user/login";
        }
        return "/board/board";
    }

    @DeleteMapping("/board/{id}")
    @ResponseBody
    public ResponseEntity<Long> delete(@PathVariable Long id) {
        boardService.delete(id);
        return ResponseEntity.ok().body(id);

    }
    @PutMapping("/board/{id}")
    @ResponseBody
    public ResponseEntity<Long> update(@PathVariable Long id, @RequestBody Board board){
        board.setId(id);  //board에 넘어온 값이 title, content 만 있다면
        boardService.update(board);
        return ResponseEntity.ok().body(id);
    }

    @GetMapping("/board/{id}")
    public String view(@PathVariable Long id, Model model) {
        Board b = boardService.findById(id);
        model.addAttribute("board", b);
        return "/board/view";

    }
    @GetMapping("/board/update/{id}")
    public String updateView(@PathVariable Long id, Model model) {
        Board b = boardService.findById(id);
        model.addAttribute("board", b);
        return "/board/update";

    }

    @GetMapping("/boards")
    public String list(Model model,
                       @PageableDefault(size = 5, sort = "id", direction = Sort.Direction.DESC) Pageable pageable,
                       @RequestParam(required = false, defaultValue = "title") String field,
                       @RequestParam(required = false, defaultValue = "") String word) {
        Page<Board> boards = (Page<Board>) boardService.findAll(field, word, pageable);
        long count = boardService.count(field, word);
        model.addAttribute("boards", boards);
        model.addAttribute("count", count);
        model.addAttribute("field", field);
        model.addAttribute("word", word);
        return "/board/boards";
    }

    //글추가
    @PostMapping("/board")
    @ResponseBody
    public ResponseEntity<Void> writeBoard(@RequestBody Board board, HttpSession session) {
        board.setUser((User) session.getAttribute("user"));
        boardService.save(board);
        return ResponseEntity.ok().build();
    }
}
