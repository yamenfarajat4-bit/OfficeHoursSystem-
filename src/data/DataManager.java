package data;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import models.Doctor;

/**
 * كلاس لإدارة البيانات والتخزين في الملفات
 */
public final class DataManager {
    private static final String DATA_FILE = "doctors_data.ser";
    private List<Doctor> doctors;
    
    public DataManager() {
        doctors = new ArrayList<>();
        loadData();
    }
    
    /**
     * تحميل البيانات من الملف
     */
    @SuppressWarnings("unchecked")
public void loadData() {
        File file = new File(DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                doctors = (List<Doctor>) ois.readObject();
                System.out.println("تم تحميل " + doctors.size() + " دكتور من الملف");
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("خطأ في تحميل البيانات: " + e.getMessage());
                initializeSampleData();
            }
        } else {
            System.out.println("لا يوجد ملف بيانات، سيتم إنشاء بيانات تجريبية");
            initializeSampleData();
            saveData();
        }
    }
    
    /**
     * حفظ البيانات في الملف
     */
    public boolean saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(doctors);
            System.out.println("تم حفظ " + doctors.size() + " دكتور في الملف");
            return true;
        } catch (IOException e) {
            System.err.println("خطأ في حفظ البيانات: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * إنشاء بيانات تجريبية
     */
    private void initializeSampleData() {
        doctors.clear();
        
        // كلية الهندسة
        doctors.add(new Doctor("د. محمد أحمد", "كلية الهندسة", "هندسة البرمجيات", 
                "10:00 - 12:00", "11:00 - 1:00", "مكتب 201", "m.ahmed@ju.edu.jo"));
        doctors.add(new Doctor("د. سارة خالد", "كلية الهندسة", "هندسة الحاسوب", 
                "9:00 - 11:00", "10:00 - 12:00", "مكتب 305", "s.khaled@ju.edu.jo"));
        doctors.add(new Doctor("د. عمر حسن", "كلية الهندسة", "الهندسة الكهربائية", 
                "1:00 - 3:00", "2:00 - 4:00", "مكتب 410", "o.hasan@ju.edu.jo"));
        
        // كلية العلوم
        doctors.add(new Doctor("د. فاطمة علي", "كلية العلوم", "علوم الحاسوب", 
                "8:00 - 10:00", "9:00 - 11:00", "مكتب 105", "f.ali@ju.edu.jo"));
        doctors.add(new Doctor("د. أحمد يوسف", "كلية العلوم", "الرياضيات", 
                "11:00 - 1:00", "10:00 - 12:00", "مكتب 208", "a.yousef@ju.edu.jo"));
        doctors.add(new Doctor("د. لينا محمود", "كلية العلوم", "الفيزياء", 
                "2:00 - 4:00", "1:00 - 3:00", "مكتب 312", "l.mahmoud@ju.edu.jo"));
        
        // كلية الطب
        doctors.add(new Doctor("د. خالد إبراهيم", "كلية الطب", "الطب الباطني", 
                "9:00 - 11:00", "10:00 - 12:00", "مكتب 501", "k.ibrahim@ju.edu.jo"));
        doctors.add(new Doctor("د. منى عبدالله", "كلية الطب", "الجراحة", 
                "12:00 - 2:00", "11:00 - 1:00", "مكتب 608", "m.abdullah@ju.edu.jo"));
        
        // كلية الصيدلة
        doctors.add(new Doctor("د. رامي سعيد", "كلية الصيدلة", "الكيمياء الصيدلانية", 
                "10:00 - 12:00", "9:00 - 11:00", "مكتب 220", "r.saeed@ju.edu.jo"));
        doctors.add(new Doctor("د. هدى عيسى", "كلية الصيدلة", "الصيدلة السريرية", 
                "1:00 - 3:00", "12:00 - 2:00", "مكتب 315", "h.issa@ju.edu.jo"));
        
        // كلية الآداب
        doctors.add(new Doctor("د. ياسر كمال", "كلية الآداب", "اللغة العربية", 
                "9:00 - 11:00", "10:00 - 12:00", "مكتب 150", "y.kamal@ju.edu.jo"));
        doctors.add(new Doctor("د. سلمى جمال", "كلية الآداب", "اللغة الإنجليزية", 
                "11:00 - 1:00", "12:00 - 2:00", "مكتب 255", "s.jamal@ju.edu.jo"));
        
        // كلية إدارة الأعمال
        doctors.add(new Doctor("د. طارق نبيل", "كلية إدارة الأعمال", "المحاسبة", 
                "10:00 - 12:00", "11:00 - 1:00", "مكتب 402", "t.nabil@ju.edu.jo"));
        doctors.add(new Doctor("د. نور الدين", "كلية إدارة الأعمال", "التسويق", 
                "1:00 - 3:00", "2:00 - 4:00", "مكتب 508", "n.aldeen@ju.edu.jo"));
        
        // كلية الحقوق
        doctors.add(new Doctor("د. وليد صالح", "كلية الحقوق", "القانون المدني", 
                "9:00 - 11:00", "10:00 - 12:00", "مكتب 302", "w.saleh@ju.edu.jo"));
        
        // كلية التربية
        doctors.add(new Doctor("د. ريم عادل", "كلية التربية", "علم النفس التربوي", 
                "10:00 - 12:00", "9:00 - 11:00", "مكتب 180", "r.adel@ju.edu.jo"));
    }
    
    /**
     * الحصول على جميع الدكاترة
     */
    public List<Doctor> getAllDoctors() {
        return new ArrayList<>(doctors);
    }
    
    /**
     * الحصول على دكاترة كلية معينة
     */
    public List<Doctor> getDoctorsByCollege(String college) {
        return doctors.stream()
                .filter(d -> d.getCollege().equals(college))
                .collect(Collectors.toList());
    }
    
    /**
     * البحث عن دكتور بالاسم
     */
    public List<Doctor> searchDoctors(String keyword) {
        String lowerKeyword = keyword.toLowerCase().trim();
        return doctors.stream()
                .filter(d -> d.getName().toLowerCase().contains(lowerKeyword) ||
                           d.getDepartment().toLowerCase().contains(lowerKeyword) ||
                           d.getCollege().toLowerCase().contains(lowerKeyword))
                .collect(Collectors.toList());
    }
    
    /**
     * إضافة دكتور جديد
     */
    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
        saveData();
    }
    
    /**
     * حذف دكتور
     */
    public void removeDoctor(Doctor doctor) {
        doctors.remove(doctor);
        saveData();
    }
    
    /**
     * تحديث بيانات دكتور
     */
    public void updateDoctor(Doctor doctor) {
        saveData();
    }
    
    /**
     * الحصول على قائمة الكليات
     */
    public List<String> getColleges() {
        return doctors.stream()
                .map(Doctor::getCollege)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }
}
