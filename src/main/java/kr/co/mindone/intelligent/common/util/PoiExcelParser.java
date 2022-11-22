package kr.co.mindone.intelligent.common.util;

import kr.co.mindone.intelligent.optimization.service.OptiServiceInterface;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.*;

@Component
@Slf4j
public class PoiExcelParser<T> {
	public Workbook getWorkBook(MultipartFile xlsxFile) throws IOException {
		Workbook workbook;
		if (xlsxFile!=null&&xlsxFile.getOriginalFilename()!=null&&xlsxFile.getOriginalFilename().endsWith(".xls")) {
			workbook =  new HSSFWorkbook(xlsxFile.getInputStream());
		} else if (xlsxFile != null && xlsxFile.getOriginalFilename()!=null&& xlsxFile.getOriginalFilename().endsWith("xlsx")) {
			workbook =  new XSSFWorkbook(xlsxFile.getInputStream());
		} else {
			return null;
		}
		return workbook;
	}

	/**
	 * <PRE>
	 * work book을 입력해서 List&lt;T&gt;에 입혀주는 함수
	 * </PRE>
	 * @param oClass 데이터 구조를 가져올 클래스
	 * @param sheet sheet
	 * @param cellInfo 클래스의 변수명과 cell 번호를 연동시켜주는 map
	 * @param startNum 시작 row 번호
	 * @param endNum 끝 row 번호 (1000개 이상의 row를 가져갈 수 없음.
	 * @return <Pre>List&lt;oClass&gt; 데이터 1000개만 반환.</Pre>
	 * @throws NoSuchMethodException 리플랙션에 따른 함수 exception
	 * @throws InvocationTargetException 리플랙션에 따른 invoke exception
	 * @throws InstantiationException 리플랙션에 따른 instance exception
	 * @throws IllegalAccessException 리플랙션에 따른 문법 exception
	 */
	public List<T> getRowValues(Class<T> oClass, Sheet sheet, HashMap<String, Integer> cellInfo, int startNum, int endNum) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
		if(sheet.getLastRowNum() < endNum){
			return null;
		}
		if(endNum-startNum>1000){
			return null;
		}
		List<T> list = new ArrayList<>();
		log.debug("endNumber : "+endNum);
		rowLoop:for (int i = startNum; i < endNum; i++) {
			log.debug("endNumber : "+i);
			T o = oClass.getDeclaredConstructor().newInstance();
			Row row = sheet.getRow(i);
			for (Field field : oClass.getDeclaredFields()) {
				field.setAccessible(true);
				if (cellInfo.get(field.getName()) == null) {
					log.debug("field.getName() null : " + field.getName());
					continue;
				} else {
					log.debug("field.getName() : " + field.getName());
				}
				int cellNum = cellInfo.get(field.getName());
				Cell cell = row.getCell(cellNum);
				if (cell == null) {
					break rowLoop;
				}
				CellType cellType = cell.getCellType();
				if (cellType.equals(CellType._NONE) || cellType.equals(CellType.BLANK) || cellType.equals(CellType.ERROR)) {
					log.debug("cellType : " + cellType);
					break rowLoop;
				}
				if (cellType.equals(CellType.NUMERIC)) {
					if (field.getType().getSimpleName().equals("Date")) {
						Date date = DateUtil.getJavaCalendar(cell.getNumericCellValue()).getTime();
						field.set(o, date);
					} else {
						field.set(o, cell.getNumericCellValue());
					}
				}else if(cellType.equals(CellType.STRING)){
					field.set(o, cell.getStringCellValue());
				}else {
					break;
				}
			}
			list.add(o);
		}
		return list;
	}

    public int insertData(Class<T> oClass, Workbook workbook, HashMap<String, Integer> map, int startNum, OptiServiceInterface<T> optiServiceInterface) throws InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        int insertCnt = 0;
        for (Sheet sheet : workbook) {
            String sheetName = sheet.getSheetName();
            log.debug("sheet name : " + sheet.getSheetName());
            int lastNum = sheet.getLastRowNum() - 1;
            for (int i = startNum; i < lastNum; i += 1000) {
                int endNum = i + 1000;
                if (lastNum < endNum) endNum = lastNum;
                List<T> hmiMchnVos = getRowValues(oClass, sheet, map, i, endNum);
                insertCnt += optiServiceInterface.callBackInsert(hmiMchnVos, sheetName);
                log.debug("insertCnt : " + insertCnt);
            }
        }
        return insertCnt;
    }


    public int insertSheetData(Class<T> oClass, Sheet sheet, HashMap<String, Integer> map, int startNum, OptiServiceInterface<T> optiServiceInterface) throws InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        int insertCnt = 0;
        String sheetName = sheet.getSheetName();
        log.debug("sheet name : " + sheet.getSheetName());
        int lastNum = sheet.getLastRowNum() - 1;
        for (int i = startNum; i < lastNum; i += 1000) {
            int endNum = i + 1000;
            if (lastNum < endNum) endNum = lastNum;
            List<T> hmiMchnVos = getRowValues(oClass, sheet, map, i, endNum);
            insertCnt += optiServiceInterface.callBackInsert(hmiMchnVos, sheetName);
            log.debug("insertCnt : " + insertCnt);
        }
        return insertCnt;
    }



}
