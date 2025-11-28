package com.calendar.api;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FlutterMapper {
	// 로그인 체크
	String getPwd(String id);
	// 로그인 정보
	FlutterDTO getLoginInfo(String id);
	// 프로젝트 리스트
	List<FlutterDTO> getPrjList(String id);
	// 업무리스트
	List<FlutterDTO> getPrjView(int tidx, String id);
	// 프로젝트 완료
	void prjComplete(int teamIdx);
	// 프로젝트 등록
	void prjInsert(String uId, String tName, String sDate, String eDate);
	// 프로젝트 idx 가져오기
	int prjselect(String uId);
	// 프로젝트 최소 생성자를 프로젝트와 맵핑
	void prjMapInsert(int prjSelectIdx, String uId);
	// 프로젝트 수정 데이터 
	List<FlutterDTO> prjUpdateData(int teamIdx);
	// 프로젝트 수정
	void prjUpdate(int teamIdx, String uId, String tName, String sDate, String eDate);
	// 프로젝트 삭제
	void prjDelete(int teamIdx);
	// 신규멤버추가(기존프로젝트인원제외)
	List<FlutterDTO> prjAllMember(int teamIdx);
	// 기존프로젝트인원
	List<FlutterDTO> prjMember(int teamIdx);
	// 프로젝트에 새로운 인원 추가
	void prjMemberIN(int teamIdx, String string);
	// 기존 프로젝트에서 인원 삭제
	void prjMemberOUT(int teamIdx, String memIdData);
	// 업무등록
	void workInsert(String teamIdx, String memId, String content, String hide, String alarm, String alarmDate,
			String sDate, String eDate);
	// 업무완료
	void workComplete(int workIdx);
	// 업무상세보기
	List<FlutterDTO> workDetail(int workIdx, String loginId);
	// 업무상세보기 - 리플리스트
	List<FlutterDTO> replyData(int workIdx);
	// 업무상세보기 - 리플삭제
	void replyDelete(int replyIdx);
	// 업무삭제
	void workDelete(int workIdx);
	// 업무수정
	void workUpdate(String teamIdx, String memId, String content, String hide, String alarm, String alarmDate,
			String sDate, String eDate, int workIdx);
	// 업무상세보기 - 리플등록
	void replyInsert(int workIdx, String replyComment, String loginId);

}
