package com.calendar.api;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class FlutterController {
	@Autowired
	private FlutterMapper fluttermapper;

	@GetMapping("/api/Login/{id}/{pwd}")
	@ResponseBody
	public ResponseEntity<Map<String, FlutterDTO>> Login(
			@PathVariable("id") String id, @PathVariable("pwd") String pwd){
		System.out.println("========== Login 진입 ==========");
		System.out.println("login-id : " + id);
		System.out.println("login-pwd : " + pwd);
		
		int cost = 11;
		String salt = FlutterBCrypt.gensalt(cost);
		// 입력된 PWD 를 BCrypt로 변환
		String enPwd = FlutterBCrypt.hashpw(pwd, salt);
		
		String getPwd = fluttermapper.getPwd(id);
		
		String loginState = "false";
		FlutterDTO target = new FlutterDTO();
		
		if(getPwd != null) {
			boolean pwdChk = FlutterBCrypt.checkpw(pwd, getPwd);	// 입력 , DB
			if(pwdChk == true) {
				loginState = "true";
				target = fluttermapper.getLoginInfo(id);
				target.setLoginChk(loginState);
			}
			target.setLoginChk(loginState);
		}
		Map<String, FlutterDTO> response = Map.of("LoginInfo",target);
		//response = Map.of("LoginChk1",LoginChk);
		
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/api/PrjList/{id}")
	@ResponseBody
	public ResponseEntity<Map<String, List<FlutterDTO>>> PrjList(@PathVariable("id") String id){
		System.out.println("========== PrjList 진입 ==========");
		System.out.println("PrjList - id : " + id);
		
		//String prjState = "NO";
		Map<String, List<FlutterDTO>> response = null;
		
		List<FlutterDTO> prjList = fluttermapper.getPrjList(id);
		if(prjList.size() > 0) {
			//prjState = "YES";
//			response = Map.of("prjState",prjState,"prjList",prjList);
			response = Map.of("prjList",prjList);
		}else {
			//prjState = "NO";
//			response = Map.of("prjState",prjState,"prjList",prjList);
			response = Map.of("prjList",prjList);
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/api/PrjView/{tidx}/{id}")
	@ResponseBody
	public ResponseEntity<Map<String, List<FlutterDTO>>> PrjView(
			@PathVariable("tidx") int tidx, @PathVariable("id") String id){
		System.out.println("========== PrjView 진입 ==========");
		System.out.println("tidx : " + tidx);
		System.out.println("id : " + id);
		
		//String prjState = "NO";
		Map<String, List<FlutterDTO>> response = null;
		
		List<FlutterDTO> prjView = fluttermapper.getPrjView(tidx,id);
		if(prjView.size() > 0) {
			//prjState = "YES";
//			response = Map.of("prjState",prjState,"prjList",prjList);
			response = Map.of("prjList",prjView);
		}else {
			//prjState = "NO";
//			response = Map.of("prjState",prjState,"prjList",prjList);
			response = Map.of("prjList",prjView);
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/api/PrjComplete/{teamIdx}")
	@ResponseBody
	public ResponseEntity<String> PrjComplete(
			@PathVariable("teamIdx") int teamIdx){
		System.out.println("========== PrjComplete 진입 ==========");
		System.out.println("teamIdx : "+teamIdx);
		
		fluttermapper.prjComplete(teamIdx);
		
		return ResponseEntity.status(HttpStatus.OK).body(null);
	}
	
	@GetMapping("/api/PrjInsert/{uId}/{tName}/{sDate}/{eDate}")
	@ResponseBody
	public ResponseEntity<String> PrjInsert(
			@PathVariable("uId") String uId, @PathVariable("tName") String tName,
			@PathVariable("sDate") String sDate, @PathVariable("eDate") String eDate){
		System.out.println("========== PrjInsert 진입 ==========");
		System.out.println("uId : "+uId);
		System.out.println("tName : "+tName);
		System.out.println("sDate : "+sDate);
		System.out.println("eDate : "+eDate);
		
		fluttermapper.prjInsert(uId, tName, sDate, eDate);
		int prjSelectIdx = fluttermapper.prjselect(uId);
		System.out.println("prjSelectIdx : "+prjSelectIdx);
		fluttermapper.prjMapInsert(prjSelectIdx, uId);
		
		return ResponseEntity.status(HttpStatus.OK).body(null);
	}
	
	@GetMapping("/api/PrjUpdateData/{teamIdx}")
	@ResponseBody
	public ResponseEntity<Map<String, List<FlutterDTO>>> PrjUpdateData(
			@PathVariable("teamIdx") int teamIdx){
		System.out.println("========== PrjUpdateData 진입 ==========");
		System.out.println("teamIdx : "+teamIdx);
		
		
		Map<String, List<FlutterDTO>> response = null;
		
		List<FlutterDTO> prjUpdateData = fluttermapper.prjUpdateData(teamIdx);
		System.out.println(prjUpdateData);
		if(prjUpdateData.size() > 0) {
			response = Map.of("prjList",prjUpdateData);
		}else {
			response = Map.of("prjList",prjUpdateData);
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/api/PrjUpdate/{teamIdx}/{uId}/{tName}/{sDate}/{eDate}")
	@ResponseBody
	public ResponseEntity<String> PrjUpdate(
			@PathVariable("teamIdx") int teamIdx,
			@PathVariable("uId") String uId, @PathVariable("tName") String tName,
			@PathVariable("sDate") String sDate, @PathVariable("eDate") String eDate){
		System.out.println("========== PrjUpdate 진입 ==========");
		System.out.println("teamIdx : "+teamIdx);
		System.out.println("teamIdx : "+uId);
		System.out.println("tName : "+tName);
		System.out.println("sDate : "+sDate);
		System.out.println("eDate : "+eDate);
		
		fluttermapper.prjUpdate(teamIdx, uId, tName, sDate, eDate);
//		int prjSelectIdx = fluttermapper.prjselect(uId);
//		System.out.println("prjSelectIdx : "+prjSelectIdx);
//		fluttermapper.prjMapInsert(prjSelectIdx, uId);
		
		return ResponseEntity.status(HttpStatus.OK).body(null);
	}
	
	@GetMapping("/api/PrjDelete/{teamIdx}")
	@ResponseBody
	public ResponseEntity<String> PrjDelete(
			@PathVariable("teamIdx") int teamIdx){
		System.out.println("========== PrjDelete 진입 ==========");
		System.out.println("teamIdx : "+teamIdx);
		
		fluttermapper.prjDelete(teamIdx);
		
		return ResponseEntity.status(HttpStatus.OK).body(null);
	}
	
	@GetMapping("/api/PrjAllMember/{teamIdx}")
	@ResponseBody
	public ResponseEntity<Map<String, List<FlutterDTO>>> PrjAllMember(
			@PathVariable("teamIdx") int teamIdx){
		System.out.println("========== PrjAllMember 진입 ==========");
		System.out.println("teamIdx : "+teamIdx);
		
		Map<String, List<FlutterDTO>> response = null;
		List<FlutterDTO> PrjAllMemberData = fluttermapper.prjAllMember(teamIdx);
		System.out.println(PrjAllMemberData);
		
		if(PrjAllMemberData.size() > 0) {
			response = Map.of("prjList",PrjAllMemberData);
		}else {
			response = Map.of("prjList",PrjAllMemberData);
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/api/PrjMember/{teamIdx}")
	@ResponseBody
	public ResponseEntity<Map<String, List<FlutterDTO>>> PrjMember(
			@PathVariable("teamIdx") int teamIdx){
		System.out.println("========== PrjMember 진입 ==========");
		System.out.println("teamIdx : "+teamIdx);
		
		Map<String, List<FlutterDTO>> response = null;
		List<FlutterDTO> PrjMemberData = fluttermapper.prjMember(teamIdx);
		System.out.println(PrjMemberData);
		
		if(PrjMemberData.size() > 0) {
			response = Map.of("prjList",PrjMemberData);
		}else {
			response = Map.of("prjList",PrjMemberData);
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/api/PrjMemberUpdate/{teamIdx}/{UpValue}/{MemIdData}")
	@ResponseBody
	public ResponseEntity<Map<String, List<FlutterDTO>>> PrjMemberUpdate(
			@PathVariable("teamIdx") int teamIdx,@PathVariable("UpValue") String UpValue,
			@PathVariable("MemIdData") String MemIdData){
		System.out.println("========== PrjMemberUpdate 진입 ==========");
		System.out.println("teamIdx : "+teamIdx);
		System.out.println("UpValue : "+UpValue);
		System.out.println("MemIdData : "+MemIdData);
		
		if(UpValue.equals("memberAll")) {
			if(MemIdData.contains(",")) {
				String idData[] = MemIdData.split(",");
				System.out.println(idData.length);
				for(int i=0; idData.length>i; i++) {
					fluttermapper.prjMemberIN(teamIdx,idData[i]);
				}
			}else {
				fluttermapper.prjMemberIN(teamIdx,MemIdData);
			}
			
			//fluttermapper.prjMemberIN(teamIdx);

		
		}else if(UpValue.equals("memberPerson")) {
			String memId = "";
			if(MemIdData.contains(",")) {
				String idData[] = MemIdData.split(",");
				System.out.println(idData.length);
				for(int i=0; idData.length>i; i++) {
					if(idData.length -1 == i) {
						memId += "'"+idData[i]+"'";
					}else {
						memId += "'"+idData[i]+"',";
					}
				}
				System.out.println(memId);
			}else {
				memId = "'"+MemIdData+"'";
			}
			fluttermapper.prjMemberOUT(teamIdx,memId);
			
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(null);
	}
	
	@GetMapping("/api/WorkInsert/{teamIdx}/{memId}/{Content}/{Hide}/{Alarm}/{alarmDate}/{sDate}/{eDate}")
	@ResponseBody
	public ResponseEntity<String> WorkInsert(
			@PathVariable("teamIdx") String teamIdx, @PathVariable("memId") String memId,
			@PathVariable("Content") String Content, @PathVariable("Hide") String Hide,
			@PathVariable("Alarm") String Alarm, @PathVariable("alarmDate") String alarmDate,
			@PathVariable("sDate") String sDate, @PathVariable("eDate") String eDate){
		System.out.println("========== WorkInsert 진입 ==========");
		System.out.println("teamIdx : "+teamIdx);
		System.out.println("memId : "+ memId);
		System.out.println("Content : "+Content);
		System.out.println("Hide : "+Hide);
		System.out.println("Alarm : "+Alarm);
		System.out.println("alarmDate : "+alarmDate);
		System.out.println("sDate : "+sDate);
		System.out.println("eDate : "+eDate);
		
		if(alarmDate.equals("NULL")) {
			alarmDate = null;
			System.out.println("alarmDate : "+alarmDate);
		}
		
		fluttermapper.workInsert(teamIdx, memId, Content, Hide, Alarm, alarmDate, sDate, eDate);
		
		return ResponseEntity.status(HttpStatus.OK).body(null);
	}
	
	@GetMapping("/api/WorkUpdate/{teamIdx}/{memId}/{Content}/{Hide}/{Alarm}/{alarmDate}/{sDate}/{eDate}/{workIdx}")
	@ResponseBody
	public ResponseEntity<String> WorkUpdate(
			@PathVariable("teamIdx") String teamIdx, @PathVariable("memId") String memId,
			@PathVariable("Content") String Content, @PathVariable("Hide") String Hide,
			@PathVariable("Alarm") String Alarm, @PathVariable("alarmDate") String alarmDate,
			@PathVariable("sDate") String sDate, @PathVariable("eDate") String eDate,
			@PathVariable("workIdx") int workIdx){
		System.out.println("========== WorkUpdate 진입 ==========");
		System.out.println("teamIdx : "+teamIdx);
		System.out.println("memId : "+ memId);
		System.out.println("Content : "+Content);
		System.out.println("Hide : "+Hide);
		System.out.println("Alarm : "+Alarm);
		System.out.println("alarmDate : "+alarmDate);
		System.out.println("sDate : "+sDate);
		System.out.println("eDate : "+eDate);
		System.out.println("workIdx : "+workIdx);
		
		if(alarmDate.equals("NULL")) {
			alarmDate = null;
			System.out.println("alarmDate : "+alarmDate);
		}
		
		fluttermapper.workUpdate(teamIdx, memId, Content, Hide, Alarm, alarmDate, sDate, eDate, workIdx);
		
		return ResponseEntity.status(HttpStatus.OK).body(null);
	}
	
	@GetMapping("/api/WorkComplete/{workIdx}")
	@ResponseBody
	public ResponseEntity<String> WorkComplete(
			@PathVariable("workIdx") int workIdx){
		System.out.println("========== WorkComplete 진입 ==========");
		System.out.println("workIdx : "+workIdx);
		
		fluttermapper.workComplete(workIdx);
		
		return ResponseEntity.status(HttpStatus.OK).body(null);
	}
	
	@GetMapping("/api/WorkDelete/{workIdx}")
	@ResponseBody
	public ResponseEntity<String> WorkDelete(
			@PathVariable("workIdx") int workIdx){
		System.out.println("========== WorkDelete 진입 ==========");
		System.out.println("workIdx : "+workIdx);
		
		fluttermapper.workDelete(workIdx);
		
		return ResponseEntity.status(HttpStatus.OK).body(null);
	}
	
	@GetMapping("/api/PrjDetail/{workIdx}/{loginId}")
	@ResponseBody
	public ResponseEntity<Map<String, List<FlutterDTO>>> PrjDetail(
			@PathVariable("workIdx") int workIdx, @PathVariable("loginId") String loginId){
		System.out.println("========== PrjDetail 진입 ==========");
		System.out.println("workIdx : "+workIdx);
		System.out.println("loginId : "+loginId);
		
		Map<String, List<FlutterDTO>> response = null;
		
		List<FlutterDTO> WorkDetailData = fluttermapper.workDetail(workIdx,loginId);
		if(WorkDetailData.size() > 0) {
			response = Map.of("prjList",WorkDetailData);
		}else {
			response = Map.of("prjList",WorkDetailData);
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/api/ReplyList/{workIdx}")
	@ResponseBody
	public ResponseEntity<Map<String, List<FlutterDTO>>> ReplyList(
			@PathVariable("workIdx") int workIdx){
		System.out.println("========== ReplyList 진입 ==========");
		System.out.println("workIdx : "+workIdx);
		
		Map<String, List<FlutterDTO>> response = null;
		
		List<FlutterDTO> ReplyList = fluttermapper.replyData(workIdx);
		if(ReplyList.size() > 0) {
			response = Map.of("replyList",ReplyList);
		}else {
			response = Map.of("replyList",ReplyList);
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/api/ReplyDelete/{replyIdx}")
	@ResponseBody
	public ResponseEntity<String> ReplyDelete(
			@PathVariable("replyIdx") int replyIdx){
		System.out.println("========== ReplyDelete 진입 ==========");
		System.out.println("replyIdx : "+replyIdx);
		
		fluttermapper.replyDelete(replyIdx);
		
		return ResponseEntity.status(HttpStatus.OK).body(null);
	}
	
	@GetMapping("/api/ReplyInsert/{workIdx}/{replyComment}/{loginId}")
	@ResponseBody
	public ResponseEntity<String> ReplyInsert(
			@PathVariable("workIdx") int workIdx, @PathVariable("replyComment") String replyComment,
			@PathVariable("loginId") String loginId){
		System.out.println("========== ReplyInsert 진입 ==========");
		System.out.println("workIdx : "+workIdx);
		System.out.println("replyComment : "+replyComment);
		System.out.println("loginId : "+loginId);
		
		fluttermapper.replyInsert(workIdx, replyComment, loginId);
		
		return ResponseEntity.status(HttpStatus.OK).body(null);
	}
	
}
