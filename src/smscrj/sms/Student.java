package smscrj.sms;

public class Student {
	private int stdId;
	private String stdSem;
	private String stdName;
	private String stdEmail;
	private long stdContact;
	private Dept stdDept;
	
	public Student(int stdId, String stdSem, String stdName, String stdEmail, long stdContact, Dept stdDept) {
		super();
		this.stdId = stdId;
		this.stdSem = stdSem;
		this.stdName = stdName;
		this.stdEmail = stdEmail;
		this.stdContact = stdContact;
		this.stdDept = stdDept;
	}

	@Override
	public String toString() {
		return "Student [stdId=" + stdId + ", stdSem=" + stdSem + ", stdName=" + stdName + ", stdEmail=" + stdEmail
				+ ", stdContact=" + stdContact + ", stdDept=" + stdDept + "]";
	}

	public int getStdId() {
		return stdId;
	}

	public String getStdSem() {
		return stdSem;
	}

	public String getStdName() {
		return stdName;
	}

	public String getStdEmail() {
		return stdEmail;
	}

	public long getStdContact() {
		return stdContact;
	}

	public Dept getStdDept() {
		return stdDept;
	}
	
	
	}


