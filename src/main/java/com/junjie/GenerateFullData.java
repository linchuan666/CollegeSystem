package com.junjie;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class GenerateFullData {

    private static final int STUDENT_COUNT = 5000;
    private static final int TEACHER_COUNT = 60;
    private static final int COURSE_COUNT = 80;
    private static final double CROSS_TEACH_RATIO = 0.3;
    private static final int MIN_COURSES = 10;
    private static final int MAX_COURSES = 14;
    private static final double FAIL_RATE = 0.10;
    private static final double EXCELLENT_RATE = 0.18;

    private static final String[][] COLLEGES = {
            {"计算机学院", "CS"}, {"数学学院", "MATH"}, {"外国语学院", "FL"},
            {"经济管理学院", "EM"}, {"艺术学院", "ART"}, {"建筑工程学院", "CE"}
    };
    private static final String[] TITLES = {"教授", "副教授", "讲师", "助教"};
    private static final String[][] PROFESSIONAL = {
            {"数据结构", "CS301"}, {"操作系统", "CS302"}, {"计算机网络", "CS303"},
            {"数据库原理", "CS304"}, {"软件工程", "CS305"}, {"算法设计", "CS306"},
            {"数学分析", "MATH101"}, {"高等代数", "MATH102"}, {"概率论", "MATH103"},
            {"统计学", "MATH104"}, {"运筹学", "MATH105"}, {"数值分析", "MATH106"},
            {"英语精读", "FL201"}, {"英语听力", "FL202"}, {"英语写作", "FL203"},
            {"翻译理论与实践", "FL204"}, {"英美文学", "FL205"}, {"语言学", "FL206"},
            {"经济学原理", "EM401"}, {"管理学", "EM402"}, {"会计学", "EM403"},
            {"市场营销", "EM404"}, {"财务管理", "EM405"}, {"人力资源", "EM406"},
            {"素描", "ART501"}, {"色彩", "ART502"}, {"设计基础", "ART503"},
            {"艺术史", "ART504"}, {"摄影", "ART505"}, {"视觉传达", "ART506"},
            {"建筑制图", "CE601"}, {"建筑材料", "CE602"}, {"结构力学", "CE603"},
            {"建筑设计", "CE604"}, {"施工技术", "CE605"}, {"工程测量", "CE606"},
            {"线性代数", "MATH107"}, {"离散数学", "CS307"}, {"编译原理", "CS308"},
            {"计算机网络实验", "CS309"}, {"数据库实验", "CS310"}, {"软件测试", "CS311"},
            {"经济学", "EM407"}, {"财务会计", "EM408"}, {"市场营销学", "EM409"},
            {"素描基础", "ART507"}, {"色彩构成", "ART508"}, {"建筑设计原理", "CE607"}
    };
    private static final String[][] GENERAL = {
            {"大学语文", "GE101"}, {"大学英语", "GE102"}, {"体育", "GE103"},
            {"形势与政策", "GE104"}, {"军事理论", "GE105"}, {"心理健康", "GE106"},
            {"创新创业", "GE107"}, {"职业生涯规划", "GE108"}, {"逻辑学", "GE109"},
            {"伦理学", "GE110"}, {"美学", "GE111"}, {"科技史", "GE112"},
            {"环境科学", "GE113"}, {"生命科学", "GE114"}, {"天文", "GE115"},
            {"哲学导论", "GE116"}, {"社会学", "GE117"}, {"法学概论", "GE118"},
            {"经济学基础", "GE119"}, {"管理沟通", "GE120"}, {"写作", "GE121"},
            {"演讲与口才", "GE122"}, {"礼仪", "GE123"}, {"编程思维", "GE124"},
            {"数据分析", "GE125"}, {"人工智能导论", "GE126"}, {"区块链", "GE127"},
            {"大数据", "GE128"}, {"云计算", "GE129"}, {"信息安全", "GE130"},
            {"项目管理", "GE131"}, {"领导力", "GE132"}
    };
    private static final String[] SURNAMES = "赵钱孙李周吴郑王冯陈褚卫蒋沈韩杨朱秦尤许何吕施张孔曹严华金魏".split("");
    private static final String[] SHI_JING = "之兮也云风雅颂关雎鹿鸣燕飞雨雪春秋月日山水木林兰菊竹梅松柏柳桃李杏花草香芳芬华英俊杰豪雄文武明德贤良".split("");

    private static final Random rand = new Random();
    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static final SimpleDateFormat sdfDate = new SimpleDateFormat("yyyy-MM-dd");

    private static String now() { return sdf.format(new Date()); }
    private static int rnd(int min, int max) { return min + rand.nextInt(max - min + 1); }
    private static <T> T pick(T[] arr) { return arr[rand.nextInt(arr.length)]; }

    private static String genName() {
        return pick(SURNAMES) + pick(SHI_JING) + pick(SHI_JING);
    }

    private static String randDateTime() {
        return String.format("%04d-%02d-%02d %02d:%02d:%02d",
                2016 + rnd(0,9), rnd(1,12), rnd(1,28), rnd(0,23), rnd(0,59), rnd(0,59));
    }

    private static String randDate() {
        return String.format("%04d-%02d-%02d",
                2016 + rnd(0,9), rnd(1,12), rnd(1,28));
    }

    private static String address() {
        String[] city = {"北京市","上海市","广州市","杭州市","南京市","武汉市","成都市","西安市"};
        String[] dist = {"朝阳区","海淀区","浦东新区","天河区","西湖区","鼓楼区","武昌区","武侯区","雁塔区"};
        String[] street = {"学院路","科技路","文化路","建设路","人民路","解放路","中山路"};
        return pick(city) + pick(dist) + pick(street) + rnd(1,999) + "号";
    }

    private static double[] genScore() {
        double total;
        while (true) {
            total = Math.max(0, Math.min(100, 75 + rand.nextGaussian() * 15));
            total = Math.round(total * 10) / 10.0;
            if (total < 60 && rand.nextDouble() < FAIL_RATE * 1.2) break;
            if (total >= 90 && rand.nextDouble() < EXCELLENT_RATE * 1.2) break;
            if (total >= 60 && total < 90) break;
        }
        double ratio = rand.nextBoolean() ? 0.4 : 0.3;
        double usual = Math.round((rand.nextDouble() * 0.3 + 0.6) * total * ratio * 10) / 10.0;
        double exam = Math.round((total - usual * ratio) / (1 - ratio) * 10) / 10.0;
        usual = Math.max(0, Math.min(100, usual));
        exam = Math.max(0, Math.min(100, exam));
        total = Math.round((usual * ratio + exam * (1 - ratio)) * 10) / 10.0;
        return new double[]{usual, exam, total};
    }

    private static String grade(double s) {
        if (s >= 90) return "A";
        if (s >= 80) return "B";
        if (s >= 70) return "C";
        if (s >= 60) return "D";
        return "F";
    }

    public static void main(String[] args) throws IOException {
        String adminTime = now();
        int adminId = 1;
        int deptCount = COLLEGES.length;
        int teacherCount = TEACHER_COUNT;
        int studentCount = STUDENT_COUNT;
        int courseCount = COURSE_COUNT;

        // 存储生成的ID映射
        List<Integer> deptIds = new ArrayList<>();
        List<Integer> teacherIds = new ArrayList<>();
        List<Integer> studentIds = new ArrayList<>();
        List<Integer> courseIds = new ArrayList<>();
        List<Integer> scIds = new ArrayList<>(); // student_course ids

        BufferedWriter w = new BufferedWriter(new FileWriter("full_data.sql"));
        w.write("SET NAMES utf8mb4;\n");
        w.write("SET FOREIGN_KEY_CHECKS = 0;\n\n");

        // ---------- 1. department ----------
        w.write("-- 学院数据\n");
        for (int i = 1; i <= deptCount; i++) {
            deptIds.add(i);
            String leader = genName();
            String phone = "138" + String.format("%08d", rnd(0,99999999));
            w.write(String.format(
                    "INSERT INTO department (id, dept_name, dept_code, leader_name, phone, status, create_by, create_time, update_by, update_time, is_deleted) VALUES " +
                            "(%d, '%s', '%s', '%s', '%s', 1, %d, '%s', %d, '%s', 0);\n",
                    i, COLLEGES[i-1][0], COLLEGES[i-1][1], leader, phone, adminId, adminTime, adminId, adminTime
            ));
        }
        w.write("\n");

        // ---------- 2. sys_user ----------
        w.write("-- 系统用户（管理员 + 教师 + 学生）\n");
        // 管理员
        w.write(String.format(
                "INSERT INTO sys_user (id, username, password, real_name, phone, email, create_by, create_time, update_by, update_time) VALUES " +
                        "(%d, 'admin', '123456', '管理员', '13800000000', 'admin@edu.cn', %d, '%s', %d, '%s');\n",
                adminId, adminId, adminTime, adminId, adminTime
        ));
        int userId = adminId + 1;
        int[] teacherUserIds = new int[teacherCount];
        for (int i = 0; i < teacherCount; i++) {
            int uid = userId++;
            teacherUserIds[i] = uid;
            String name = genName();
            String phone = "139" + String.format("%08d", rnd(0,99999999));
            w.write(String.format(
                    "INSERT INTO sys_user (id, username, password, real_name, phone, email, create_by, create_time, update_by, update_time) VALUES " +
                            "(%d, 't%03d', '123456', '%s', '%s', 't%03d@edu.cn', %d, '%s', %d, '%s');\n",
                    uid, i+1, name, phone, i+1, adminId, adminTime, adminId, adminTime
            ));
        }
        int[] studentUserIds = new int[studentCount];
        for (int i = 0; i < studentCount; i++) {
            int uid = userId++;
            studentUserIds[i] = uid;
            String name = genName();
            String phone = "136" + String.format("%08d", rnd(0,99999999));
            w.write(String.format(
                    "INSERT INTO sys_user (id, username, password, real_name, phone, email, create_by, create_time, update_by, update_time) VALUES " +
                            "(%d, 's%05d', '123456', '%s', '%s', 's%05d@stu.edu.cn', %d, '%s', %d, '%s');\n",
                    uid, i+1, name, phone, i+1, adminId, adminTime, adminId, adminTime
            ));
        }
        w.write("\n");

        // ---------- 3. teacher ----------
        w.write("-- 教师\n");
        int[] teacherDept = new int[teacherCount];
        boolean[] isCross = new boolean[teacherCount];
        for (int i = 0; i < teacherCount; i++) {
            int tid = i + 1;
            teacherIds.add(tid);
            int deptIdx = rnd(0, deptCount-1);
            int dept = deptIds.get(deptIdx);
            teacherDept[i] = dept;
            isCross[i] = rand.nextDouble() < CROSS_TEACH_RATIO;
            String title = pick(TITLES);
            String entry = randDate();
            String addr = address();
            w.write(String.format(
                    "INSERT INTO teacher (id, user_id, teacher_no, title, major, entry_date, dept_id, address, create_by, create_time, update_by, update_time) VALUES " +
                            "(%d, %d, 'T%04d', '%s', '计算机科学', '%s', %d, '%s', %d, '%s', %d, '%s');\n",
                    tid, teacherUserIds[i], tid, title, entry, dept, addr, adminId, adminTime, adminId, adminTime
            ));
        }
        w.write("\n");

        // ---------- 4. student ----------
        w.write("-- 学生\n");
        for (int i = 0; i < studentCount; i++) {
            int sid = i + 1;
            studentIds.add(sid);
            int deptIdx = rnd(0, deptCount-1);
            int dept = deptIds.get(deptIdx);
            String deptCode = COLLEGES[deptIdx][1];
            int year = 2020 + rnd(0,5);
            int cls = rnd(1,3);
            String className = deptCode + year + String.format("%02d", cls);
            String gender = rand.nextBoolean() ? "男" : "女";
            String birthday = randDate();
            String enterDate = randDate();
            String addr = address();
            w.write(String.format(
                    "INSERT INTO student (id, user_id, stu_id, dept_id, class_name, gender, birthday, enter_date, address, create_by, create_time, update_by, update_time) VALUES " +
                            "(%d, %d, 'S%08d', %d, '%s', '%s', '%s', '%s', '%s', %d, '%s', %d, '%s');\n",
                    sid, studentUserIds[i], sid, dept, className, gender, birthday, enterDate, addr, adminId, adminTime, adminId, adminTime
            ));
        }
        w.write("\n");

        // ---------- 5. course ----------
        w.write("-- 课程\n");
        List<String[]> profList = new ArrayList<>(Arrays.asList(PROFESSIONAL));
        List<String[]> genList = new ArrayList<>(Arrays.asList(GENERAL));
        profList = profList.subList(0, Math.min(48, profList.size()));
        genList = genList.subList(0, Math.min(32, genList.size()));
        // 确保专业课48门，通识课32门
        while (profList.size() < 48) profList.addAll(Arrays.asList(PROFESSIONAL));
        while (genList.size() < 32) genList.addAll(Arrays.asList(GENERAL));
        profList = profList.subList(0, 48);
        genList = genList.subList(0, 32);

        int courseId = 0;
        // 专业课
        for (String[] info : profList) {
            courseId++;
            int dept = deptIds.get(rnd(0, deptCount-1));
            // 选教师，优先选该学院或跨学院的
            List<Integer> candidates = new ArrayList<>();
            for (int t = 0; t < teacherCount; t++) {
                if (teacherDept[t] == dept || isCross[t]) candidates.add(teacherIds.get(t));
            }
            if (candidates.isEmpty()) candidates.addAll(teacherIds);
            int teacher = candidates.get(rand.nextInt(candidates.size()));
            int credit = rnd(2,4);
            int hours = rnd(32,64);
            String sem = "2026-2027-" + (rand.nextBoolean() ? "1" : "2");
            String room = "A" + rnd(1,10) + String.format("%03d", rnd(1,300));
            String week = "周" + rnd(1,5) + " " + rnd(1,8) + "-" + rnd(2,9) + "节";
            int maxNum = rnd(40,80);
            w.write(String.format(
                    "INSERT INTO course (id, course_name, course_code, teacher_id, credit, class_hour, course_type, semester, classroom, week_time, max_num, dept_id, create_by, create_time, update_by, update_time) VALUES " +
                            "(%d, '%s', '%s', %d, %d, %d, 1, '%s', '%s', '%s', %d, %d, %d, '%s', %d, '%s');\n",
                    courseId, info[0], info[1], teacher, credit, hours, sem, room, week, maxNum, dept, adminId, adminTime, adminId, adminTime
            ));
            courseIds.add(courseId);
        }
        // 通识课
        for (String[] info : genList) {
            courseId++;
            int dept = deptIds.get(rnd(0, deptCount-1));
            List<Integer> candidates = new ArrayList<>();
            for (int t = 0; t < teacherCount; t++) {
                if (teacherDept[t] == dept || isCross[t]) candidates.add(teacherIds.get(t));
            }
            if (candidates.isEmpty()) candidates.addAll(teacherIds);
            int teacher = candidates.get(rand.nextInt(candidates.size()));
            int credit = rnd(1,2);
            int hours = rnd(16,32);
            String sem = "2026-2027-" + (rand.nextBoolean() ? "1" : "2");
            String room = "B" + rnd(1,10) + String.format("%03d", rnd(1,300));
            String week = "周" + rnd(1,5) + " " + rnd(1,8) + "-" + rnd(2,9) + "节";
            int maxNum = rnd(60,100);
            w.write(String.format(
                    "INSERT INTO course (id, course_name, course_code, teacher_id, credit, class_hour, course_type, semester, classroom, week_time, max_num, dept_id, create_by, create_time, update_by, update_time) VALUES " +
                            "(%d, '%s', '%s', %d, %d, %d, 2, '%s', '%s', '%s', %d, %d, %d, '%s', %d, '%s');\n",
                    courseId, info[0], info[1], teacher, credit, hours, sem, room, week, maxNum, dept, adminId, adminTime, adminId, adminTime
            ));
            courseIds.add(courseId);
        }
        w.write("\n");

        // ---------- 6. student_course ----------
        w.write("-- 学生选课\n");
        int scId = 0;
        // 为每个学生生成选课列表
        for (int sid : studentIds) {
            int numCourses = rnd(MIN_COURSES, MAX_COURSES);
            // 至少一门专业课和一门通识课
            Set<Integer> selected = new HashSet<>();
            // 选专业课 (id 1~48)
            while (selected.size() < 1) {
                int c = rnd(1, 48);
                selected.add(c);
            }
            // 选通识课 (id 49~80)
            while (selected.size() < 2) {
                int c = rnd(49, 80);
                selected.add(c);
            }
            // 补全
            while (selected.size() < numCourses) {
                int c = rnd(1, courseCount);
                selected.add(c);
            }

            String sem = "2026-2027-" + (rand.nextBoolean() ? "1" : "2");
            String selectedTime = randDateTime();
            for (int cid : selected) {
                scId++;
                int status = rand.nextDouble() < 0.05 ? 2 : 1; // 5% 退选
                String dropTime = status == 2 ? randDateTime() : null;
                w.write(String.format(
                        "INSERT INTO student_course (id, student_id, course_id, semester, status, selected_time, drop_time, create_by, create_time, update_by, update_time, is_deleted) VALUES " +
                                "(%d, %d, %d, '%s', %d, '%s', %s, %d, '%s', %d, '%s', 0);\n",
                        scId, sid, cid, sem, status, selectedTime,
                        dropTime == null ? "NULL" : "'" + dropTime + "'",
                        adminId, adminTime, adminId, adminTime
                ));
                scIds.add(scId);
            }
        }
        w.write("\n");

        // ---------- 7. score ----------
        w.write("-- 成绩\n");
        int scoreId = 0;
        for (int sc : scIds) {
            scoreId++;
            double[] scScore = genScore();
            double usual = scScore[0], exam = scScore[1], total = scScore[2];
            String gradeStr = grade(total);
            String remark = total < 60 ? "不及格" : (total >= 90 ? "优秀" : "");
            w.write(String.format(
                    "INSERT INTO score (id, student_course_id, usual_score, exam_score, total_score, grade_level, remark, create_by, create_time, update_by, update_time, is_deleted) VALUES " +
                            "(%d, %d, %.1f, %.1f, %.1f, '%s', '%s', %d, '%s', %d, '%s', 0);\n",
                    scoreId, sc, usual, exam, total, gradeStr, remark, adminId, adminTime, adminId, adminTime
            ));
        }
        w.write("\nSET FOREIGN_KEY_CHECKS = 1;\n");
        w.close();
        System.out.println("完整数据已生成: full_data.sql");
        System.out.println("学院: " + deptCount);
        System.out.println("教师: " + teacherCount);
        System.out.println("学生: " + studentCount);
        System.out.println("课程: " + courseCount);
        System.out.println("选课记录: " + scIds.size());
        System.out.println("成绩记录: " + scoreId);
    }
}