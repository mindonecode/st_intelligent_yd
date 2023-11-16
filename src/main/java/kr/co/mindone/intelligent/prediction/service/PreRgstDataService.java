package kr.co.mindone.intelligent.prediction.service;

import kr.co.mindone.intelligent.common.base.BaseService;
import kr.co.mindone.intelligent.common.encrypt.JWTSecret;
import kr.co.mindone.intelligent.common.util.PoiExcelParser;
import kr.co.mindone.intelligent.prediction.mapper.PreRgstDataMapper;
import kr.co.mindone.intelligent.prediction.vo.*;
import kr.co.mindone.intelligent.user.vo.UserInfo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.javassist.expr.NewArray;
import org.apache.poi.openxml4j.util.ZipSecureFile;
import org.apache.poi.ss.formula.functions.T;
import org.apache.poi.ss.usermodel.Workbook;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
public class PreRgstDataService extends BaseService {
    @Autowired
    PreRgstDataMapper preRgstDataMapper;
    @Autowired
    PoiExcelParser<PreDeniphoRgstVO> poiExcelParserDenipho;
    @Autowired
    PoiExcelParser<PrePsbrRgstVO> poiExcelParserPsbr;
    @Autowired
    PoiExcelParser<PreEffiRgstVO> poiExcelParserEffi;
	@Autowired
    PoiExcelParser<PreAirCalRgstVO> poiExcelParserAirCal;
    @Autowired
    JWTSecret jwtSecret;
    public int setPreRgstExcelData(MultipartFile xlsxFile, String token) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        UserInfo userInfo = jwtSecret.getUserInfoFromToken(token);
        List<Date> deniphoCnt = setDeNiPhoExcelData(xlsxFile, userInfo);
        List<Date> psbrCnt = setPsbrExcelData(xlsxFile, userInfo);
        List<Date> effiCnt = setEffiExcelData(xlsxFile);
	    newAirVolumeDataCalculation(xlsxFile);
        List<Date> lengthList = new ArrayList<>();
        deniphoCnt.forEach(data->{
            if (!lengthList.contains(data)) {
                lengthList.add(data);
            }
        });
        psbrCnt.forEach(data->{
            if (!lengthList.contains(data)) {
                lengthList.add(data);
            }
        });
        effiCnt.forEach(data->{
            if (!lengthList.contains(data)) {
                lengthList.add(data);
            }
        });

        return lengthList.size();
    }


    public List<Date> setDeNiPhoExcelData(@NotNull MultipartFile xlsxFile, UserInfo userInfo) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        ZipSecureFile.setMinInflateRatio(0);
        Workbook workbook = poiExcelParserDenipho.getWorkBook(xlsxFile);
        HashMap<String, Integer> map1 = new HashMap<>();
        HashMap<String, Integer> map2 = new HashMap<>();
        map1.put(UPDATE_TIME, 0);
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
        map2.put(UPDATE_TIME, 0);
        map2.put("inlt_infl_flow", 7);
        map2.put("sldg_drwn_rtrn_cncn", 16);
        map2.put("sldg_drwn_rtrn_vlm", 17);
        map2.put("sldg_drwn_srpl_sldg_pull_out", 18);
        List<Date> expList1 = new ArrayList<>();
        List<Date> expList2 = new ArrayList<>();
        List<PreDeniphoRgstVO> list1 = poiExcelParserDenipho.insertSheetData(PreDeniphoRgstVO.class, workbook.getSheetAt(0), map1, 3, expList1);
        List<PreDeniphoRgstVO> list2 = poiExcelParserDenipho.insertSheetData(PreDeniphoRgstVO.class, workbook.getSheetAt(1), map2, 3, expList2);
        System.out.println(list1);
        list1.removeAll(expList2);
        System.out.println(list1);
        list2.removeAll(expList1);
        List<Date> returnDate1 = new ArrayList<>();
        List<Date> returnDate2 = new ArrayList<>();
        list1.forEach(data->{
            data.regt_id = userInfo.user_id;
            data.updt_id = userInfo.user_id;
            returnDate1.add(data.update_time);
        });
        list2.forEach(data->{
            data.regt_id = userInfo.user_id;
            data.updt_id = userInfo.user_id;
            returnDate2.add(data.update_time);
        });
        preRgstDataMapper.insertDeniphoExcelSheet1(list1);
        preRgstDataMapper.insertDeniphoExcelSheet2(list2);
        List<Date> returnList = new ArrayList<>();
        returnDate1.forEach(data->{
            if(!returnList.contains(data)){
                returnList.add(data);
            }
        });
        returnDate2.forEach(data->{
            if(!returnList.contains(data)){
                returnList.add(data);
            }
        });
        return returnList;
    }

    public List<Date> setPsbrExcelData(@NotNull MultipartFile xlsxFile, UserInfo userInfo) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        ZipSecureFile.setMinInflateRatio(0);
        Workbook workbook = poiExcelParserPsbr.getWorkBook(xlsxFile);
        HashMap<String, Integer> map1 = new HashMap<>();
        HashMap<String, Integer> map2 = new HashMap<>();
        map1.put(UPDATE_TIME, 0);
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
        map2.put(UPDATE_TIME, 0);
        map2.put("inlt_infl_flow", 8);
        map2.put("trtd_dsch", 9);
        map2.put("ttlp_fclt", 10);
        map2.put("fnl_dsch", 11);
        List<Date> expList1 = new ArrayList<>();
        List<Date> expList2 = new ArrayList<>();
        List<PrePsbrRgstVO> list1 = poiExcelParserPsbr.insertSheetData(PrePsbrRgstVO.class, workbook.getSheetAt(0), map1, 3, expList1);
        List<PrePsbrRgstVO> list2 = poiExcelParserPsbr.insertSheetData(PrePsbrRgstVO.class, workbook.getSheetAt(1), map2, 3, expList2);
        list1.removeAll(expList2);
        list2.removeAll(expList1);
        List<Date> returnDate1 = new ArrayList<>();
        List<Date> returnDate2 = new ArrayList<>();
        list1.forEach(data->{
            data.regt_id = userInfo.user_id;
            data.updt_id = userInfo.user_id;
            returnDate1.add(data.update_time);
        });
        list2.forEach(data->{
            data.regt_id = userInfo.user_id;
            data.updt_id = userInfo.user_id;
            returnDate2.add(data.update_time);
        });
        preRgstDataMapper.insertPsbrExcelSheet1(list1);
        preRgstDataMapper.insertPsbrExcelSheet2(list2);
        List<Date> returnList = new ArrayList<>();
        returnDate1.forEach(data->{
            if(!returnList.contains(data)){
                returnList.add(data);
            }
        });
        returnDate2.forEach(data->{
            if(!returnList.contains(data)){
                returnList.add(data);
            }
        });
        return returnList;
    }

    public List<Date> setEffiExcelData(@NotNull MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {

        ZipSecureFile.setMinInflateRatio(0);
        Workbook workbook = poiExcelParserEffi.getWorkBook(xlsxFile);
        HashMap<String, Integer> map1 = new HashMap<>();
        HashMap<String, Integer> map2 = new HashMap<>();
        map1.put(UPDATE_TIME, 0);
        map1.put("gtcb_purity_infwtr_bod", 6);
        map1.put("pr_inf_concn_toc", 7);
        map1.put("pr_inf_concn_ss", 8);
        map1.put("pr_inf_concn_tn", 9);
        map1.put("pr_inf_concn_tp", 10);
        map1.put("frst_inflow_dnsty_bod", 17);
        map1.put("init_inf_incom_concn_toc", 18);
        map1.put("init_inf_incom_concn_ss", 19);
        map1.put("init_inf_incom_concn_tn", 20);
        map1.put("init_inf_incom_concn_tp", 21);
        map1.put("denipho_inflow_dnsty_bod", 31);
        map1.put("denipho_inflow_dnsty_toc", 32);
        map1.put("denipho_inflow_dnsty_ss", 33);
        map1.put("denipho_inflow_dnsty_tn", 34);
        map1.put("denipho_inflow_dnsty_tp", 35);
        map1.put("last_trt_wt_dnsty_bod", 39);
        map1.put("chong_treat_concn_toc", 40);
        map1.put("chong_treat_concn_ss", 41);
        map1.put("chong_treat_concn_tn", 42);
        map1.put("chong_treat_concn_tp", 43);
        map1.put("psbr_inflow_dnsty_bod", 53);
        map1.put("psbr_incom_concn_toc", 54);
        map1.put("psbr_incom_concn_ss", 55);
        map1.put("psbr_incom_concn_tn", 56);
        map1.put("psbr_incom_concn_tp", 57);
        map1.put("psbr_eflec_dnsty_bod", 61);
        map1.put("psbr_outcom_concn_toc", 62);
        map1.put("psbr_outcom_concn_ss", 63);
        map1.put("psbr_outcom_concn_tn", 64);
        map1.put("psbr_outcom_concn_tp", 65);
        map1.put("tpfct_inflow_dnsty_bod",75);
        map1.put("tpfct_inflow_dnsty_toc",76);
        map1.put("tpfct_inflow_dnsty_ss",77);
        map1.put("tpfct_inflow_dnsty_tn",78);
        map1.put("tpfct_inflow_dnsty_tp",79);
        map1.put("tpfct_eflec_dnsty_tp",83);
        map1.put("tpfct_eflec_dnsty_tn",84);
        map1.put("tpfct_eflec_dnsty_ss",85);
        map1.put("tpfct_eflec_dnsty_toc",86);
        map1.put("tpfct_eflec_dnsty_bod",87);
        map1.put("last_eflec_bod", 97);
        map1.put("fnl_efl_concn_toc", 98);
        map1.put("fnl_efl_concn_ss", 99);
        map1.put("fnl_efl_concn_tn", 100);
        map1.put("fnl_efl_concn_tp", 101);

        map2.put(UPDATE_TIME, 0);
        map2.put("incom_amount", 6);
        map2.put("fnl_outcom_amount", 11);
        map2.put("fir_incom_amount", 7);
        map2.put("ferm_move_amount", 15);
        map2.put("exce_slud_amount", 18);
        map2.put("psbr_incom_amount", 8);
        map2.put("psbr_treat_amount", 9);
        map2.put("tpfct_inflow_swge_vol", 10);
        List<Date> expList1 = new ArrayList<>();
        List<Date> expList2 = new ArrayList<>();
        List<PreEffiRgstVO> list1 = poiExcelParserEffi.insertSheetData(PreEffiRgstVO.class, workbook.getSheetAt(0), map1, 3, expList1);
        List<PreEffiRgstVO> list2 = poiExcelParserEffi.insertSheetData(PreEffiRgstVO.class, workbook.getSheetAt(1), map2, 3, expList2);
        list1.removeAll(expList2);
        list2.removeAll(expList1);
        preRgstDataMapper.insertEffiExcelSheet1(list1);
        preRgstDataMapper.insertEffiExcelSheet2(list2);
        List<Date> returnDate1 = new ArrayList<>();
        List<Date> returnDate2 = new ArrayList<>();
        list1.forEach(data->{
            returnDate1.add(data.update_time);
        });
        list2.forEach(data->{
            returnDate2.add(data.update_time);
        });
        List<Date> returnList = new ArrayList<>();
        returnDate1.forEach(data->{
            if(!returnList.contains(data)){
                returnList.add(data);
            }
        });
        returnDate2.forEach(data->{
            if(!returnList.contains(data)){
                returnList.add(data);
            }
        });
        return returnList;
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
        psbrMtrxList = psbrMtrxList.stream().sorted(Comparator.comparing(o -> o.get(UPDATE_TIME).toString())).collect(Collectors.toList());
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
        deniphoMtrxList = deniphoMtrxList.stream().sorted(Comparator.comparing(o -> o.get(UPDATE_TIME).toString())).collect(Collectors.toList());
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
        deniphoCmntList = deniphoCmntList.stream().sorted(Comparator.comparing(o -> o.get(UPDATE_TIME).toString())).collect(Collectors.toList());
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
        psbrCmntList = psbrCmntList.stream().sorted(Comparator.comparing(o -> o.get(UPDATE_TIME).toString())).collect(Collectors.toList());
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
        psbrMtrxList = psbrMtrxList.stream().sorted(Comparator.comparing(o -> o.get(UPDATE_TIME).toString())).collect(Collectors.toList());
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
        deniphoMtrxList = deniphoMtrxList.stream().sorted(Comparator.comparing(o -> o.get(UPDATE_TIME).toString())).collect(Collectors.toList());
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
        deniphoCmntList = deniphoCmntList.stream().sorted(Comparator.comparing(o -> o.get(UPDATE_TIME).toString())).collect(Collectors.toList());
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
        psbrCmntList = psbrCmntList.stream().sorted(Comparator.comparing(o -> o.get(UPDATE_TIME).toString())).collect(Collectors.toList());
        return psbrCmntList;
    }
    public Map<String, Object> getFnlcCntr(String dgnsType) {
        return preRgstDataMapper.getFnlcCntr(dgnsType);
    }


    public List<PreUtilizationVO>  getOnedayUtilization(String todayDate){

        return preRgstDataMapper.getOnedayUtilization(todayDate);

    }



    public List<PreUtilizationVO>  getAvgWeekUtilization(String todayDate) throws IllegalAccessException {

        HashMap<String, ArrayList<Double>> oneWeekMap = new HashMap<>();
        HashMap<String, ArrayList<Double>> twoWeekMap = new HashMap<>();

        String oneWeekAgoDate  = LocalDate.parse(todayDate).minusDays(7).toString();

        List<PreUtilizationVO> oneWeekAgoVo = preRgstDataMapper.getAvgWeekUtilization(todayDate);
        List<PreUtilizationVO> twoWeekAgoVo = preRgstDataMapper.getAvgWeekUtilization(oneWeekAgoDate);

        objectToMapForAvgWeekUtilization(oneWeekAgoVo, oneWeekMap);
        objectToMapForAvgWeekUtilization(twoWeekAgoVo, twoWeekMap);

        PreUtilizationVO resultPreUtilizationVO = new PreUtilizationVO();
        Collection<double[]> tempCollection;

        for (Field field : PreUtilizationVO.class.getFields()) {
            if(field.getType().toString().contains("Date")) continue;
            tempCollection = new ArrayList<>();
            tempCollection.add(oneWeekMap.get(field.getName()).stream().mapToDouble(Double::doubleValue).toArray());
            tempCollection.add(twoWeekMap.get(field.getName()).stream().mapToDouble(Double::doubleValue).toArray());
            boolean anovaResult = anovaTest(tempCollection, 0.05);
            if(anovaResult){
                field.set(resultPreUtilizationVO, 0); //노란색
            }else{

                //합산한 값에 대해서
                if(oneWeekMap.get(field.getName()).stream().mapToDouble(a -> a).sum() >=
                   twoWeekMap.get(field.getName()).stream().mapToDouble(a -> a).sum()){
                    field.set(resultPreUtilizationVO, 1);  //초록색
                }else{
                    field.set(resultPreUtilizationVO, -1); //빨간색
                }
            }
        }

        List<PreUtilizationVO> returnValue = new ArrayList<PreUtilizationVO>();
        returnValue.add(resultPreUtilizationVO);

        return returnValue;
    }

    private void objectToMapForAvgWeekUtilization(List<PreUtilizationVO> WeekAgoVo, Map<String, ArrayList<Double>> WeekMap) {
        Double tempValue = 0d;
        for (PreUtilizationVO preUtilizationVO : WeekAgoVo) {
            for (Field field  : preUtilizationVO.getClass().getFields()) {
                if(field.getType().toString().equals("Date")) continue;
                try {
                    tempValue = (Double) field.get(preUtilizationVO);
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
                if(WeekMap.containsKey(field.getName())) WeekMap.get(field.getName()).add(tempValue);
                else                                     WeekMap.put(field.getName(), new ArrayList<>(Collections.singleton(tempValue)));
            }
        }
    }

    private void newAirVolumeDataCalculation(@NotNull MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        ZipSecureFile.setMinInflateRatio(0);
        Workbook workbook = poiExcelParserAirCal.getWorkBook(xlsxFile);
        HashMap<String, Integer> sheet0 = new HashMap<>();
        HashMap<String, Integer> sheet1 = new HashMap<>();
        sheet0.put(UPDATE_TIME, 0);
        sheet0.put("firststtnk_1st_bod", 31);
        sheet0.put("firststtnk_1st_toc", 32);
        sheet0.put("firststtnk_1st_tn", 34);
        sheet0.put("firststtnk_1st_tp", 35);
        sheet0.put("finalsttnk_bod", 39);
        sheet0.put("finalsttnk_toc", 40);
        sheet0.put("finalsttnk_ss", 41);
        sheet0.put("finalsttnk_tn", 42);
        sheet0.put("finalsttnk_tp", 43);
        sheet0.put("psbr_infl_bod", 53);
        sheet0.put("psbr_infl_toc", 54);
        sheet0.put("psbr_infl_tn", 56);
        sheet0.put("psbr_infl_tp", 57);
        sheet0.put("psbr_spil_bod", 61);
        sheet0.put("psbr_spil_toc", 62);
        sheet0.put("psbr_spil_ss", 63);
        sheet0.put("psbr_spil_tn", 64);
        sheet0.put("psbr_spil_tp", 65);
        sheet0.put("intrmartnk_no2", 104);
        sheet0.put("intrmartnk_bncrate", 112);
        sheet0.put("denipho_rctntank_wtemp", 114);
        sheet0.put("denipho_rctntank_do", 116);
        sheet0.put("denipho_rctntank_mlss", 119);
        sheet0.put("psbr_rctntank_wtemp", 145);
        sheet0.put("psbr_rctntank_do", 147);
        sheet0.put("psbr_rctntank_mlss", 150);

        sheet1.put(UPDATE_TIME, 0);
        sheet1.put("schinotflw", 7);
        sheet1.put("psbr_inflwswg", 8);
        sheet1.put("psbr_dschrtrwtr", 9);
        sheet1.put("ttlphinflw", 10);
        sheet1.put("finalsttnk_excwtamnt", 18);
        sheet1.put("intrmartnk_dschramnar", 22);
        sheet1.put("psbr_rctntank_dschramnar", 23);
        sheet1.put("psbr_rctntank_excwtamnt", 26);

        List<Date> expList1 = new ArrayList<>();
        List<Date> expList2 = new ArrayList<>();
        List<PreAirCalRgstVO> list1 = poiExcelParserAirCal.insertSheetData(PreAirCalRgstVO.class, workbook.getSheetAt(0), sheet0, 3, expList1);
        List<PreAirCalRgstVO> list2 = poiExcelParserAirCal.insertSheetData(PreAirCalRgstVO.class, workbook.getSheetAt(1), sheet1, 3, expList2);

        Date minDate = list1.get(0).update_time;
        Date maxDate = list1.get(0).update_time;
		List<PreAirCalRgstVO> GsList = new ArrayList<>();
        for(PreAirCalRgstVO vo1: list1){
            Date nowDate = vo1.update_time;
            if(nowDate.before(minDate)){
                minDate = nowDate;
            }
            if(nowDate.after(maxDate)){
                maxDate = nowDate;
            }
            for(PreAirCalRgstVO vo2: list2){
                if(vo1.update_time.equals(vo2.update_time)){
                    vo1.schinotflw = vo2.schinotflw;
                    vo1.psbr_inflwswg = vo2.psbr_inflwswg;
                    vo1.psbr_dschrtrwtr = vo2.psbr_dschrtrwtr;
                    vo1.ttlphinflw = vo2.ttlphinflw;
                    vo1.finalsttnk_excwtamnt = vo2.finalsttnk_excwtamnt;
                    vo1.intrmartnk_dschramnar = vo2.intrmartnk_dschramnar;
                    vo1.psbr_rctntank_dschramnar = vo2.psbr_rctntank_dschramnar;
                    vo1.psbr_rctntank_excwtamnt = vo2.psbr_rctntank_excwtamnt;
                    break;
                }
            }

//            double T1 = vo1.denipho_rctnTank_wtemp;
//            System.out.println(vo1.toString());
//            double AOR = AORCal(vo1);
//            double SOR = SORCal(AOR, T1);
//            double Gs = GsCal(SOR, T1);
//            System.out.println("SOR : "+SOR);
//            System.out.println("AOR : "+AOR);
//            System.out.println("Gs : "+Gs);


//            PreAirCalRgstVO GsVo = new PreAirCalRgstVO();
//            GsVo.update_time = vo1.update_time;
//            GsVo.rqrdAirvl = Gs;
//            GsList.add(GsVo);

        }
        //필요공기량 계산 일자료 업데이트
        preRgstDataMapper.insertAirCalData(list1);

        //업로드된 일자료 최소 날짜 +1, 최대날짜 -1 만큼 기간선정
        String startDate = dateFormat(minDate, "min");
        String endDate = dateFormat(maxDate, "max");

        
        //비동기 계산
        recalculationRqdAirVol(list1, startDate, endDate);
//        preRgstDataMapper.insertRqrdAirvl(GsList);

    }
    @Async
    public void recalculationRqdAirVol(List<PreAirCalRgstVO> dayData, String startDate, String endDate){
        List<Map<String, Object>> reCalData = preRgstDataMapper.getFalseAirCalData(startDate, endDate);
        List<Map<String, Object>> updateList = new ArrayList<>();
        for(Map<String, Object> map:reCalData){
            //반복 map 데이터 추출
            Date date = (Date) map.get("recd_dt");
            String blw_knd = (String) map.get("blw_knd");
            if(blw_knd == null){
                System.out.println("null 발생");
            }


            //update 할 데이터 map
            Map<String, Object> updateData = new HashMap<>();


            //target일자료 데이터
            PreAirCalRgstVO vo = getTargetAirCalRgst(dayData, date);
            String selectDate = dateFormat(date, "now");

            //데이터 선언
            double A = 0.6;
            double B = 0.05;
            double R = 0;
            double T1 = 0;
            double OD1 = 0;
            double OD2 = 0;
            double OD3 = 0;
            double OD4 = 0;
            double AOR = 0;
            double OD4_lst = (1 + R + vo.intrmartnk_bncrate / 100) / 1000;
            //type에 따른 송풍기 별 계산 시작
            if(blw_knd.equals("denipho")){
                T1 = vo.denipho_rctntank_wtemp;

                // 해당 일시의 분자료 데이터
                Map<String, Object> curData = preRgstDataMapper.getDeniphoAirCalCurData(selectDate);

                // 형 변환 전 데이터 추출
                BigDecimal fi502_al_fl_big = (BigDecimal) curData.get("fi502_al_fl");
                BigDecimal mlss403a_ai_mlss_big = (BigDecimal) curData.get("mlss403a_ai_mlss");
                BigDecimal do401c_ai_do_big = (BigDecimal) curData.get("do401c_ai_do");
                BigDecimal nh4_dnsty_big = (BigDecimal) curData.get("nh4_dnsty");
                BigDecimal no3_dnsty_big = (BigDecimal) curData.get("no3_dnsty");
                BigDecimal fi301_ai_fl_big = (BigDecimal) curData.get("fi301_ai_fl");
                BigDecimal fi1002_ai_fl_big = (BigDecimal) curData.get("fi1002_ai_fl");
                BigDecimal pfi1001_ai_fl_big = (BigDecimal) curData.get("pfi1001_ai_fl");

                //데이터 null 체크(null일시 일자료 데이터 대입) 후 double에 대입(수식계산을 위해)
                double fi502_al_fl;
                if(fi502_al_fl_big == null){
                    fi502_al_fl = vo.finalsttnk_excwtamnt;
                }else{
                    fi502_al_fl = fi502_al_fl_big.doubleValue();
                }

                double mlss403a_ai_mlss;
                if(mlss403a_ai_mlss_big == null){
                    mlss403a_ai_mlss = vo.psbr_rctntank_wtemp;
                }else{
                    mlss403a_ai_mlss = mlss403a_ai_mlss_big.doubleValue();
                }

                double do401c_ai_do;
                if(do401c_ai_do_big == null){
                    do401c_ai_do = vo.denipho_rctntank_do;
                }else{
                    do401c_ai_do = do401c_ai_do_big.doubleValue();
                }

                double nh4_dnsty;
                if(nh4_dnsty_big == null){
                    nh4_dnsty = vo.firststtnk_1st_tn;
                }else{
                    nh4_dnsty = nh4_dnsty_big.doubleValue();
                }

                double no3_dnsty;
                if(no3_dnsty_big == null){
                    no3_dnsty = vo.finalsttnk_tn;
                }else{
                    no3_dnsty = no3_dnsty_big.doubleValue();
                }

                double fi301_ai_fl;
                if(fi301_ai_fl_big == null){
                    fi301_ai_fl = vo.schinotflw;
                }else {
                    fi301_ai_fl = fi301_ai_fl_big.doubleValue();
                }

                double fi1002_ai_fl;
                if(fi1002_ai_fl_big == null){
                    fi1002_ai_fl = vo.psbr_dschrtrwtr;
                }else{
                    fi1002_ai_fl = fi1002_ai_fl_big.doubleValue();
                }

                double pfi1001_ai_fl;
                if(pfi1001_ai_fl_big == null){
                    pfi1001_ai_fl = vo.ttlphinflw;
                }else{
                    pfi1001_ai_fl = pfi1001_ai_fl_big.doubleValue();
                }

                //수식 계산 OD1
                try {
                    OD1 = A * (
                            fi301_ai_fl * vo.firststtnk_1st_bod / 1000
                            -
                            (pfi1001_ai_fl - fi1002_ai_fl) * vo.finalsttnk_bod / 1000
                            -
                            2.86 * (
                                fi301_ai_fl * nh4_dnsty / 1000
                                -
                                (pfi1001_ai_fl - fi1002_ai_fl) * no3_dnsty / 1000
                            )
                    );
                }catch (ArithmeticException e){
                    OD1 = 0;
                }

                try {
                    OD2 = B * (
                            1680 * mlss403a_ai_mlss * 0.772 / 1000
                    );
                }catch (ArithmeticException e){
                    OD2 = 0;
                }
                try {
                    OD3 = 4.57 * (
                            0.7 * fi301_ai_fl * nh4_dnsty / 1000
                            -
                            0.2 * (pfi1001_ai_fl - fi1002_ai_fl) * no3_dnsty / 1000
                            -
                            0.08 * fi502_al_fl / 1000
                    );
                }catch (ArithmeticException e){
                    OD3 = 0;
                }

                try {
                    OD4 = do401c_ai_do * fi301_ai_fl * OD4_lst;
                }catch (ArithmeticException e){
                    OD4 = 0;
                }

            }else if(blw_knd.equals("psbr")){
                T1 = vo.psbr_rctntank_wtemp;
                Map<String, Object> curData = preRgstDataMapper.getPsbrAirCalCurData(selectDate);
                BigDecimal fi1002_ai_fl_big = (BigDecimal) curData.get("fi1002_ai_fl");
                BigDecimal mlss1003_ai_mlss_big = (BigDecimal) curData.get("mlss1003_ai_mlss");
                BigDecimal fi1003_ai_fl_big = (BigDecimal) curData.get("fi1003_ai_fl");
                BigDecimal do1002_ai_do_big = (BigDecimal) curData.get("do1002_ai_do");

                double fi1002_ai_fl;
                if(fi1002_ai_fl_big == null){
                    fi1002_ai_fl = vo.psbr_dschrtrwtr;
                }else{
                    fi1002_ai_fl = fi1002_ai_fl_big.doubleValue();
                }

                double mlss1003_ai_mlss;
                if(mlss1003_ai_mlss_big == null){
                    mlss1003_ai_mlss = vo.psbr_rctntank_mlss;
                }else {
                    mlss1003_ai_mlss = mlss1003_ai_mlss_big.doubleValue();
                }

                double fi1003_ai_fl;
                if(fi1003_ai_fl_big == null){
                    fi1003_ai_fl = vo.psbr_rctntank_excwtamnt;
                }else{
                    fi1003_ai_fl = fi1003_ai_fl_big.doubleValue();
                }

                double do1002_ai_do;
                if(do1002_ai_do_big == null){
                    do1002_ai_do = vo.psbr_rctntank_do;
                }else {
                    do1002_ai_do = do1002_ai_do_big.doubleValue();
                }

                try {
                    OD1 = A * (
                            vo.psbr_inflwswg * vo.psbr_infl_bod / 1000
                            -
                            fi1002_ai_fl * vo.psbr_spil_bod / 1000
                            -
                            2.86 * (
                                vo.psbr_inflwswg * vo.psbr_infl_tn / 1000
                                -
                                fi1002_ai_fl * vo.psbr_spil_tn / 1000
                            )
                    );
                }catch (ArithmeticException e){
                    OD1 = 0;
                }

                try {
                    OD2 = B * (
                            1680 * mlss1003_ai_mlss * 0.772 / 1000
                    );
                }catch (ArithmeticException e){
                    OD2 = 0;
                }

                try {
                    OD3 = 4.57 * (
                            0.7 * vo.psbr_inflwswg * vo.psbr_infl_tn / 1000
                            -
                            0.2 * fi1002_ai_fl * vo.psbr_spil_tn / 1000
                                    -
                            0.08 * fi1003_ai_fl / 1000
                    );
                }catch (ArithmeticException e){
                    OD3 = 0;
                }

                try {
                    OD4 = do1002_ai_do * vo.psbr_inflwswg * OD4_lst;
                }catch (ArithmeticException e){
                    OD4 = 0;
                }

            }
            //공통 수식
            AOR = OD1 + OD2 + OD3 + OD4;
            double SOR = SORCal(AOR, T1);
            double Gs = GsCal(SOR, T1);
            System.out.println(selectDate);
            updateData.put("recd_dt", selectDate);
            updateData.put("acr", true);
            updateData.put("blw_knd", blw_knd);
            updateData.put("OD1", OD1);
            updateData.put("OD2", OD2);
            updateData.put("OD3", OD3);
            updateData.put("OD4", OD4);
            updateData.put("AOR", AOR);
            updateData.put("SOR", SOR);
            updateData.put("Gs", Gs);

            updateList.add(updateData);
        }
        int cnt = 0;
        List<Map<String, Object>> update = new ArrayList<>();
        for(Map<String, Object> map:updateList){
            cnt++;
            update.add(map);

            if(cnt >= 1000 || map == updateList.get(updateList.size() - 1)){
                preRgstDataMapper.updateGsCalCurData(update);
                cnt = 0;
                update.clear();
            }
        }
        System.out.println(startDate);
        System.out.println(endDate);
        System.out.println(reCalData);
    }

    private PreAirCalRgstVO getTargetAirCalRgst(List<PreAirCalRgstVO> list,Date date){
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_MONTH, -1);
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        String targetDate = formatter.format(calendar.getTime());
        PreAirCalRgstVO returnVo = new PreAirCalRgstVO();
        for(PreAirCalRgstVO vo:list){
            String voDate = formatter.format(vo.update_time);
            if(targetDate.equals(voDate)){
                returnVo = vo;
                break;
            }

        }
        return returnVo;
    }
    private String dateFormat(Date selectDate, String type){
        String returnDate = null;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(selectDate);
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        if(type.equals("min")){
            calendar.add(Calendar.DAY_OF_MONTH, 1);
            calendar.set(Calendar.HOUR_OF_DAY, 00);
            calendar.set(Calendar.MINUTE, 00);
            calendar.set(Calendar.SECOND, 00);
            returnDate = formatter.format(calendar.getTime());
        }else if(type.equals("max")){
            calendar.add(Calendar.DAY_OF_MONTH, -1);
            calendar.set(Calendar.HOUR_OF_DAY, 23);
            calendar.set(Calendar.MINUTE, 59);
            calendar.set(Calendar.SECOND, 59);
            returnDate = formatter.format(calendar.getTime());
        }else{
            returnDate = formatter.format(selectDate);
        }

        return returnDate;
    }

    private double AORCal(PreAirCalRgstVO vo){
        double A = 0.6;
        double B = 0.05;
        double R = 0;
        double OD1 = 0;
        double OD2 = 0;
        double OD3 = 0;
        double OD4 = 0;

        try {
            OD1 =
                    A * (
                            vo.schinotflw * vo.firststtnk_1st_bod
                            /
                            1000
                            -
                            (vo.ttlphinflw - vo.psbr_dschrtrwtr) *
                            vo.finalsttnk_bod
                            /
                            1000
                            -
                            2.86
                            *
                            (
                                vo.schinotflw
                                *
                                vo.firststtnk_1st_tn
                                /
                                1000
                                -
                                (vo.ttlphinflw - vo.psbr_dschrtrwtr)
                                *
                                vo.finalsttnk_tn
                                /
                                1000
                            )
                    );

            OD2 =
                    B * (
                            1680
                            *
                            vo.denipho_rctntank_mlss
                            *
                            0.772
                            /
                            1000
                    );

            OD3 =
                    4.57 * (
                            0.7
                            *
                            vo.schinotflw
                            *
                            vo.firststtnk_1st_tn
                            /
                            1000
                            -
                            0.2
                            *
                            (vo.ttlphinflw - vo.psbr_dschrtrwtr)
                            *
                            vo.finalsttnk_tn
                            /
                            1000
                            -
                            0.08
                            *
                            vo.finalsttnk_excwtamnt
                            /
                            1000
                    );

            OD4 =
                    vo.denipho_rctntank_do
                    *
                    vo.schinotflw
                    *
                    (
                        1
                        +
                        R
                        +
                        vo.intrmartnk_bncrate
                        /
                        100
                    ) / 1000;
        }catch (ArithmeticException e){
            return 0;
        }


        System.out.println("OD1 : "+OD1);
        System.out.println("OD2 : "+OD2);
        System.out.println("OD3 : "+OD3);
        System.out.println("OD4 : "+OD4);

        return OD1 + OD2 + OD3 + OD4;
    }

	private double SORCal(double AOR, double T1){
		double Cs1 = 9.08;
		double r = 1.22;
		double a = 0.83;
		double b = 0.95;
		double Cs2 = 10.77;
		double Co = 2;
		double P = 101.3;
		double T2 = 20;

		double SOR = 0;
        try {
            SOR =	AOR
                    *
                    1
                    /
                    Math.pow(1.024, (T1 - T2))
                    *
                    Cs1 * r
                    /
                    (a * (b * Cs2 * r - Co))
                    *
                    101.3
                    /
                    P;
        }catch (ArithmeticException e){
            return 0;
        }
		return SOR;
	}

	private double GsCal(double SOR, double T1){
		double EA = 0.25;
		double p = 1.2923;
		double Ow = 0.2315;
//        System.out.println("GsCal SOR : "+ SOR);
//        System.out.println("GsCal EA * p * Ow : "+ EA * p * Ow);
//        System.out.println("GsCal 273 + T1 : "+ 273 + T1);
//        System.out.println("GsCal 1 / 24 * 60 : "+ 1 / 24 * 60);
        double Gs = 0;
        try {
            Gs =
                    SOR
                    /
                    (EA * p * Ow)
                    *
                    (273 + T1)
                    /
                    273
                    *
                    1
                    /
                    (24 * 60);

        }catch (ArithmeticException  e){
            return 0;
        }



		return Gs;
	}

    public List<Map<String, Object>> getGsChartData(String selectDate, String type) {
        return preRgstDataMapper.getGsChartData(selectDate, type);
    }
    public List<Map<String, Object>> getProcsMntrgPrcsEfcData(String selectDate) {
        return preRgstDataMapper.getProcsMntrgPrcsEfcData(selectDate);
    }
    public List<Map<String, Object>> getOneDayFluxData(String selectDate) {
        return preRgstDataMapper.getOneDayFluxData(selectDate);
    }
}
