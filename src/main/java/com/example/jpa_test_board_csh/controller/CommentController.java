package com.example.jpa_test_board_csh.controller;

import com.example.jpa_test_board_csh.entity.Board;
import com.example.jpa_test_board_csh.entity.Comment;
import com.example.jpa_test_board_csh.entity.User;
import com.example.jpa_test_board_csh.service.CommentService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @GetMapping("/comment/{boardId}")
    @ResponseBody
    public HashMap<String, Object> list(@PathVariable Long boardId) {
        List<Comment> comments = commentService.findAllByBoardId(boardId);
        long count = commentService.countByBoardId(boardId);
        HashMap<String, Object> hm = new HashMap<>();
        hm.put("comments", comments);
        hm.put("count", count);
        return hm;
    }
    @PostMapping("/comment/{boardId}")
    @ResponseBody
    public ResponseEntity<String> insert(@PathVariable long boardId,
                                         @RequestBody Comment comment,
                                         HttpSession session) {
        //bnum , user_id, content ==> jpa_comment에서 보면
        Board b = new Board();
        b.setId(boardId);
        User user = (User) session.getAttribute("user");
        comment.setBoard(b);
        comment.setUser(user);
        commentService.save(comment);
        return new ResponseEntity<String>("ok", HttpStatus.OK);


    }
    @ResponseBody
    @DeleteMapping("/comment/{id}")
    public ResponseEntity<Long> delete(@PathVariable long id){
        commentService.deleteById(id);
        return   new ResponseEntity<>(id, HttpStatus.OK);
    }
}
