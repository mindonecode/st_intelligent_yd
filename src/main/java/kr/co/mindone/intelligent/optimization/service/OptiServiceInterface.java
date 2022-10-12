package kr.co.mindone.intelligent.optimization.service;

import kr.co.mindone.intelligent.optimization.vo.HmiMchnVo;

import java.util.List;

public interface OptiServiceInterface<T> {
	int callBackInsert(List<T> insertObjs,String sheetName);
}
