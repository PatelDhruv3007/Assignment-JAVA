package com.inheritence;

class ParentCompany{
	void position(){
		System.out.println("I handle the all the company");
	}
}
class Company extends ParentCompany{
	
	void position(){
		System.out.println("i am the manager of these comapany");
	}
}
class Departmenthead extends ParentCompany{
	void position(){
		System.out.println("I am the head of the department");
	}
}

public class RuntimePolymorphisn {


		public static void main(String[] args) {
			ParentCompany p1 = new Company();
			ParentCompany p2 = new Departmenthead();
			
			p1.position();
			p2.position();
			
		}
		

}
