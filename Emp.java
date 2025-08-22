import java.util.Scanner;

class Employee{
private Integer empNo;
private String empName;
private Double empSal;
public void setEmpNo(Integer empNo){
this.empNo = empNo;
}
public void setEmpName(String empName){
this.empName = empName;
}
public void setEmpSal(Double empSal){
this.empSal = empSal;
}
public Integer getEmpNo(){
return this.empNo;
}
public String getEmpName(){
return this.empName;
}
public Double getEmpSal(){
return this.empSal;
}
}

class Demo
{
public static void main(String  [] args)
{
Scanner scanner = new Scanner(System.in);
Employee employee = new Employee();
try{
System.out.print("Enter the No:");
Integer empNo = scanner.nextInt();
System.out.print("Enter the Name:");
String empName = scanner.next();
System.out.print("Enter the Sal:");
Double empSal = scanner.nextDouble();
employee.setEmpNo(empNo);
employee.setEmpName(empName);
employee.setEmpSal(empSal);
if(employee.getEmpSal()<0)
{
MyException myException = new MyException();
throw myException;
}
else
{
System.out.println("------------------------------------");
System.out.println("     Employee Details               ");
System.out.println("------------------------------------");
System.out.println("No is :" + employee.getEmpNo());
System.out.println("Name is :" + employee.getEmpName());
System.out.println("Sal is :" + employee.getEmpSal());
System.out.println("-------------------------------------");
}
}
catch(MyException e)
{
System.out.println(e);
}
System.out.println("All is Well");
}
}