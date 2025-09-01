package main;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.DuplicateFormatFlagsException;

//import org.apache.catalina.core.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//import assembler.Assembler;
import config.AppCtx;
import spring.ChangePasswordService;
import spring.MemberListPrinter;
import spring.MemberNotFoundExecption;
import spring.MemberRegisterService;
import spring.RegisterRequest;
import spring.WrongIdPasswordEexction;

public class MainForSpring {

	private static AnnotationConfigApplicationContext ctx = null;
	
	public static void main(String[] args) throws IOException {
		ctx = new AnnotationConfigApplicationContext(AppCtx.class);
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
		while (true) {
			System.out.println("명령어 입력: ");
			String commend = reader.readLine();
			
			if (commend.equalsIgnoreCase("exit")) {
				System.out.println("종료");
				break;
			}
			
			if (commend.startsWith("new ")) {
				processNewCommand(commend.split(" "));
				continue;
			} else if (commend.startsWith("change ")) {
				processChangeCommand(commend.split(" "));
				continue;
			} else if (commend.startsWith("list")) {
				processListCommand();
				continue;
			}
			
			prinHelp();
		}
	}
	

//	private static Assembler assembler = new Assembler();

	private static void processNewCommand(String[] arg) {
		if (arg.length != 5) {
			prinHelp();
			return;
		}
		
		
		
		MemberRegisterService regSvc = ctx.getBean("memberRegSvc", MemberRegisterService.class);
		RegisterRequest req = new RegisterRequest();
		req.setEmail(arg[1]);
		req.setName(arg[2]);
		req.setPassword(arg[3]);
		req.setConfirmPassword(arg[4]);
		
		if(!req.isPasswordEqualToConfirmPassword()) {
			System.out.println("암호와 확인이 일치하지 않음");
			return;
		}
		try {
			regSvc.regist(req);
			System.out.println("등록함");
		} catch (DuplicateFormatFlagsException e) {
			System.out.println("이미 존재하는 이메일");
		}
	}
	
	private static void processChangeCommand(String[] arg) {
		if (arg.length != 4) {
			prinHelp();
			return;
		}
		
		ChangePasswordService changePwdSvc = 
				ctx.getBean("changePwdSvc", ChangePasswordService.class);
		try {
			changePwdSvc.changePassword(arg[1], arg[2], arg[3]);
			System.out.println("암호 변경");
		} catch (MemberNotFoundExecption e) {
			System.out.println("존재하지 않는 이메일");
		} catch (WrongIdPasswordEexction e) {
			System.out.println("이메일과 암호가 일치하지 않음");
		}
	}
	
	private static void prinHelp() {
		System.out.println();
		System.out.println("잘못된 명령");
		System.out.println("명령어 사용법: ");
		System.out.println("new 이메일 이름 암호 암호확인");
		System.out.println("change 이메일 현재암호 변경암호");
		System.out.println("list 회원 목록");
		System.out.println();
	}
	
	private static void processListCommand() {
		MemberListPrinter listPrinter = ctx.getBean("listPrinter", MemberListPrinter.class);
		listPrinter.printAll();
	}

}
