import java.util.Scanner;

class StudentManager{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        int[] studentScores=new int[5];
        String[] studentNames=new String[5];
        System.out.println("Welcome to the student manager");
        System.out.println("Enter 1 to add a student");
        System.out.println("Enter 2 to view all students");
        System.out.println("Enter 3 to find the average");
        System.out.println("Enter 4 to find the highest and lowest");
        System.out.println("enter 0 to quit");
        int count=0;
        boolean running=true;
        while(running){
        System.out.print("pick a number now ");
        int menu ;
        while (true){
            if (scanner.hasNextInt()){
                menu=scanner.nextInt();
                scanner.nextLine();
                break;
            }else{
                System.out.print("enter a valid number");
                scanner.next();
            }

        }
        int performAction=switch (menu){
            case 1 ->{
                // to add student
                if (count>=studentNames.length){
                    System.out.println("you have reached the maximum number of students");
                    yield 0;
                }
                System.out.println("enter the student name");
                String name =scanner.nextLine();
                studentNames[count]=name;
                System.out.println("eneter the score");
                int score=scanner.nextInt();
                studentScores[count]=score;
                scanner.nextLine();
                count++;
                yield 1;
            }
            case 2 ->{
                System.out.println("Students names   |  Student Scores");
                System.out.println("----------------------------------");
                for(int i=0;i<studentNames.length;i++){
                    System.out.printf("     %s        |       %d \n", studentNames[i],studentScores[i]);
                }
                yield 2;
            }
            case 3->{
                int sum=0;
                for(int i=0;i<studentScores.length;i++){
                    sum +=studentScores[i];
                }
                double averageScore=(double)sum/studentScores.length;
                System.out.println("the average score is "+ averageScore                );
                yield 3;
            }
            case 4 ->{
                int highestScore=0;
                int lowestScore=0;
                for(int i=0;i<studentScores.length;i++){
                    if (studentScores[i]>highestScore){
                        highestScore=studentScores[i];
                    }
                    if (studentScores[i]<lowestScore){
                        lowestScore=studentScores[i];
                    }
                }
                System.out.println("the highest score is "+ highestScore);
                System.out.println("the lowest score is "+ lowestScore);
                yield 4;
            }
            case 5 ->{
                for (int i=0;i<studentNames.length;i++){
                    if (studentScores[i]>=90){
                        System.out.println(studentNames[i]+" has an A");
                    }else if (studentScores[i]>=80){
                        System.out.println(studentNames[i]+" has a B");
                    }else if (studentScores[i]>=70){
                        System.out.println(studentNames[i]+" has a C");
                    }else if (studentScores[i]>=60){
                        System.out.println(studentNames[i]+" has a D");
                    }else if(studentScores[i]>=50){
                        System.out.println(studentNames[i]+" has an E");
                    }else{
                        System.out.println(studentNames[i]+" has an F");
                }
            }
                yield 5;
            }
            case 0 ->{
                System.out.println("quiting the program ...");
                running=false;
                yield 0;

            }
            
            default -> -1;
        };
        if (performAction < 0){
            System.out.println("invalid input,please try again");
        
        }
        
        }
    }
}