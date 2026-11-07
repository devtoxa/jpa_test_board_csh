package com.example.jpa_test_board_csh.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
public class Board {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @CreatedDate
    @JsonFormat(pattern = "yyyy-MM-dd", timezone="Asia/Seoul")
    private LocalDateTime regdate;
    private Long hitCount;
    private String content;
    @OneToMany(mappedBy ="board")
    @JsonIgnoreProperties("board")
    private List<Comment> comments;
    @ManyToOne
    @JoinColumn
    private User user;
    @PrePersist
    public void prePersist(){
        this.hitCount = this.hitCount == null ? 0 : this.hitCount;
    }
}
