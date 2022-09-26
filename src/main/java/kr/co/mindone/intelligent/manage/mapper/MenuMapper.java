package kr.co.mindone.intelligent.manage.mapper;

import kr.co.mindone.intelligent.manage.vo.MenuVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
@Mapper
public interface MenuMapper {
    List<MenuVo> getMenuList();
    List<MenuVo> getProgmList(String menu_cd);
    void setMenuList(MenuVo menuVO);
    void updateMenuList(MenuVo menuVO);
    void setProgmList(MenuVo menuVO);
    int deleteMenuList(MenuVo menuVO);
    int deleteProgmList(MenuVo menuVO);
}
