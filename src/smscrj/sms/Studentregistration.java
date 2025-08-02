package smscrj.sms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Studentregistration {
	static private HashMap<Integer, Student> sms=new HashMap<Integer, Student>();	
	
	void addStudent() 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Student Details");
		
		System.out.println("Enter Student Id:");
		int Id=sc.nextInt();
		
		System.out.println("enter student Semester");
		String Sem=sc.next();
		
		System.out.println("enter student name:");
		String Name =sc.next();
		
		System.out.println("Enter Student Email:");
		String Email=sc.next();
		
		System.out.println("Enter Student Contact");
		Long Contact=sc.nextLong();
		
		System.out.println("Enter Department Details");
		System.out.println("enter the Depertment Id");
		int deptId=sc.nextInt();
		System.out.println("enter dept name");
		String deptName=sc.next();
		Dept dept=new Dept(Id,deptName);
		Student std=new Student(Id, Sem, Name, Email, deptId, dept);
		if(!sms.containsKey(Id))
			sms.put(Id, std);
		else
			System.out.println("Student Already Registered");
	} 
	void removeStudent(int stdId)
	{
		
		if(sms.containsKey(stdId))
		{
			sms.remove(stdId);
		}
		else
			System.out.println("No Student by that Id");
		
	}
	Student searchstd(int stdId)
	{
		return sms.get(stdId);
	}
	void printstd()
	{
		System.out.println(sms);
	}
	List<Student>searchByDept (String dept)
	{
		List<Student> l=new ArrayList<Student>();
		for(Student st:sms.values())
		{
			if(st.getStdDept().getDeptName().equalsIgnoreCase(dept));
			l.add(st);
		}
		return l;
		
	}

	public static void main(String[] args) {
		Studentregistration s=new Studentregistration();
		Scanner in=new Scanner(System.in);
		while(true)
		{
			System.out.println("\n1 Add Student");
			System.out.println("2 Remove Student by Id");
			System.out.println("3 Search StudentBy Id");
			System.out.println("4 Print Student");
			System.out.println("5 Search department");
			System.out.println("6 Exit");
			System.out.println("Enter your Choice");
			int ch=in.nextInt();
			in.nextLine();
			switch(ch)
			{
			case 1:
			{
				s.addStudent();
				break;
				
			}
			case 2:
			{
				System.out.println("Enter student Id ");
				int Id=in.nextInt();
				s.removeStudent(Id);
				break;
			}
			case 3:
			{
			   System.out.println("Enter Student Id");
			   int Id=in.nextInt();
			   Student std=s.searchstd(Id);
			   if(std!=null)
			   {
				   System.out.println(std);
				   
			   }
			   else
				   System.out.println("No student found");
			   
			}
			case 4:
			{
				s.printstd();
				break;
			}
			case 5:
			{
				System.out.println("Enter the depertment");
				String name=in.nextLine();
				break;
			}
			case 6:
			{
				System.out.println("Do you want to Exit");
				System.exit(0);
				break;
			}
			}
		}
		

	}
  
}
