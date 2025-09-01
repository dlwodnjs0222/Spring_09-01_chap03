package spring;

import java.util.Collection;

public class MemberListPrinter {

	private MemberDAO memberDAO;
	private MemberPrinter printer;
	
	public MemberListPrinter(MemberDAO memberDAO, MemberPrinter printer) {
		this.memberDAO = memberDAO;
		this.printer = printer;
	}
	
	public void printAll() {
		Collection<Member> members = memberDAO.selectAll();
		members.forEach(m -> printer.print(m));
	}
}
