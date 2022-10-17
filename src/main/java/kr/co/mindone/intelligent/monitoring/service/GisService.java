package kr.co.mindone.intelligent.monitoring.service;

import kr.co.mindone.intelligent.monitoring.mapper.GisMapper;
import kr.co.mindone.intelligent.monitoring.vo.*;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;


@Service
@Slf4j
@AllArgsConstructor
public class GisService {

    GisMapper gisMapper;

    public List<GisManholeVo> gisManhole() {  return gisMapper.getGisManHole();  }
    public List<GisPipeVo> gisPipe() {
        return gisMapper.getGisPipe();
    }
    public List<GisCustomerVo> gisCustomer() {
        return gisMapper.getGisCustomer();
    }

    public String inputGisInfo(MultipartFile xlsxFile) throws IOException {
        List<HashMap<String, Object>> list = xlsxFileToObject(xlsxFile);
        System.out.println(list.size());

        return "";
    }

    public List<Map<String, Object>> inputGisChartInfo(GisChartRequestVo gisChartRequestVo) throws IOException {
        return gisMapper.inputGisChartInfo(gisChartRequestVo);
    }

    public List<Map<String, Object>> GisAddrList(GisAddrListVo gisAddrListVo) throws IOException {
        return gisMapper.GisAddrList(gisAddrListVo);
    }

    private List<HashMap<String,Object>> xlsxFileToObject(@NotNull MultipartFile xlsxFile) throws IOException {

        ArrayList<String> titleArrList;
        List<HashMap<String,Object>> rowDataList = new ArrayList<>();
        Workbook workbook = null;
        HashMap<String,Object> cellDatasMap;

        if (xlsxFile.getOriginalFilename() != null && xlsxFile.getOriginalFilename().endsWith(".xls")) {
            workbook = new HSSFWorkbook(xlsxFile.getInputStream());
        } else if (xlsxFile.getOriginalFilename() != null && xlsxFile.getOriginalFilename().endsWith("xlsx")) {
            workbook = new XSSFWorkbook(xlsxFile.getInputStream());
        } else {
            System.out.println("workbook = " + workbook);
            return rowDataList;
        }
        //첫번째 sheet를 선택
        //Sheet sheet = workbook.getSheetAt(0);

        String sheetName;
        for (Sheet sheet : workbook) {

            sheetName = sheet.getSheetName();
            System.out.println("sheetName = " + sheetName);
            titleArrList = new ArrayList<>();

            for (Row row : sheet) {
                if(row .getRowNum() == 0){  // row index가 0 : title을 의미
                    Iterator<Cell> cellIterator = row.cellIterator();
                    while (cellIterator.hasNext()) {
                        Cell cell = cellIterator.next();
                        if (cell.getCellType() == CellType.STRING) {
                            titleArrList.add(cell.getStringCellValue());
                        }
                    }
                }
                else{     // row index가 1이상
                    //초기화
                    cellDatasMap = new HashMap<>();
                    for (int i = 0; i < titleArrList.size(); i++) {
                        Cell cell = row.getCell(i);
                        if (cell == null) {
                            cellDatasMap.put(titleArrList.get(i), "");
                        } else {
                            switch (cell.getCellType()) {
                                case STRING:  cellDatasMap.put(titleArrList.get(i), cell.getStringCellValue());  break;
                                case NUMERIC: cellDatasMap.put(titleArrList.get(i), cell.getNumericCellValue()); break;
                                case BLANK:   cellDatasMap.put(titleArrList.get(i), "");                         break;
                                default:      System.out.println("cell.getCellType() = " + cell.getCellType());  break;
                            }
                        }
                    }
                    rowDataList.add(cellDatasMap);
                }

                if(rowDataList.size() == 1000)
                {
                    insertDataList(rowDataList, sheetName);
                    rowDataList = new ArrayList<>();
                }
            } //end row for

            if(rowDataList.size() > 0)
            {
                insertDataList(rowDataList, sheetName);
                rowDataList = new ArrayList<>();
            }
        }  // end sheet for

        //row 별로 진행
        return rowDataList;
    }

    private void insertDataList(List<HashMap<String, Object>> rowDataList, String sheetName) {
        switch (sheetName) {
            case "맨홀":       gisMapper.inputGisManholeInfo(rowDataList);        break;
            case "관로":       gisMapper.inputGisPipeInfo(rowDataList);           break;
            case "수용가":     gisMapper.inputGisCustomerInfo(rowDataList);       break;
            case "II분석결과":                                                     break;
        }
    }

}

