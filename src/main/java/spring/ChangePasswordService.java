package spring;

public class ChangePasswordService {
	
	private MemberDAO memberDAO;
	
	public void changePassword(String email, String oldpwd, String newpwd) {
		Member member = memberDAO.selectByEmail(email);
		if (member == null) {
			throw new MemberNotFoundExecption();
		}
		member.changePassword(oldpwd, newpwd);
		memberDAO.update(member);
	}

	public void setMemberDAO(MemberDAO memberDAO) {
		this.memberDAO = memberDAO;
	}
	
}
