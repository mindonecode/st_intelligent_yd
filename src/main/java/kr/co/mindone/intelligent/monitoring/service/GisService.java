package kr.co.mindone.intelligent.monitoring.service;

import kr.co.mindone.intelligent.monitoring.mapper.GisMapper;
import kr.co.mindone.intelligent.monitoring.vo.GisManholeVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;


@Service
@Slf4j
@AllArgsConstructor
public class GisService {

    GisMapper gisMapper;

    public List<GisManholeVo> gisManhole() {
        return gisMapper.gisManHole();
    }

    public String inputGisInfo(@NotNull MultipartFile xlsxFile) throws IOException {

        Workbook workbook = null;

        if(xlsxFile.getOriginalFilename().endsWith(".xls")){
            workbook = new HSSFWorkbook(xlsxFile.getInputStream());
        }else if (xlsxFile.getOriginalFilename().endsWith("xlsx")){
            workbook = new XSSFWorkbook(xlsxFile.getInputStream());
        }else{
            System.out.println("workbook = " + workbook);
        }

        System.out.println("  inputGisInfo 2 ");


        Sheet sheet = workbook.getSheetAt(0);

        for (Row row : sheet) {
            Iterator<Cell> cellIterator = row.cellIterator();


            System.out.println("  inputGisInfo 3 for ");

            while (true) {
                if (!cellIterator.hasNext()) break;

                Cell cell = cellIterator.next();
                switch (cell.getCellType()) {
                    case NUMERIC:
                        System.out.print(cell.getNumericCellValue());
                        break;
                    case STRING:
                        System.out.print(cell.getStringCellValue());
                        break;
                    default:
                        System.out.println("cell.getCellType() = " + cell.getCellType());
                }
            }

        }


        return "okay";

    }

}
