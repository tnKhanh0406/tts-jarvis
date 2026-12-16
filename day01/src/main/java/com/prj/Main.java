package com.prj;

import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
//        StudentManager manager = new StudentManager();
//        manager.add(new Student("SV01", "Nguyen Van An", 8.0));
//        manager.add(new Student("SV02", "Tran Thi Binh", 4.5));
//        manager.add(new Student("SV03", "Tran Nguyen Khanh", 5.5));
//        manager.printAllStudents();
//        System.out.println(manager.removeStudent("SV03"));
//        System.out.println(manager.getStudentsByName("Tran"));

//        StudentManagerMap managerMap = new StudentManagerMap();
//        managerMap.add(new Student("SV01", "Nguyen Van An", 8.0));
//        managerMap.add(new Student("SV02", "Tran Thi Binh", 4.5));
//        managerMap.add(new Student("SV03", "Tran Nguyen Khanh", 5.5));
//        managerMap.printAllStudents();
//        System.out.println(managerMap.filterStudentsByScore(5.0));
//        System.out.println(managerMap.removeStudent("SV04"));
//        System.out.println(managerMap.getStudentsByName("Tran"));

        HashMap<Integer, String> map = new HashMap<>();
        map.put(17, "a");
        map.put(1, "a");
        map.put(2, "a");
        for(int i = 3; i < 12; i++) {
            map.put(i, "a");
        }
        System.out.println(map);
    }
}