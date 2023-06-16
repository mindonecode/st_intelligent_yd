package kr.co.mindone.intelligent.monitoring.service;

import com.google.gson.Gson;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import kr.co.mindone.intelligent.common.base.BaseService;
import kr.co.mindone.intelligent.common.util.PoiExcelParser;
import kr.co.mindone.intelligent.exception.exception.ExcelException;
import kr.co.mindone.intelligent.exception.exception.ExcelParsingException;
import kr.co.mindone.intelligent.monitoring.mapper.GisMapper;
import kr.co.mindone.intelligent.monitoring.vo.*;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jetbrains.annotations.NotNull;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.util.*;

import static java.lang.Float.parseFloat;
import static kr.co.mindone.intelligent.common.util.PoiExcelParser.convertToExcelRow;
import static org.apache.poi.ss.usermodel.CellType.NUMERIC;

@Service
@Slf4j
@AllArgsConstructor
public class GisService extends BaseService {

    GisMapper gisMapper;

    @SuppressFBWarnings("MS_CANNOT_BE_FINAL")
    public static boolean gisUploadingFlag = false;
    @SuppressFBWarnings("MS_CANNOT_BE_FINAL")
    public static int gisUploadingPercent = 0;
    @SuppressFBWarnings({"MS_CANNOT_BE_FINAL", "MS_PKGPROTECT"})
    public static String gisUploadingErrString;
    @SuppressFBWarnings({"MS_CANNOT_BE_FINAL", "MS_PKGPROTECT"})
    public static int gisUploadingNumberCases = 0;


    public List<GisManholeVo> gisManhole() {
        return gisMapper.getGisManHole();
    }
    public List<Map<String, Object>> getMahnArea(String manhId) {
        return gisMapper.getMahnUpper(manhId);
    }

    public List<GisPipeVo> gisPipe() {
        return gisMapper.getGisPipe();
    }

    public List<Map<String, Object>> getPrcsDvsn() {
        return gisMapper.getPrcsDvsn();
    }

    @SuppressFBWarnings("ST_WRITE_TO_STATIC_FROM_INSTANCE_METHOD")
    public Map<String, Object> gisUploadState() {
        HashMap<String, Object> uploadSateMap = new HashMap<String, Object>();
        uploadSateMap.put("flag", gisUploadingFlag);
        uploadSateMap.put("percent", gisUploadingPercent);
        uploadSateMap.put("errString", gisUploadingErrString);
        uploadSateMap.put("numberCases", gisUploadingNumberCases);
        if (gisUploadingPercent < 0) {
            gisUploadingPercent = 0;
        }
        return uploadSateMap;
    }

    public List<GisCustomerVo> gisCustomer() {
        return gisMapper.getGisCustomer();
    }

    public int inputGisInfo(MultipartFile xlsxFile) throws IOException, ExcelParsingException, ExcelException {
        return xlsxFileToObject(xlsxFile);
    }

    @SuppressFBWarnings({"ST_WRITE_TO_STATIC_FROM_INSTANCE_METHOD", "ST_WRITE_TO_STATIC_FROM_INSTANCE_METHOD"})
    @Async
    public String inputGisUsedInfo(Workbook workbook) {
        try {
            if (gisUploadingFlag == false) {

                gisUploadingFlag = true;
                gisUploadingNumberCases = 0;
                // 1. 엑셀 > .inp 작업
                xlsxFileToObjectForGisUsed(workbook);
                // 2. inp > 프로그램 > rpt 작업
                runWindowCmdProcess();
                // 3. .rpt > text 추출 작업 (배열)
                applyDBFromResultText();

                gisUploadingFlag = false;
            }
        }catch (ExcelException ex){
            gisUploadingFlag = false;
            gisUploadingErrString = ex.msg;
            gisUploadingPercent = -30;
        }
        catch (IllegalStateException le) {
//            le.printStackTrace();
            gisUploadingFlag = false;
            gisUploadingPercent = -20;
        } catch (Exception e) {
//            e.printStackTrace();
            gisUploadingFlag = false;
            gisUploadingPercent = -90;
        }
        return "";
    }

    private void runWindowCmdProcess() throws IOException, InterruptedException {
        ProcessBuilder builder = new ProcessBuilder("cmd.exe", "/c", "cd \"C:\\giscmd\" && runswmm.exe yd.inp yd.rpt");
        builder.redirectErrorStream(true);
        Process process = null;
        BufferedReader reader = null;
        try {
            process = builder.start();
            reader = new BufferedReader(new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8));
//        String line;

            gisUploadingPercent = 40;

//        int rc = 0;
//        rc =
            process.waitFor();

            gisUploadingPercent = 60;
        }finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.out.println("readerNotClose!!");
                }
            }
            if (process != null) {
                process.destroy();
            }
        }
    }

    @SuppressFBWarnings("ST_WRITE_TO_STATIC_FROM_INSTANCE_METHOD")
    private void applyDBFromResultText() throws IOException {
        String reportFilePath = "yd.rpt";
        gisUploadingPercent = 85;
        BufferedReader bufferedReader = null;
        try {
            bufferedReader = new BufferedReader(new FileReader(PATH+reportFilePath, StandardCharsets.UTF_8));
            String fileLineText;

            List<Map<String, Object>> resultDataList = new ArrayList<>();
            Map<String, Object> datasMap;

            boolean firstLinkCase = true;

            while ((fileLineText = bufferedReader.readLine()) != null) {

                datasMap = new HashMap<>();
                if (fileLineText.contains("<<< Node")) {    //manhole
//                System.out.println("fileLineText = " + fileLineText);
                    getFileDataList(bufferedReader, fileLineText, resultDataList, datasMap, 5);
                } else if (fileLineText.contains("<<< Link")) { //pipe
//                System.out.println("fileLineText = " + fileLineText);
                    if (firstLinkCase == true) {
                        firstLinkCase = false;
                        gisUploadingNumberCases += resultDataList.size();
                        gisMapper.inputGisCmdResultManholeInfo(resultDataList);  //멘홀 DB insert 진행
                        resultDataList = new ArrayList<>();      //초기화
                    }
                    getFileDataList(bufferedReader, fileLineText, resultDataList, datasMap, 3);
                }
            }

            if (resultDataList.size() != 0) {
                // 4. 배열/객체 DB insert/update 작업
                //관로 DB insert 진행
                gisUploadingNumberCases += resultDataList.size();
                gisMapper.inputGisCmdResultPipeInfo(resultDataList);
            }

        }catch (IOException e){
            System.out.println(e);
        }finally {
            if(bufferedReader != null){
                try {
                    bufferedReader.close();
                }catch (IOException e){
                    System.out.println(e);
                }
            }
            gisUploadingPercent = 100;
        }



    }

    private static void getFileDataList(BufferedReader bufferedReader, String fileLineText, List<Map<String, Object>> resultDataList, Map<String, Object> datasMap, int selectDataIndex) throws IOException {
        //Id 추출
        String[] IdParts = fileLineText.split(" ");
        datasMap.put("id", IdParts[4]);

        bufferedReader.readLine();
        bufferedReader.readLine();
        bufferedReader.readLine();
        bufferedReader.readLine();

        for (int i = 0; i < 24; i++) {
            // 결과 Data
            fileLineText = bufferedReader.readLine();
            if (fileLineText != null) {
                if (fileLineText.trim().length() == 0) break;

                String[] DataParts = fileLineText.split("\\s+");

                datasMap.put("update_time", DataParts[1].substring(6, 10) + "-" + DataParts[1].substring(0, 2)); // 01/01/2021 01:00:00
                datasMap.put("hour" + (i + 1), (parseFloat(DataParts[selectDataIndex]) * 3.6));
            }
        }
        datasMap.put("flag", "opt");
        resultDataList.add(datasMap);
    }


    public List<Map<String, Object>> inputGisChartInfo(GisChartRequestVo gisChartRequestVo) throws IOException {
        return gisMapper.inputGisChartInfo(gisChartRequestVo);
    }

    public List<Map<String, Object>> gisAddrList(GisAddrListVo gisAddrListVo) throws IOException {
        return gisMapper.gisAddrList(gisAddrListVo);
    }
    public List<Map<String, Object>> getInflowMonth(String startDate, String endDate) throws IOException {
        HashMap<String, Object> map = new HashMap<>();
        map.put("startDate", startDate);
        map.put("endDate", endDate);
        return gisMapper.getInflowMonth(map);
    }
    public Map<String, Object> getPplineData(String month) throws IOException {
        return gisMapper.getPplineData(month);
    }
    public List<Map<String, Object>> getPplineCurData(String month) throws IOException {
        return gisMapper.getPplineCurData(month);
    }

    private int xlsxFileToObject(@NotNull MultipartFile xlsxFile) throws IOException, ExcelParsingException, ExcelException {
        int returnSize = 0;
        ArrayList<String> titleArrList;
        List<HashMap<String, Object>> rowDataList = new ArrayList<>();
        Workbook workbook = null;
        HashMap<String, Object> cellDatasMap;
        ArrayList<String> numericValColumns = new ArrayList<>();
        numericValColumns.add("X");
        numericValColumns.add("Y");
        numericValColumns.add("INVERTELEV");
        numericValColumns.add("RIMELEV");
        numericValColumns.add("DEPTH");
        numericValColumns.add("LENGTH");
        numericValColumns.add("GEOM");
        numericValColumns.add("SLOPE");
//        numericValColumns.add("DMND_NO");
        numericValColumns.add("X_coord");
        numericValColumns.add("Y_coord");
        ArrayList<String> stringValColumns = new ArrayList<>();
        stringValColumns.add("NAME");
        stringValColumns.add("INLETNODE");
        stringValColumns.add("DMND_NO");
        stringValColumns.add("OUTLETNODE");
        stringValColumns.add("XSECTION");
        stringValColumns.add("DMND_ADDR");
        stringValColumns.add("MANH_NM");
        stringValColumns.add("처리분구명");

        if (xlsxFile.getOriginalFilename() != null && xlsxFile.getOriginalFilename().endsWith(".xls")) {
            workbook = new HSSFWorkbook(xlsxFile.getInputStream());
        } else if (xlsxFile.getOriginalFilename() != null && xlsxFile.getOriginalFilename().endsWith("xlsx")) {
            workbook = new XSSFWorkbook(xlsxFile.getInputStream());
        } else {
            return rowDataList.size();
        }
        //첫번째 sheet를 선택
        //Sheet sheet = workbook.getSheetAt(0);

        String sheetName;
        boolean isMh = false, isPipe = false, isCustomer = false;

        for (Sheet sheet : workbook) {

            sheetName = sheet.getSheetName();
            if(sheetName.equals("II분석결과"))
                break;
            titleArrList = new ArrayList<>();
            //나올 수 있는 경우의 수는 string, numeric, black 이 3가지
            //각 타이틀 별로 미리 지정해 알맞은 type을 지정
            //별개의 type일 경우 exception을 발동(해당 셀 위치 통보)
            //마지막 row에 이상한 문자가 있을 시가 문제 됨
            //update가 현재 제대로 이뤄지지 않고 있음(기준정보)
            for (Row row : sheet) {
                int rowVal = row.getRowNum() + 1;
                if (row.getRowNum() == 0) {  // row index가 0 : title을 의미
                    Iterator<Cell> cellIterator = row.cellIterator();
                    while (cellIterator.hasNext()) {
                        Cell cell = cellIterator.next();
                        if (cell.getCellType() == CellType.STRING) {
                            titleArrList.add(cell.getStringCellValue());
                        }
                    }
                } else {     // row index가 1이상
                    //초기화
                    cellDatasMap = new HashMap<>();
                    for (int i = 0; i < titleArrList.size(); i++) {
                        Cell cell = row.getCell(i);
                        if (cell == null) {
                            cellDatasMap.put(titleArrList.get(i), "");
//                            throw new ExcelException("'" + sheet.getSheetName() + "'시트 " + convertToExcelRow(i)+(rowVal)+"에 Null이 삽입돼 업로드가 중단됐습니다.");
                        } else {
                            switch (cell.getCellType()) {
                                case STRING:
                                    for(String column : numericValColumns){
                                        if(column.equals(titleArrList.get(i))){
                                            throw new ExcelException("'"+ sheet.getSheetName() + "'시트 " + convertToExcelRow(i)+(rowVal) + "에 '" +cell.getStringCellValue()+"'가 삽입돼 업로드가 중단됐습니다.");
                                        }
                                    }
                                    cellDatasMap.put(titleArrList.get(i), cell.getStringCellValue());
                                    break;
                                case NUMERIC:
                                    for(String column : stringValColumns){
                                        if(column.equals(titleArrList.get(i))){
                                            throw new ExcelException("'" + sheet.getSheetName() + "'시트 " + convertToExcelRow(i)+(rowVal) + "에 '" +cell.getNumericCellValue()+"'가 삽입돼 업로드가 중단됐습니다.");
                                        }
                                    }
                                    cellDatasMap.put(titleArrList.get(i), cell.getNumericCellValue());
                                    break;
                                case BLANK:
//                                    cellDatasMap.put(titleArrList.get(i), "");
                                    throw new ExcelException("'" + sheet.getSheetName() + "'시트 " + convertToExcelRow(i)+(rowVal)+"에 공백이 삽입돼 업로드가 중단됐습니다.");
                                default:
                                    break;
                            }
                        }
                    }
                    rowDataList.add(cellDatasMap);
                }

                if (rowDataList.size() == 1000) {
                    switch (sheetName) {
                        case "맨홀":
                            gisMapper.inputGisManholeInfo(rowDataList);
                            isMh = true;
                            break;
                        case "관로":
                            gisMapper.inputGisPipeInfo(rowDataList);
                            isPipe = true;
                            break;
                        case "수용가":
                            gisMapper.inputGisCustomerInfo(rowDataList);
                            isCustomer = true;
                            break;
                        case "II분석결과":
                            break;
                    }
                    returnSize += rowDataList.size();
                    rowDataList = new ArrayList<>();
                }
            } //end row for

            if (rowDataList.size() > 0) {
                switch (sheetName) {
                    case "맨홀":
                        gisMapper.inputGisManholeInfo(rowDataList);
                        isMh = true;
                        break;
                    case "관로":
                        gisMapper.inputGisPipeInfo(rowDataList);
                        isPipe = true;
                        break;
                    case "수용가":
                        gisMapper.inputGisCustomerInfo(rowDataList);
                        isCustomer = true;
                        break;
                    case "II분석결과":
                        break;
                }
                returnSize += rowDataList.size();
                rowDataList = new ArrayList<>();
            }



        }  // end sheet for
        if (!isMh || !isPipe || !isCustomer) {
            throw new ExcelParsingException();
        }
        //row 별로 진행
        return returnSize;
    }

    @SuppressFBWarnings("ST_WRITE_TO_STATIC_FROM_INSTANCE_METHOD")
    private void xlsxFileToObjectForGisUsed(@NotNull Workbook workbook) throws IOException, ExcelException {

        gisUploadingPercent = 0;

        ArrayList<String> titleArrList;
        List<Map<String, Object>> returnResult = new ArrayList<>();
        List<HashMap<String, Object>> rowDataList = new ArrayList<>();
        HashMap<String, Object> cellDatasMap = new HashMap<>();
//        Workbook workbook = null;
        double dirtyWaterTurnRate = 0;
        int dayOfMonth = 0;
        String usedMonth = "";
        String usedYear = "";
        Calendar calendar = Calendar.getInstance();

        List<Map<String, String>> customerIdList = gisMapper.getGisCustomerIdList();


        //첫번째 sheet를 선택
        //Sheet sheet = workbook.getSheetAt(0);

        for (Sheet sheet : workbook) {

            String columnName = "";
            int lastRow = sheet.getLastRowNum();
            titleArrList = new ArrayList<>();
            titleArrList.add("dmnd_no");
            titleArrList.add("month_value");
            rowFor : for (Row row : sheet) {
                int blankCnt = 0;
                int rowVal = row.getRowNum()+1;
                if (row.getRowNum() == 0) {
                    Cell dirthRateCell = row.getCell(4);
                    if(dirthRateCell.getCellType() != NUMERIC){
                        throw new ExcelException("'" + sheet.getSheetName() + "'시트 " + convertToExcelRow(4)+(rowVal)+"에 숫자가 아닌 값이 삽입됐습니다.");
                    }else{
                        dirtyWaterTurnRate = row.getCell(4).getNumericCellValue();
                    }

                    Cell dateCell = row.getCell(6);


                    if(dateCell.getCellType() != NUMERIC){
                        throw new ExcelException("'" + sheet.getSheetName() + "'시트 " + convertToExcelRow(6)+(rowVal)+"에 날짜형식이 아닌 값이 삽입됐습니다.");
                    }else{
                        calendar.setTime(row.getCell(6).getDateCellValue());
                    }

                    usedYear = String.valueOf(calendar.get(Calendar.YEAR));
                    usedMonth = String.valueOf(calendar.get(Calendar.MONTH) + 1);
                    dayOfMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);

//                    if (usedMonth.length() == 1) {
//                        usedMonth = "0" + usedMonth;
//                    }

                    columnName = "wtr_usg_mm_" + usedMonth;
                }
                else{     // row index가 1이상
                    //초기화
                    cellDatasMap = new HashMap<>();
                    cellDatasMap.put("update_time", usedYear);
                    boolean existFlag = false;

                    for (int i = 0; i < 2; i++) {
                        Cell cell = row.getCell(i);

                        if (cell == null) {
                            cellDatasMap.put(titleArrList.get(i), "");
                        } else {
                            switch (cell.getCellType()) {
                                case STRING:
                                    if(titleArrList.get(i).equals("month_value")){
                                        throw new ExcelException("'" + sheet.getSheetName() + "'시트 " + convertToExcelRow(i)+(rowVal)+"에 문자열 타입 '"+ cell.getStringCellValue() +"'가 삽입돼 업로드가 중단됐습니다.");
                                    }else{
                                        cellDatasMap.put(titleArrList.get(i), cell.getStringCellValue());
                                    }
                                    break;
                                case NUMERIC:
                                    if(titleArrList.get(i).equals("dmnd_no")){
                                        throw new ExcelException("'" + sheet.getSheetName() + "'시트 " + convertToExcelRow(i)+(rowVal)+"에 숫자 타입 '"+ cell.getNumericCellValue() +"'가 삽입돼 업로드가 중단됐습니다.");
                                    }else{
                                        cellDatasMap.put(titleArrList.get(i), cell.getNumericCellValue());
                                    }
                                    break;
                                case BLANK:
                                    if(row.getRowNum() < lastRow){
                                        if(sheet.getRow(row.getRowNum()+1).getCell(i)!=null){
                                            break rowFor;
                                        }else if(row.getCell(0)==null&&row.getCell(1)==null){
//                                            break rowFor;
                                            throw new ExcelException("'" + sheet.getSheetName() + "'시트 " + convertToExcelRow(i)+(rowVal)+"에 공백이 삽입돼 업로드가 중단됐습니다.");
                                        }else{
                                            throw new ExcelException("'" + sheet.getSheetName() + "'시트 " + convertToExcelRow(i)+(rowVal)+"에 공백이 삽입돼 업로드가 중단됐습니다.");
                                        }
                                    }else{
//                                    cellDatasMap.put(titleArrList.get(i), "");
                                        throw new ExcelException("'" + sheet.getSheetName() + "'시트 " + convertToExcelRow(i)+(rowVal)+"에 공백이 삽입돼 업로드가 중단됐습니다.");
                                    }

                                default:
                                    break;
                            }

                            if (i == 0) {   //수용가 번호 존재하는지 확인
                                String dmndNo = String.valueOf(cellDatasMap.get(titleArrList.get(0)));

                                for (Map<String, String> customerId : customerIdList) {
                                    if (dmndNo.equals(customerId.get("dmnd_no"))) {
                                        existFlag = true;
                                        break;
                                    }
                                }
                            }
                        }
                    }

                    if (existFlag) {
                        rowDataList.add(cellDatasMap);
                    }
                }

            } //end row for

            gisUploadingPercent = 10;

            if (rowDataList.size() > 0) {
                returnResult = gisMapper.inputGisCmdResultCustomerInfo(rowDataList, columnName);
                gisUploadingNumberCases += rowDataList.size();
            }
        }  // end sheet for


        gisUploadingPercent = 20;
        modifyTextFIleForGis(returnResult, dirtyWaterTurnRate, dayOfMonth, usedMonth, usedYear);
    }

    private void modifyTextFIleForGis(List<Map<String, Object>> returnResult, double dirtyWaterTurnRate, int dayOfMonth, String usedMonth, String usedYear) throws IOException {
        String inputFilePath = "yd_temp.inp";
        String outputFilePath = "yd.inp";
        BufferedReader br = null;
        BufferedWriter bw = null;


        try {
            br = new BufferedReader(new FileReader(PATH+inputFilePath, StandardCharsets.UTF_8));
            bw = new BufferedWriter(new FileWriter(PATH+outputFilePath, StandardCharsets.UTF_8, false));
            String fileLineText;
            boolean skipFlag = false;

            while ((fileLineText = br.readLine()) != null) {

                if (fileLineText.startsWith("START_DATE")) {
                    bw.write(String.format("START_DATE          \t%s/01/%s%n", usedMonth, usedYear));
                } else if (fileLineText.startsWith("REPORT_START_DATE")) {
                    bw.write(String.format("REPORT_START_DATE   \t%s/01/%s%n", usedMonth, usedYear));
                } else if (fileLineText.startsWith("END_DATE")) {
                    bw.write(String.format("END_DATE            \t%s/02/%s%n", usedMonth, usedYear));
                } else if (fileLineText.contains("[DWF]")) {    //manhole

                    bw.write(fileLineText + "\n");
                    bw.write(";;Node          \tConstituent     \tBaseline  \tPatterns  \n");
                    bw.write(";;--------------\t----------------\t----------\t----------\n");

                    StringBuilder makedText = new StringBuilder();
                    String tempString = "";

                    //수식 : (멘홀 물사용량 * 오수전환률) / (일수 * 86.4) = baseline 값
                    for (Map<String, Object> stringObjectMap : returnResult) {
                        DecimalFormat df = new DecimalFormat("#.#########");
                        double sum = Double.parseDouble(String.valueOf(stringObjectMap.get("sum")));
                        double calculateResult = (sum * dirtyWaterTurnRate) / (dayOfMonth * 86.4);
                        tempString = (stringObjectMap.get("manh_id")) + "\tFLOW\t\t\t\t" + df.format(calculateResult) + "\tYD_hrly\n";
                        makedText.append(tempString);
                    }

                    bw.write(makedText.toString());
                    bw.newLine();
                    bw.flush();
                    skipFlag = true;

                } else {
                    if (skipFlag == true) {
                        if (fileLineText.contains("[CURVES]")) {
                            skipFlag = false;
                            bw.write(fileLineText + "\n");
                        }
                    } else {
                        bw.write(fileLineText + "\n");
                        bw.flush();
                    }
                }
            }
        }catch (IOException e){
            System.out.println(e);
        }finally {
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    System.out.println(e);
                }
            }
            if (bw != null) {
                try {
                    bw.close();
                } catch (IOException e) {
                    System.out.println(e);
                }
            }
        }
    }

    public Map<String, Object> getMahnRcptr(List<String> manhs){
        return gisMapper.getMahnRcptr(manhs);
    }

    public Integer postGisCurInflow(Workbook workbook) throws ExcelException {
        int result = 0;
        for (Sheet sheet:workbook) {
            List<Map<String, Object>> tags = new ArrayList<>();
            Date date = null;
            for (int i = sheet.getFirstRowNum(); i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                Iterator<Cell> iterCell = row.cellIterator();
                int hour = 0;
                while (iterCell.hasNext()) {
                    Cell cell = iterCell.next();
                    String columnNum = convertToExcelRow(cell.getColumnIndex());
                    int column = cell.getAddress().getColumn();
                    switch (cell.getCellType()) {
                        case NUMERIC:
                            if(i==sheet.getFirstRowNum()&& column == 1){
                                date = cell.getDateCellValue();
                            }else if(i != sheet.getFirstRowNum()&&column ==3) {
                                hour = (int) cell.getNumericCellValue();
                                log.debug("hour : "+hour);
                            }else if(i==sheet.getFirstRowNum()&&column > 3){
                                throw new ExcelException("'" + sheet.getSheetName() + "'시트 " + columnNum+(i+1)+"에 숫자 타입 " + cell.getNumericCellValue() + "가 삽입돼 업로드가 중단됐습니다.");
                            }else if(column>3) {
                                log.debug("cell.getNumericCellValue() : "+cell.getNumericCellValue()+" , hour : "+hour+", "+tags.get(column-4).get("id"));
                                tags.get(column-4).put("hour"+hour, cell.getNumericCellValue());
                            }
                            break;
                        case STRING:
                            if(i==sheet.getFirstRowNum()&&column > 3) {
                                HashMap<String, Object> cellTag = new HashMap<>();
                                cellTag.put("id", cell.getStringCellValue());
                                int month=(date.getMonth() + 1);
                                cellTag.put("update_time", (date.getYear()+1900) + "-" + (month>10?month:"0"+month));
                                cellTag.put("flag", "cur");
                                tags.add(cellTag);
                            } else if (i==sheet.getFirstRowNum()&& column == 1) {
                                throw new ExcelException("'" + sheet.getSheetName() + "'시트 " + columnNum+(i+1)+"에 문자열 타입 '" + cell.getStringCellValue() + "'가 삽입돼 업로드가 중단됐습니다.");
                            } else if (i != sheet.getFirstRowNum()&&column ==3) {
                                throw new ExcelException("'" + sheet.getSheetName() + "'시트 " + columnNum+(i+1)+"에 문자열 타입 '" + cell.getStringCellValue() + "'가 삽입돼 업로드가 중단됐습니다.");
                            } else if (i != sheet.getFirstRowNum()&&column>3) {
                                throw new ExcelException("'" + sheet.getSheetName() + "'시트 " + columnNum+(i+1)+"에 문자열 타입 '" + cell.getStringCellValue() + "'가 삽입돼 업로드가 중단됐습니다.");
                            }
                            break;
                        default:
                            break;
                    }
                }
            }
            log.debug(new Gson().toJson(tags));
            if(sheet.getSheetName().equals("관로(유량)")){
                System.out.println(tags);
                result += tags.size();
                gisMapper.inputGisCmdResultPipeInfo(tags);
            }else if(sheet.getSheetName().equals("맨홀(수심)")){
                System.out.println(tags);
                result += tags.size();
                gisMapper.inputGisCmdResultManholeInfo(tags);
            }
        }

        return result;
    }
    public Map<String, Object> getRcptrCnt(String year){
        return gisMapper.getRcptrCnt(year);
    }
}

