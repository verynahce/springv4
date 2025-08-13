package com.metacoding.spirngv1.DTO;

import com.metacoding.spirngv1.domain.board.Board;
import com.metacoding.spirngv1.domain.reply.Reply;
import com.metacoding.spirngv1.domain.user.User;
import lombok.Data;

@Data
public class ReplyRequestDTO {


    private int boardId;
    private String comment;






}
