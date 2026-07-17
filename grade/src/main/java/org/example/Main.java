package org.example;
import java.util.*;
public class Main {

  public class student(){
    public String name;
    public double avg;
    public int[] grade = new int[3];
    public char letter;
  }

  // function calculate average
  static float avrg(int[] arr){
    float avg =0.0f;
    for (int i = 0; i < arr.length; i++) {
      avg+=arr[i];
    }
    avg/= arr.length;
    return avg;
  }

  static char letter(double grade){
    if(grade >= 85){
      return 'A';
    } else if (grade >= 75) {
      return 'B';
    } else if (grade >= 65) {
      return 'C';
    } else if (grade >= 50) {
      return 'D';
    }else {
      return 'F';
    }
  }

  static void printAllStudents(String[] nameStudents){
    for (int i = 0; i < nameStudents.length ; i++) {
      System.out.println("Student number "+(i+1) + ": " + nameStudents[i]);
    }
  }

  static void printAllStudents(String[] nameStudents, int[][] grade){
    System.out.println("Name      | Subject 1     | Subject 2     | Subject 3");
    for (int i = 0; i < nameStudents.length; i++) {
      System.out.print(nameStudents[i] + "   | ");
      System.out.print(grade[i][0] + "   | ");
      System.out.print(grade[i][1] + "   | ");
      System.out.print(grade[i][2]);
    }
    System.out.println();
  }

  static void studentsPassed(char[] gradeLetter, String[] names){
    byte counter = 0;
    for (int i = 0; i < gradeLetter.length; i++) {
      if(gradeLetter[i] != 'F'){
        counter++;
        System.out.println(names[i]);
      }
    }
    System.out.println("Total students = "+counter);
  }

  static void printAllStudents(char[] letters,  String[] names){
    for (int i = 0; i < letters.length; i++) {
      System.out.println("Student number 1 name: "+names[i]+" add his grade letter: "+letters[i]);
    }
  }

  static void getStudentData(String[] names, char[] letters, int[][] grade, String name){
    boolean flag = true;
    for (int i = 0; i < names.length; i++) {
      if(names[i].equals(name)){
        flag = false;
        System.out.println("Student Found");
        System.out.println("Student name: "+name+" his letter grade is: "+letters[i]);
        for (int j = 0; j < grade[i].length; j++) {
          System.out.println("Subject "+(j+1)+": "+grade[i][j]);
        }
        break;
      }
    }
    if(flag)
      System.out.println("Student not found");
  }

  static void highest(String[] names, int[][] grade, int subjectNumber){

    for (int i = 0; i < subjectNumber; i++) {
      int max = grade[0][i];
      for (int j = 1; j < names.length; j++) {
        if(max < grade[j][i])
          max = grade[j][i];
      }

      System.out.print("Highest grade in subject number "+ (i+1) + " is "+ max + " for :");

      for (int j = 0; j < names.length; j++) {
        if(max == grade[j][i]){
          System.out.println(names[j] + " ");
        }
      }
    }
  }

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    final int numberOfStudent = 5;
    final int numberOfSubjects = 3;

    String[] names = new String[numberOfStudent];
    int[][] grade = new int[numberOfStudent][numberOfSubjects];
    boolean flag = true;
    float[] avg = new float[numberOfStudent];
    char[] letterGrade = new char[numberOfStudent];
    byte condition = 0;

    // get name for each student
    for(int i=0;i<names.length;i++){
      System.out.println("Enter student number "+(i+1)+": ");
      names[i] = scanner.nextLine();
    }

    // get grade for all student
    for (int i = 0; i < grade.length; i++) {
      for (int j = 0; j < grade[i].length; j++) {
        flag = true;
        while (flag){
          System.out.println("Enter grade of student number "+(i+1)+", subject number "+(j+1)+": ");
          grade[i][j]=scanner.nextInt();
          if(grade[i][j]>=0 && grade[i][j] <=100){
            flag = false;
          }else {
            System.out.println("Invalid grade");
            System.out.println("Please the grade must be >= 0 and <= 100");
          }
        }
      }
    }

    // calculate average for each student
    for (int i = 0; i < avg.length; i++) {
      avg[i]=avrg(grade[i]);
    }

    // calculate letter grade for each student
    for (int i = 0; i < letterGrade.length; i++) {
      letterGrade[i]=letter(avg[i]);
    }

    flag = true;
    while (flag){
      System.out.println("1. Show All Students names");
      System.out.println("2. Show All Students grades in each subject");
      System.out.println("3. Search Student by name");
      System.out.println("4. Count Passed Students");
      System.out.println("5. Show highest grade in each subject");
      System.out.println("6. Show All Students letter grade");
      System.out.println("7. exit");
      switch (condition) {
        case 1:
          printAllStudents(names);
          break;
        case 2:
          printAllStudents(names, grade);
          break;
        case 3:
          System.out.println("Enter student name: ");
          String student = scanner.nextLine();
          getStudentData(names, letterGrade, grade, student);
          break;
        case 4:
          studentsPassed(letterGrade, names);
          break;
        case 5:
          highest(names, grade, numberOfSubjects);
        case 6:
          printAllStudents(letterGrade, names);
          break;
        case 7:
          flag = false;
          break;
        default:
          System.out.println("Please enter condition between 1 to 7 only");
          break;
      }

    }

  }
}
