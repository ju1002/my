package magazine.model.vo;

import java.sql.Date;

public class Manager {
	
//			MANAGER_NO NUMBER PRIMARY KEY, --관리자 식별 번호
//			MANAGER_ID VARCHAR2(100) UNIQUE NOT NULL,--관리자 아이디
//			MANAGER_PWD VARCHAR2(100) NOT NULL,--관리자 비번
//			MANAGER_NAME VARCHAR2(100) NOT NULL,--관리자 이름
//			PHONE VARCHAR2(30) NOT NULL,--관리자 폰번
//			EMAIL VARCHAR2(100) NOT NULL,--관리자 이메일
//			ADDRESS VARCHAR2(300) NOT NULL,--관리자 주소
//			ENROLLDATE DATE DEFAULT SYSDATE,--로그인 한 시점
//			MODIFYDATE DATE DEFAULT SYSDATE,--수정 한 날짜
//			STATUS CHAR(1) DEFAULT 'Y' CHECK(STATUS IN ('Y','N'))
	private Long managerNumber;
	private String managerId;
	private String managerPwd;
	private String managerName;
	private String phone;
	private String email;
	private String address;
	private Date enrollDate;
	private Date modifyDate;
	private String status;
	
	public Manager() {
		super();
	}

	public Manager(Long managerNumber, String managerId, String managerPwd, String managerName, String phone,
			String email, String address, Date enrollDate, Date modifyDate, String status) {
		super();
		this.managerNumber = managerNumber;
		this.managerId = managerId;
		this.managerPwd = managerPwd;
		this.managerName = managerName;
		this.phone = phone;
		this.email = email;
		this.address = address;
		this.enrollDate = enrollDate;
		this.modifyDate = modifyDate;
		this.status = status;
	}

	public Long getManagerNumber() {
		return managerNumber;
	}

	public void setManagerNumber(Long managerNumber) {
		this.managerNumber = managerNumber;
	}

	public String getManagerId() {
		return managerId;
	}

	public void setManagerId(String managerId) {
		this.managerId = managerId;
	}

	public String getManagerPwd() {
		return managerPwd;
	}

	public void setManagerPwd(String managerPwd) {
		this.managerPwd = managerPwd;
	}

	public String getManagerName() {
		return managerName;
	}

	public void setManagerName(String managerName) {
		this.managerName = managerName;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Date getEnrollDate() {
		return enrollDate;
	}

	public void setEnrollDate(Date enrollDate) {
		this.enrollDate = enrollDate;
	}

	public Date getModifyDate() {
		return modifyDate;
	}

	public void setModifyDate(Date modifyDate) {
		this.modifyDate = modifyDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "MagazineVO [managerNumber=" + managerNumber + ", managerId=" + managerId + ", managerPwd=" + managerPwd
				+ ", managerName=" + managerName + ", phone=" + phone + ", email=" + email + ", address=" + address
				+ ", enrollDate=" + enrollDate + ", modifyDate=" + modifyDate + ", status=" + status + "]";
	}	
	
	
}
