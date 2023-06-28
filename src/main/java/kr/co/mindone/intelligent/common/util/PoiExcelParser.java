package kr.co.mindone.intelligent.common.util;

import kr.co.mindone.intelligent.exception.exception.ExcelException;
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
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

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
	public static String convertToExcelRow(int number) {
		if (number < 0) {
			throw new IllegalArgumentException("숫자는 0 이상이어야 합니다.");
		}

		StringBuilder row = new StringBuilder();
		while (number >= 0) {
			int remainder = number % 26;
			char digit = (char) ('A' + remainder);
			row.insert(0, digit);
			number = (number / 26) - 1;
		}
		return row.toString();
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
	public List<T> getRowValues(Class<T> oClass, Sheet sheet, Map<String, Integer> cellInfo, int startNum, int endNum, Boolean notString, List<Date> expList) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
		if(sheet.getLastRowNum() < endNum){
			
			return null;
		}
		if(endNum-startNum>1000){
			return null;
		}
		List<T> list = new ArrayList<>();
//		log.debug("endNumber : "+endNum);
		rowLoop:for (int i = startNum; i < endNum; i++) {

			T o = oClass.getDeclaredConstructor().newInstance();
			Row row = sheet.getRow(i);
			for (Field field : oClass.getDeclaredFields()) {
				field.setAccessible(true);
				if (cellInfo.get(field.getName()) == null) {
					continue;
				}
				int cellNum = cellInfo.get(field.getName());
				Cell cell = row.getCell(cellNum);
				if (cell == null) {
					break rowLoop;
				}
				CellType cellType = cell.getCellType();
				if(cellType.equals(CellType.ERROR)){
//					throw new ExcelException(sheet.getSheetName() +" 시트 "+ convertToExcelRow(cellNum)+(i+1)+"에 에러가 있어 업로드가 중단됐습니다.");
					field.set(o, 0);
				}
				if (cellType.equals(CellType._NONE) || cellType.equals(CellType.BLANK)) {
//					log.debug("cellType : " + cellType);
					break rowLoop;
				}
				if(!notString){
					if(cellType.equals(CellType.STRING)){
						if(cell.getStringCellValue().equals("-")){
							field.set(o, 0);
						}else{
							throw new ExcelException(sheet.getSheetName() +" 시트 "+ convertToExcelRow(cellNum)+(i+1)+"에 문자 '"+cell.getStringCellValue()+"'가 삽입돼 업로드가 중단됐습니다.");
						}

					}
				}else{
					break;
				}
				if (cellType.equals(CellType.NUMERIC)) {
					if (field.getType().getSimpleName().equals("Date")) {
						Date date = DateUtil.getJavaCalendar(cell.getNumericCellValue()).getTime();
						field.set(o, date);
					} else {
//						if(cell.getNumericCellValue() == 0 || cell.getNumericCellValue() == 0.0){
//							Date date = DateUtil.getJavaCalendar(row.getCell(0).getNumericCellValue()).getTime();
//							expList.add(date);
//							continue rowLoop;
//						}else{
//						}
						field.set(o, cell.getNumericCellValue());
					}
				}
			}
			list.add(o);
		}
		return list;
	}
	public int insertData(Class<T> oClass, Workbook workbook, Map<String, Integer> map, int startNum, OptiServiceInterface<T> optiServiceInterface) throws InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
		int insertCnt = 0;
		for (Sheet sheet : workbook) {
//			insertCnt += insertSheetData(oClass, sheet, map, startNum, optiServiceInterface);
		}
		return insertCnt;
	}

	public List<T> insertSheetData(Class<T> oClass, Sheet sheet, Map<String, Integer> map, int startNum, List<Date> expList) throws InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
//		String sheetName = sheet.getSheetName();
//		log.debug("sheet name : " + sheetName);
		int lastNum = sheet.getLastRowNum() - 1;
		List<T> hmiMchnVos = getRowValues(oClass, sheet, map, startNum, lastNum, false, expList);
		return hmiMchnVos;
	}



}
