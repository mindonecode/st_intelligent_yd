package kr.co.mindone.intelligent.manage.service;

import kr.co.mindone.intelligent.manage.mapper.MenuMapper;
import kr.co.mindone.intelligent.manage.vo.MenuVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@Slf4j
public class MenuService {
    @Autowired
    MenuMapper menuMapper;

    public List<MenuVo> getMenuList() { return menuMapper.getMenuList(); }

    public List<MenuVo> getProgmList(String menu_cd) { return menuMapper.getProgmList(menu_cd); }

    public void setMenuList(MenuVo menuVo) {
        menuMapper.setMenuList(menuVo);
    }

    public void updateMenuList(MenuVo menuVo) {
        menuMapper.updateMenuList(menuVo);
    }

    public void setProgmList(MenuVo menuVo) {
        menuMapper.setProgmList(menuVo);
    }

    public int deleteMenuList(MenuVo menuVo) {
        return menuMapper.deleteMenuList(menuVo);
    }

    public int deleteProgmList(MenuVo menuVo) {
        return menuMapper.deleteProgmList(menuVo);
    }
}
