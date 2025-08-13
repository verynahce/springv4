package com.metacoding.spirngv1.Controller;

import com.metacoding.spirngv1.DTO.ReplyRequestDTO;
import com.metacoding.spirngv1.domain.board.Board;
import com.metacoding.spirngv1.domain.reply.ReplyService;
import com.metacoding.spirngv1.domain.user.User;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@RequiredArgsConstructor
@Controller
public class ReplyController {

    private final HttpSession session;
    private final ReplyService replyService;

    @PostMapping("/reply/save")
    public String save(ReplyRequestDTO reqDTO) {
        //1.id 확인 인증
        User sessionUser = (User)session.getAttribute("sessionUser");
        if(sessionUser == null){ throw new RuntimeException("로그인페이지로 가세요");}
        System.out.println("sessionUser"+ sessionUser);

        replyService.댓글쓰기(reqDTO,sessionUser);
        return "redirect:/board/" + reqDTO.getBoardId();

    }
    @PostMapping("/reply/{id}/delete")
    public String delete(@PathVariable("id") Integer replyId){

        //id 확인
        User sessionUser = (User) session.getAttribute("sessionUser");;
        if(sessionUser == null){ throw new RuntimeException("로그인페이지로 가세요");}
        System.out.println("sessionUser"+ sessionUser);


        Integer boardId = replyService.댓글삭제(replyId,sessionUser);
        System.out.println("삭제 id 값" + replyId);
        return "redirect:/board/" + boardId;

    }

}
