package com.korit.korit_gov_project_backend_mini.mapper;

import com.korit.korit_gov_project_backend_mini.dto.board.BoardRespDto;
import com.korit.korit_gov_project_backend_mini.entity.Board;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper
public interface BoardMapper {
    int addBoard(Board board);
    List<BoardRespDto> getBoardList();
    Optional<BoardRespDto> getBoardByBoardId(Integer boardId);
    List<BoardRespDto> getBoardListByKeyword(String keyword);
    int modifyBoard(Board board);
    int removeBoard(Integer boardId);
    List<BoardRespDto> getBoardListByUserId(Integer userId);

}