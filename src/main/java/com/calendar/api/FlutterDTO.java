package com.calendar.api;

public class FlutterDTO {
	private int mem_idx;
	private String mem_id;
	private String mem_pwd;
	private String mem_name;
	private String mem_position;
	private String mem_depart;
	private String mem_regdate;
	private String mem_del_flag;
	
	private String loginChk;
	
	private int team_idx;
	private String team_name;
	private String team_sdate;
	private String team_edate;
	private String team_con_flag;
	private String team_regdate;
	private String team_del_flag;
	
	private int works_idx;
	private String works_comment;
	private String works_hide;
	private String works_arlam;
	private String works_arlam_date;
	private String works_arlam_conf;
	private String works_sdate;
	private String works_edate;
	private String works_fin_flag;
	private String works_del_flag;
	
	private int reply_idx;
	private String reply_comment;
	private String reply_regdate;
	
	public int getReply_idx() {
		return reply_idx;
	}
	public void setReply_idx(int reply_idx) {
		this.reply_idx = reply_idx;
	}
	public String getReply_comment() {
		return reply_comment;
	}
	public void setReply_comment(String reply_comment) {
		this.reply_comment = reply_comment;
	}
	public String getReply_regdate() {
		return reply_regdate;
	}
	public void setReply_regdate(String reply_regdate) {
		this.reply_regdate = reply_regdate;
	}
	public int getMem_idx() {
		return mem_idx;
	}
	public void setMem_idx(int mem_idx) {
		this.mem_idx = mem_idx;
	}
	public String getMem_id() {
		return mem_id;
	}
	public void setMem_id(String mem_id) {
		this.mem_id = mem_id;
	}
	public String getMem_pwd() {
		return mem_pwd;
	}
	public void setMem_pwd(String mem_pwd) {
		this.mem_pwd = mem_pwd;
	}
	public String getMem_name() {
		return mem_name;
	}
	public void setMem_name(String mem_name) {
		this.mem_name = mem_name;
	}
	public String getMem_position() {
		return mem_position;
	}
	public void setMem_position(String mem_position) {
		this.mem_position = mem_position;
	}
	public String getMem_depart() {
		return mem_depart;
	}
	public void setMem_depart(String mem_depart) {
		this.mem_depart = mem_depart;
	}
	public String getMem_regdate() {
		return mem_regdate;
	}
	public void setMem_regdate(String mem_regdate) {
		this.mem_regdate = mem_regdate;
	}
	public String getMem_del_flag() {
		return mem_del_flag;
	}
	public void setMem_del_flag(String mem_del_flag) {
		this.mem_del_flag = mem_del_flag;
	}
	public String getLoginChk() {
		return loginChk;
	}
	public void setLoginChk(String loginChk) {
		this.loginChk = loginChk;
	}
	public int getTeam_idx() {
		return team_idx;
	}
	public void setTeam_idx(int team_idx) {
		this.team_idx = team_idx;
	}
	public String getTeam_name() {
		return team_name;
	}
	public void setTeam_name(String team_name) {
		this.team_name = team_name;
	}
	public String getTeam_sdate() {
		return team_sdate;
	}
	public void setTeam_sdate(String team_sdate) {
		this.team_sdate = team_sdate;
	}
	public String getTeam_edate() {
		return team_edate;
	}
	public void setTeam_edate(String team_edate) {
		this.team_edate = team_edate;
	}
	public String getTeam_con_flag() {
		return team_con_flag;
	}
	public void setTeam_con_flag(String team_con_flag) {
		this.team_con_flag = team_con_flag;
	}
	public String getTeam_regdate() {
		return team_regdate;
	}
	public void setTeam_regdate(String team_regdate) {
		this.team_regdate = team_regdate;
	}
	public String getTeam_del_flag() {
		return team_del_flag;
	}
	public void setTeam_del_flag(String team_del_flag) {
		this.team_del_flag = team_del_flag;
	}
	public int getWorks_idx() {
		return works_idx;
	}
	public void setWorks_idx(int works_idx) {
		this.works_idx = works_idx;
	}
	public String getWorks_comment() {
		return works_comment;
	}
	public void setWorks_comment(String works_comment) {
		this.works_comment = works_comment;
	}
	public String getWorks_hide() {
		return works_hide;
	}
	public void setWorks_hide(String works_hide) {
		this.works_hide = works_hide;
	}
	public String getWorks_arlam() {
		return works_arlam;
	}
	public void setWorks_arlam(String works_arlam) {
		this.works_arlam = works_arlam;
	}
	public String getWorks_arlam_date() {
		return works_arlam_date;
	}
	public void setWorks_alram_date(String works_arlam_date) {
		this.works_arlam_date = works_arlam_date;
	}
	public String getWorks_arlam_conf() {
		return works_arlam_conf;
	}
	public void setWorks_arlam_conf(String works_arlam_conf) {
		this.works_arlam_conf = works_arlam_conf;
	}
	public String getWorks_sdate() {
		return works_sdate;
	}
	public void setWorks_sdate(String works_sdate) {
		this.works_sdate = works_sdate;
	}
	public String getWorks_edate() {
		return works_edate;
	}
	public void setWorks_edate(String works_edate) {
		this.works_edate = works_edate;
	}
	public String getWorks_fin_flag() {
		return works_fin_flag;
	}
	public void setWorks_fin_flag(String works_fin_flag) {
		this.works_fin_flag = works_fin_flag;
	}
	public String getWorks_del_flag() {
		return works_del_flag;
	}
	public void setWorks_del_flag(String works_del_flag) {
		this.works_del_flag = works_del_flag;
	}
	
	public FlutterDTO() {}
	public FlutterDTO(int mem_idx, String mem_id, String mem_pwd, String mem_name, String mem_position,
			String mem_depart, String mem_regdate, String mem_del_flag, String loginChk, int team_idx, String team_name,
			String team_sdate, String team_edate, String team_con_flag, String team_regdate, String team_del_flag,
			int works_idx, String works_comment, String works_hide, String works_arlam, String works_arlam_date,
			String works_arlam_conf, String works_sdate, String works_edate, String works_fin_flag,
			String works_del_flag, int reply_idx, String reply_comment, String reply_regdate) {
		super();
		this.mem_idx = mem_idx;
		this.mem_id = mem_id;
		this.mem_pwd = mem_pwd;
		this.mem_name = mem_name;
		this.mem_position = mem_position;
		this.mem_depart = mem_depart;
		this.mem_regdate = mem_regdate;
		this.mem_del_flag = mem_del_flag;
		this.loginChk = loginChk;
		this.team_idx = team_idx;
		this.team_name = team_name;
		this.team_sdate = team_sdate;
		this.team_edate = team_edate;
		this.team_con_flag = team_con_flag;
		this.team_regdate = team_regdate;
		this.team_del_flag = team_del_flag;
		this.works_idx = works_idx;
		this.works_comment = works_comment;
		this.works_hide = works_hide;
		this.works_arlam = works_arlam;
		this.works_arlam_date = works_arlam_date;
		this.works_arlam_conf = works_arlam_conf;
		this.works_sdate = works_sdate;
		this.works_edate = works_edate;
		this.works_fin_flag = works_fin_flag;
		this.works_del_flag = works_del_flag;
		this.reply_idx = reply_idx;
		this.reply_comment = reply_comment;
		this.reply_regdate = reply_regdate;
	}
	@Override
	public String toString() {
		return "FlutterDTO [mem_idx=" + mem_idx + ", mem_id=" + mem_id + ", mem_pwd=" + mem_pwd + ", mem_name="
				+ mem_name + ", mem_position=" + mem_position + ", mem_depart=" + mem_depart + ", mem_regdate="
				+ mem_regdate + ", mem_del_flag=" + mem_del_flag + ", loginChk=" + loginChk + ", team_idx=" + team_idx
				+ ", team_name=" + team_name + ", team_sdate=" + team_sdate + ", team_edate=" + team_edate
				+ ", team_con_flag=" + team_con_flag + ", team_regdate=" + team_regdate + ", team_del_flag="
				+ team_del_flag + ", works_idx=" + works_idx + ", works_comment=" + works_comment + ", works_hide="
				+ works_hide + ", works_arlam=" + works_arlam + ", works_alram_date=" + works_arlam_date
				+ ", works_arlam_conf=" + works_arlam_conf + ", works_sdate=" + works_sdate + ", works_edate="
				+ works_edate + ", works_fin_flag=" + works_fin_flag + ", works_del_flag=" + works_del_flag
				+ ", reply_idx=" + reply_idx + ", reply_comment=" + reply_comment + ", reply_regdate=" + reply_regdate
				+ "]";
	}
	
	
}
