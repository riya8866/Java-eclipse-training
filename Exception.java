class MyException extends RuntimeException 
{
    public String toString(){
        return getClass().getName()+"Salary must be positive";
    }
}
//anonious object-->unnamed object