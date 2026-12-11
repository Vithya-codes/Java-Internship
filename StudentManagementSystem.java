import java.util.*;
import java.io.*;
class DuplicateStudentException extends java.lang.Exception{
    DuplicateStudentException(String message){
        super(message);
    }
}
class StudentManagementSystem{
    public static void main(String[] args){
        ArrayList<String> students=new ArrayList<>();
        students.add("Priya");
        students.add("Anu");
        students.add("Riya");
        students.add("Diya");
        students.add("Liya");
        System.out.print("Student Names:");
        for(String s:students){
            System.out.println(s);
        }
        HashMap<Integer,String> studentDetails=new HashMap<>();
        studentDetails.put(101,"Priya");
        studentDetails.put(102,"Anu");
        studentDetails.put(103,"Riya");
        studentDetails.put(104,"Diya");
        studentDetails.put(105,"Liya");
        for(Integer key: studentDetails.keySet()){
            System.out.println(key+":"+studentDetails.get(key));
        }
        try {
             addStudent(studentDetails, 101, "Kavya");
        } catch (DuplicateStudentException e) {
            System.out.println(e.getMessage());
        }
         try {
             addStudent(studentDetails, 106, "Kavya");
        } catch (DuplicateStudentException e) {
            System.out.println(e.getMessage());
        }
       
        saveStudents(studentDetails);
        readStudents();
    }
        static  void addStudent(HashMap<Integer,String> studentDetails, int regNo,String name) throws DuplicateStudentException{
             if(studentDetails.containsKey(regNo)){
                throw new DuplicateStudentException("Student already exists");
             }
        
             else{
                studentDetails.put(regNo,name);
                System.out.println("Student added successfully");
            }
        }
        static void saveStudents(HashMap<Integer,String> studentDetails){
            try{
                BufferedWriter bw=new BufferedWriter(new FileWriter("students.txt"));
               for(Integer key : studentDetails.keySet()){
                     bw.write(key + "," + studentDetails.get(key));
                     bw.newLine();
               }
               bw.close();
               System.out.println("Student details saved successfully");
            }
            catch(IOException e){
                System.out.println(e.getMessage());
            }
            }
        static void readStudents(){
            try{
                BufferedReader br=new BufferedReader(new FileReader("students.txt"));
                String line;
                while((line=br.readLine())!=null){
                    System.out.println(line);
                    
                }
            br.close();   
        }
            catch(IOException e){
                System.out.println(e.getMessage());
            }
             
        }

        }
    

