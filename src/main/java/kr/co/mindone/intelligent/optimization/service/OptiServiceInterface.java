package kr.co.mindone.intelligent.optimization.service;

import java.util.List;

public interface OptiServiceInterface<T> {
	int callBackInsert(List<T> insertObjs,String sheetName);
}
