package learning.functional.function_obj;

import java.util.ArrayList;
import java.util.List;

public class FiterDemo {
    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student("Alice", 20, "Female"),
                new Student("Bob", 22, "Male"),
                new Student("Charlie", 21, "Male"),
                new Student("Dave", 23, "Female"),
                new Student("Daniel", 24, "Female")
        );
        //筛选男性学生
//        System.out.println(filter(students));
        //使用函数对象
        Lambda filter = (student)->student.getSex().equals("Male");
        System.out.println(filter0(students, filter));//行为参数化
    }

    interface Lambda{
        boolean filter(Student student);
    }

    public static List<Student> filter0(List<Student> students, Lambda lambda){
        List<Student> filteredStudents = new ArrayList<>();
        for (Student student : students){
            if(lambda.filter(student)){
                filteredStudents.add(student);
            }
        }
        return filteredStudents;
    }

    public static List<Student> filter(List<Student> students){
        List<Student> filteredStudents = new ArrayList<>();
        for (Student student : students){
            if(student.getSex().equals("Male")){
                filteredStudents.add(student);
            }
        }
        return filteredStudents;
    }

    static class Student {
        private String name;
        private int age;
        private String sex;

        public Student() {
        }

        public Student(String name, int age, String sex) {
            this.name = name;
            this.age = age;
            this.sex = sex;
        }

        /**
         * 获取
         * @return name
         */
        public String getName() {
            return name;
        }

        /**
         * 设置
         * @param name
         */
        public void setName(String name) {
            this.name = name;
        }

        /**
         * 获取
         * @return age
         */
        public int getAge() {
            return age;
        }

        /**
         * 设置
         * @param age
         */
        public void setAge(int age) {
            this.age = age;
        }

        /**
         * 获取
         * @return sex
         */
        public String getSex() {
            return sex;
        }

        /**
         * 设置
         * @param sex
         */
        public void setSex(String sex) {
            this.sex = sex;
        }

        public String toString() {
            return "Student{name = " + name + ", age = " + age + ", sex = " + sex + "}";
        }
    }
}


