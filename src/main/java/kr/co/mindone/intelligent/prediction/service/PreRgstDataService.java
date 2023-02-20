package kr.co.mindone.intelligent.prediction.service;

import kr.co.mindone.intelligent.common.encrypt.JWTSecret;
import kr.co.mindone.intelligent.common.util.PoiExcelParser;
import kr.co.mindone.intelligent.prediction.mapper.PreRgstDataMapper;
import kr.co.mindone.intelligent.prediction.vo.*;
import kr.co.mindone.intelligent.user.vo.UserInfo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.math3.stat.inference.OneWayAnova;
import org.apache.poi.openxml4j.util.ZipSecureFile;
import org.apache.poi.ss.usermodel.Workbook;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
@AllArgsConstructor
public class PreRgstDataService extends OneWayAnova {
    PreRgstDataMapper preRgstDataMapper;

    PoiExcelParser<PreRgstDataVO> poiExcelParser;
    PoiExcelParser<PreDeniphoRgstVO> poiExcelParserDenipho;
    PoiExcelParser<PrePsbrRgstVO> poiExcelParserPsbr;
    PoiExcelParser<PreEffiRgstVO> poiExcelParserEffi;

    JWTSecret jwtSecret;
    public int setPreRgstExcelData(MultipartFile xlsxFile, String token) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        UserInfo userInfo = jwtSecret.getUserInfoFromToken(token);
        return setDeNiPhoExcelData(xlsxFile, userInfo) + setPsbrExcelData(xlsxFile, userInfo) + setEffiExcelData(xlsxFile);

    }
    public int setDeNiPhoExcelData(@NotNull MultipartFile xlsxFile, UserInfo userInfo) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        ZipSecureFile.setMinInflateRatio(0);
        Workbook workbook = poiExcelParserDenipho.getWorkBook(xlsxFile);
        HashMap<String, Integer> map1 = new HashMap<>();
        HashMap<String, Integer> map2 = new HashMap<>();
        map1.put("update_time", 0);
        map1.put("inlt_rain_fall", 3);
        map1.put("rctn_drvn_fctr_wtr_tmpr", 15);
        map1.put("inlt_toc", 18);
        map1.put("inlt_ss", 19);
        map1.put("inlt_tn", 20);
        map1.put("inlt_tp", 21);
        map1.put("otlt_toc", 40);
        map1.put("otlt_ss", 41);
        map1.put("otlt_tn", 42);
        map1.put("otlt_tp", 43);
        map1.put("rctn_drvn_fctr_srt", 111);
        map1.put("rctn_drvn_fctr_bnc_rate", 112);
        map1.put("rctn_drvn_fctr_do", 116);
        map1.put("rctn_drvn_fctr_svi", 118);
        map1.put("rctn_drvn_fctr_mlss", 119);
        map2.put("update_time", 0);
        map2.put("inlt_infl_flow", 7);
        map2.put("sldg_drwn_rtrn_cncn", 16);
        map2.put("sldg_drwn_rtrn_vlm", 17);
        map2.put("sldg_drwn_srpl_sldg_pull_out", 18);

        int result1 = poiExcelParserDenipho.insertSheetData(PreDeniphoRgstVO.class, workbook.getSheetAt(0), map1, 3, (insertObjs, sheetName) -> {
            log.debug("insertObjs : " + insertObjs.size());
            for(PreDeniphoRgstVO insertObj : insertObjs){
                insertObj.regt_id = userInfo.user_id;
                insertObj.updt_id = userInfo.user_id;
            }
            return preRgstDataMapper.insertDeniphoExcelSheet1(insertObjs);
        });
        int result2 = poiExcelParserDenipho.insertSheetData(PreDeniphoRgstVO.class, workbook.getSheetAt(1), map2, 3, (insertObjs, sheetName) -> {
            log.debug("insertObjs : " + insertObjs.size());
            for(PreDeniphoRgstVO insertObj : insertObjs){
                insertObj.regt_id = userInfo.user_id;
                insertObj.updt_id = userInfo.user_id;
            }
            return preRgstDataMapper.insertDeniphoExcelSheet2(insertObjs);
        });


        return result1 + result2;
    }

    public int setPsbrExcelData(@NotNull MultipartFile xlsxFile, UserInfo userInfo) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        ZipSecureFile.setMinInflateRatio(0);
        Workbook workbook = poiExcelParserPsbr.getWorkBook(xlsxFile);
        HashMap<String, Integer> map1 = new HashMap<>();
        HashMap<String, Integer> map2 = new HashMap<>();
        map1.put("update_time", 0);
        map1.put("inlt_rain_fall", 3);
        map1.put("rctn_drvn_fctr_wtr_tmpr", 51);
        map1.put("inlt_toc", 54);
        map1.put("inlt_ss", 55);
        map1.put("inlt_tn", 56);
        map1.put("inlt_tp", 57);
        map1.put("otlt_toc", 62);
        map1.put("otlt_ss", 63);
        map1.put("otlt_tn", 64);
        map1.put("otlt_tp", 65);
        map1.put("rctn_drvn_fctr_srt", 143);
        map1.put("rctn_drvn_fctr_do", 147);
        map1.put("rctn_drvn_fctr_svi", 149);
        map1.put("rctn_drvn_fctr_mlss", 150);
        map2.put("update_time", 0);
        map2.put("inlt_infl_flow", 8);
        map2.put("trtd_dsch", 9);
        map2.put("ttlp_fclt", 10);
        map2.put("fnl_dsch", 11);

        int result1 = poiExcelParserPsbr.insertSheetData(PrePsbrRgstVO.class, workbook.getSheetAt(0), map1, 3, (insertObjs, sheetName) -> {
            log.debug("insertObjs : " + insertObjs.size());
            for(PrePsbrRgstVO insertObj : insertObjs){
                insertObj.regt_id = userInfo.user_id;
                insertObj.updt_id = userInfo.user_id;
            }
            return preRgstDataMapper.insertPsbrExcelSheet1(insertObjs);
        });
        int result2 = poiExcelParserPsbr.insertSheetData(PrePsbrRgstVO.class, workbook.getSheetAt(1), map2, 3, (insertObjs, sheetName) -> {
            log.debug("insertObjs : " + insertObjs.size());
            for(PrePsbrRgstVO insertObj : insertObjs){
                insertObj.regt_id = userInfo.user_id;
                insertObj.updt_id = userInfo.user_id;
            }
            return preRgstDataMapper.insertPsbrExcelSheet2(insertObjs);
        });


        return result1 + result2;
    }

    public int setEffiExcelData(@NotNull MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {

        ZipSecureFile.setMinInflateRatio(0);
        Workbook workbook = poiExcelParserEffi.getWorkBook(xlsxFile);
        HashMap<String, Integer> map1 = new HashMap<>();
        HashMap<String, Integer> map2 = new HashMap<>();
        map1.put("update_time", 0);
        map1.put("pr_Inf_concn_toc", 7);
        map1.put("pr_Inf_concn_ss", 8);
        map1.put("pr_Inf_concn_tn", 9);
        map1.put("pr_Inf_concn_tp", 10);
        map1.put("init_Inf_incom_concn_toc", 18);
        map1.put("init_Inf_incom_concn_ss", 19);
        map1.put("init_Inf_incom_concn_tn", 20);
        map1.put("init_Inf_incom_concn_tp", 21);
        map1.put("chong_treat_concn_toc", 40);
        map1.put("chong_treat_concn_ss", 41);
        map1.put("chong_treat_concn_tn", 42);
        map1.put("chong_treat_concn_tp", 43);
        map1.put("psbr_incom_concn_toc", 54);
        map1.put("psbr_incom_concn_ss", 55);
        map1.put("psbr_incom_concn_tn", 56);
        map1.put("psbr_incom_concn_tp", 57);
        map1.put("psbr_outcom_concn_toc", 62);
        map1.put("psbr_outcom_concn_ss", 63);
        map1.put("psbr_outcom_concn_tn", 64);
        map1.put("psbr_outcom_concn_tp", 65);
        map1.put("fnl_efl_concn_toc", 98);
        map1.put("fnl_efl_concn_ss", 99);
        map1.put("fnl_efl_concn_tn", 100);
        map1.put("fnl_efl_concn_tp", 101);

        map2.put("update_time", 0);
        map2.put("incom_amount", 6);
        map2.put("fnl_outcom_amount", 11);
        map2.put("fir_incom_amount", 7);
        map2.put("ferm_move_amount", 15);
        map2.put("exce_slud_amount", 18);
        map2.put("psbr_incom_amount", 8);
        map2.put("psbr_treat_amount", 9);

        int result1 = poiExcelParserEffi.insertSheetData(PreEffiRgstVO.class, workbook.getSheetAt(0), map1, 3, (insertObjs, sheetName) -> {
            log.debug("insertObjs : " + insertObjs.size());
            return preRgstDataMapper.insertEffiExcelSheet1(insertObjs);
        });
        int result2 = poiExcelParserEffi.insertSheetData(PreEffiRgstVO.class, workbook.getSheetAt(1), map2, 3, (insertObjs, sheetName) -> {
            log.debug("insertObjs : " + insertObjs.size());
            return preRgstDataMapper.insertEffiExcelSheet2(insertObjs);
        });

        return result1 + result2;
    }


    public List<PrePsbrRgstVO> getPsbrSelectData(String startDate, String endDate) {
        return preRgstDataMapper.getPsbrSelectData(startDate, endDate);
    }

    public List<PreDeniphoRgstVO> getDeniphoSelectData(String startDate, String endDate) {
        return preRgstDataMapper.getDeniphoSelectData(startDate, endDate);
    }

    public List<PrePsbrRgstVO> getPrdcPsbrSelectData(String startDate, String endDate, String startPrdcDate, String endPrdcDate) {
        return preRgstDataMapper.getPrdcPsbrSelectData(startDate, endDate, startPrdcDate, endPrdcDate);
    }

    public List<PreDeniphoRgstVO> getPrdcDeniphoSelectData(String startDate, String endDate, String startPrdcDate, String endPrdcDate) {
        return preRgstDataMapper.getPrdcDeniphoSelectData(startDate, endDate, startPrdcDate, endPrdcDate);
    }
    public List<Map<String, Object>> getPsbrMtrx(String startDate, String endDate) {
        List<PrePsbrRgstVO> psbrNormalizaionList = preRgstDataMapper.getPsbrNormalizaion(startDate, endDate);
        List<Map<String, Object>> psbrMtrxList = new ArrayList<>();
        for (PrePsbrRgstVO psbrNormalizaion : psbrNormalizaionList) {
            Map<String, Object> psbrMtrxMap;
            psbrMtrxMap = preRgstDataMapper.getPsbrMtrx(psbrNormalizaion);
            psbrMtrxList.add(psbrMtrxMap);
        }
        psbrMtrxList = psbrMtrxList.stream().sorted(Comparator.comparing(o -> o.get("update_time").toString())).collect(Collectors.toList());
        return psbrMtrxList;
    }

    public List<Map<String, Object>> getDeniphoMtrx(String startDate, String endDate) {
        List<PreDeniphoRgstVO> deniphoNormalizaionList = preRgstDataMapper.getDeniphoNormalizaion(startDate, endDate);
        List<Map<String, Object>> deniphoMtrxList = new ArrayList<>();
        for (PreDeniphoRgstVO deniphoNormalizaion : deniphoNormalizaionList) {
            Map<String, Object> deniphoMtrxMap;
            deniphoMtrxMap = preRgstDataMapper.getDeniphoMtrx(deniphoNormalizaion);
            deniphoMtrxList.add(deniphoMtrxMap);
        }
        deniphoMtrxList = deniphoMtrxList.stream().sorted(Comparator.comparing(o -> o.get("update_time").toString())).collect(Collectors.toList());
        return deniphoMtrxList;
    }

    public List<Map<String, Object>> getDeniphoCmnt(String startDate, String endDate) {
        List<PreDeniphoRgstVO> deniphoNormalizaionList = preRgstDataMapper.getDeniphoNormalizaion(startDate, endDate);
        List<Map<String, Object>> deniphoCmntList = new ArrayList<>();
        for (PreDeniphoRgstVO deniphoNormalizaion : deniphoNormalizaionList) {
            Map<String, Object> deniphoMtrxMap;
            Map<String, Object> deniphoCmntMap;
            deniphoMtrxMap = preRgstDataMapper.getDeniphoMtrx(deniphoNormalizaion);
            deniphoCmntMap = preRgstDataMapper.getDeniphoCmnt(deniphoMtrxMap);
            deniphoCmntList.add(deniphoCmntMap);
        }
        deniphoCmntList = deniphoCmntList.stream().sorted(Comparator.comparing(o -> o.get("update_time").toString())).collect(Collectors.toList());
        return deniphoCmntList;
    }

    public List<Map<String, Object>> getPsbrCmnt(String startDate, String endDate) {
        List<PrePsbrRgstVO> psbrNormalizaionList = preRgstDataMapper.getPsbrNormalizaion(startDate, endDate);
        List<Map<String, Object>> psbrCmntList = new ArrayList<>();
        for (PrePsbrRgstVO psbrNormalizaion : psbrNormalizaionList) {
            Map<String, Object> psbrMtrxMap;
            Map<String, Object> psbrCmntMap;
            psbrMtrxMap = preRgstDataMapper.getPsbrMtrx(psbrNormalizaion);
            psbrCmntMap = preRgstDataMapper.getPsbrCmnt(psbrMtrxMap);
            psbrCmntList.add(psbrCmntMap);
        }
        psbrCmntList = psbrCmntList.stream().sorted(Comparator.comparing(o -> o.get("update_time").toString())).collect(Collectors.toList());
        return psbrCmntList;
    }
    public List<Map<String, Object>> getPrdcPsbrMtrx(String startDate, String endDate, String startPrdcDate, String endPrdcDate) {
        List<PrePsbrRgstVO> psbrNormalizaionList = preRgstDataMapper.getPrdcPsbrNormalizaion(startDate, endDate, startPrdcDate, endPrdcDate);
        List<Map<String, Object>> psbrMtrxList = new ArrayList<>();
        for (PrePsbrRgstVO psbrNormalizaion : psbrNormalizaionList) {
            Map<String, Object> psbrMtrxMap;
            psbrMtrxMap = preRgstDataMapper.getPsbrMtrx(psbrNormalizaion);
            psbrMtrxList.add(psbrMtrxMap);
        }
        psbrMtrxList = psbrMtrxList.stream().sorted(Comparator.comparing(o -> o.get("update_time").toString())).collect(Collectors.toList());
        return psbrMtrxList;
    }

    public List<Map<String, Object>> getPrdcDeniphoMtrx(String startDate, String endDate, String startPrdcDate, String endPrdcDate) {
        List<PreDeniphoRgstVO> deniphoNormalizaionList = preRgstDataMapper.getPrdcDeniphoNormalizaion(startDate, endDate, startPrdcDate, endPrdcDate);
        List<Map<String, Object>> deniphoMtrxList = new ArrayList<>();
        for (PreDeniphoRgstVO deniphoNormalizaion : deniphoNormalizaionList) {
            Map<String, Object> deniphoMtrxMap;
            deniphoMtrxMap = preRgstDataMapper.getDeniphoMtrx(deniphoNormalizaion);
            deniphoMtrxList.add(deniphoMtrxMap);
        }
        deniphoMtrxList = deniphoMtrxList.stream().sorted(Comparator.comparing(o -> o.get("update_time").toString())).collect(Collectors.toList());
        return deniphoMtrxList;
    }

    public List<Map<String, Object>> getPrdcDeniphoCmnt(String startDate, String endDate, String startPrdcDate, String endPrdcDate) {
        List<PreDeniphoRgstVO> deniphoNormalizaionList = preRgstDataMapper.getPrdcDeniphoNormalizaion(startDate, endDate, startPrdcDate, endPrdcDate);
        List<Map<String, Object>> deniphoCmntList = new ArrayList<>();
        for (PreDeniphoRgstVO deniphoNormalizaion : deniphoNormalizaionList) {
            Map<String, Object> deniphoMtrxMap;
            Map<String, Object> deniphoCmntMap;
            deniphoMtrxMap = preRgstDataMapper.getDeniphoMtrx(deniphoNormalizaion);
            deniphoCmntMap = preRgstDataMapper.getDeniphoCmnt(deniphoMtrxMap);
            deniphoCmntList.add(deniphoCmntMap);
        }
        deniphoCmntList = deniphoCmntList.stream().sorted(Comparator.comparing(o -> o.get("update_time").toString())).collect(Collectors.toList());
        return deniphoCmntList;
    }

    public List<Map<String, Object>> getPrdcPsbrCmnt(String startDate, String endDate, String startPrdcDate, String endPrdcDate) {
        List<PrePsbrRgstVO> psbrNormalizaionList = preRgstDataMapper.getPrdcPsbrNormalizaion(startDate, endDate, startPrdcDate, endPrdcDate);
        List<Map<String, Object>> psbrCmntList = new ArrayList<>();
        for (PrePsbrRgstVO psbrNormalizaion : psbrNormalizaionList) {
            Map<String, Object> psbrMtrxMap;
            Map<String, Object> psbrCmntMap;
            psbrMtrxMap = preRgstDataMapper.getPsbrMtrx(psbrNormalizaion);
            psbrCmntMap = preRgstDataMapper.getPsbrCmnt(psbrMtrxMap);
            psbrCmntList.add(psbrCmntMap);
        }
        psbrCmntList = psbrCmntList.stream().sorted(Comparator.comparing(o -> o.get("update_time").toString())).collect(Collectors.toList());
        return psbrCmntList;
    }
    public Map<String, Object> getFnlcCntr(String dgnsType) {
        return preRgstDataMapper.getFnlcCntr(dgnsType);
    }


    public List<PreUtilizationVO>  getOnedayUtilization(String todayDate){

        return preRgstDataMapper.getOnedayUtilization(todayDate);

    }



    public List<PreUtilizationVO>  getAvgWeekUtilization(String todayDate) {

        HashMap<String, ArrayList<Double>> oneWeekMap = new HashMap<>();
        HashMap<String, ArrayList<Double>> twoWeekMap = new HashMap<>();

        String oneWeekAgoDate  = LocalDate.parse(todayDate).minusDays(7).toString();

        List<PreUtilizationVO> oneWeekAgoVo = preRgstDataMapper.getAvgWeekUtilization(todayDate);
        List<PreUtilizationVO> twoWeekAgoVo = preRgstDataMapper.getAvgWeekUtilization(oneWeekAgoDate);

        objectToMapForAvgWeekUtilization(oneWeekAgoVo, oneWeekMap);
        objectToMapForAvgWeekUtilization(twoWeekAgoVo, twoWeekMap);

        PreUtilizationVO resultPreUtilizationVO = new PreUtilizationVO();
        Collection<double[]> tempCollection = new ArrayList<double[]>();

        double[] temp;

        for (Field field : PreUtilizationVO.class.getFields()) {

            if(field.getType().toString().contains("Date")) continue;

            tempCollection = new ArrayList<double[]>();
            tempCollection.add(oneWeekMap.get(field.getName()).stream().mapToDouble(Double::doubleValue).toArray());
            tempCollection.add(twoWeekMap.get(field.getName()).stream().mapToDouble(Double::doubleValue).toArray());

            boolean anovaResult = anovaTest(tempCollection, 0.05);
            try {
                if(anovaResult){
                    field.set(resultPreUtilizationVO, 0); //노란색
                }else{

                    //합산한 값에 대해서
                    if(oneWeekMap.get(field.getName()).stream().mapToDouble(a -> a).sum() >=
                       twoWeekMap.get(field.getName()).stream().mapToDouble(a -> a).sum())
                    {
                        field.set(resultPreUtilizationVO, 1);  //초록색
                    }
                    else
                    {
                        field.set(resultPreUtilizationVO, -1); //빨간색
                    }
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }

        List<PreUtilizationVO> returnValue = new ArrayList<PreUtilizationVO>();
        returnValue.add(resultPreUtilizationVO);

        return returnValue;
    }

    private void objectToMapForAvgWeekUtilization(List<PreUtilizationVO> WeekAgoVo, HashMap<String, ArrayList<Double>> WeekMap) {
        Double tempValue = Double.valueOf(0);
        for (PreUtilizationVO preUtilizationVO : WeekAgoVo) {
            for (Field field  : preUtilizationVO.getClass().getFields()) {
                if(field.getType().toString() == "Date") continue;
                try {
                    tempValue = (Double) field.get(preUtilizationVO);
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
                if(WeekMap.containsKey(field.getName())) WeekMap.get(field.getName()).add(tempValue);
                else                                     WeekMap.put(field.getName(), new ArrayList<Double>(Collections.singleton(tempValue)));
            }
        }
    }



}
