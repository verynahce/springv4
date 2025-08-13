package com.metacoding.spirngv1.domain.reply;

import com.metacoding.spirngv1.DTO.ReplyRequestDTO;
import com.metacoding.spirngv1.domain.board.Board;
import com.metacoding.spirngv1.domain.board.BoardJpaRepository;
import com.metacoding.spirngv1.domain.user.User;
import com.metacoding.spirngv1.domain.user.UserJpaRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class ReplyService {

    private final  UserJpaRepository userJpaRepository;
    private final ReplyJpaRepository replyJpaRepository;
    private final BoardJpaRepository boardJpaRepository;

    @Transactional
    public void 댓글쓰기(ReplyRequestDTO reqDTO,User user){
        // 1.영속화해서 넣는게 기본

        Board board = boardJpaRepository.findById(reqDTO.getBoardId());

        if(board==null){ throw new RuntimeException("없음");}
        Reply reply = Reply.builder()
                .comment(reqDTO.getComment())
                .user(user)
                .board(Board.builder().id(reqDTO.getBoardId()).build())
                .build();

    replyJpaRepository.save(reply);
    }

    @Transactional
    public Integer 댓글삭제(Integer id, User sessionUser) {

        //권한 여부
        Reply reply = replyJpaRepository.findByUserId(sessionUser.getId(),id)
                .orElseThrow(() -> new RuntimeException("댓글이 없습니다."));
        if (!reply.getUser().getId().equals(sessionUser.getId())) {
            throw new RuntimeException("권한이 없습니다");
        }
        int boardId = reply.getBoard().getId();

        //삭제
        replyJpaRepository.delete(id);
        return boardId;
    }
}
