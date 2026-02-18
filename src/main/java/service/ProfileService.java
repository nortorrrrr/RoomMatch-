package service;

import model.UserProfile;
import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class ProfileService {

    private Map<String, UserProfile> profiles = new HashMap<>();
    //private static final String FILE = "profiles.dat";
    private static final String FILE = "profiles.csv";


    public ProfileService(){
        loadProfiles();
    }

    // ⭐ เพิ่ม/อัปเดตโปรไฟล์
    public void saveProfile(UserProfile profile){
        profiles.put(profile.getStudentID(), profile);
        saveProfiles();
    }

    // ⭐ ดึงโปรไฟล์ตาม id
    public UserProfile getProfile(String id){
        return profiles.get(id);
    }

    // ⭐ เช็คว่ามีโปรไฟล์ไหม
    public boolean hasProfile(String id){
        return profiles.containsKey(id);
    }

    // ⭐ ลบโปรไฟล์
    public void deleteProfile(String id){
        profiles.remove(id);
        saveProfiles();
    }

    // ⭐🔥 ตัวที่ error ต้องการ
    public List<UserProfile> getAllProfiles(){
        return new ArrayList<>(profiles.values());
    }

    // ================= SAVE / LOAD =================

//    public void saveProfiles(){
//        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE))){
//            oos.writeObject(profiles);
//        }catch(Exception e){
//            e.printStackTrace();
//        }
//    }

    public void saveProfiles(){
        try(PrintWriter pw = new PrintWriter(new File(FILE))){

            pw.println("StudentID,FirstName,LastName,NickName,Gender,BirthDate,Faculty,Major,"
                    + "SleepTime,WakeTime,Cleanliness,NoiseTolerance,SocialLevel,Interests");

            for(UserProfile p : profiles.values()){

                String interests = String.join("|", p.getInterests());

                pw.println(
                        p.getStudentID() + "," +
                                p.getFirstName() + "," +
                                p.getLastName() + "," +
                                p.getNickName() + "," +
                                p.getGender() + "," +
                                p.getBirthDate() + "," +
                                p.getFaculty() + "," +
                                p.getMajor() + "," +
                                p.getSleepTime() + "," +
                                p.getWakeTime() + "," +
                                p.getCleanliness() + "," +
                                p.getNoiseTolerance() + "," +
                                p.getSocialLevel() + "," +
                                interests
                );
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }


//    private void loadProfiles(){
//        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE))){
//            profiles = (Map<String, UserProfile>) ois.readObject();
//        }
//        catch(FileNotFoundException e){
//            System.out.println("First run - no profile file.");
//            profiles = new HashMap<>();
//        }
//        catch(Exception e){
//            e.printStackTrace();
//        }
//    }

    private void loadProfiles(){

        File file = new File(FILE);
        if(!file.exists()) return;

        try(BufferedReader br = new BufferedReader(new FileReader(file))){

            profiles.clear();
            String line = br.readLine(); // skip header

            while((line = br.readLine()) != null){

                String[] d = line.split(",");

                // ⭐ แปลง interests จาก CSV -> List<String>
                List<String> interests = new ArrayList<>();
                if(d.length > 13 && !d[13].isEmpty()){
                    interests = Arrays.asList(d[13].split("\\|"));
                }

                UserProfile p = new UserProfile(
                        d[0], // studentID
                        d[1], // first
                        d[2], // last
                        d[3], // nick
                        d[4], // gender
                        LocalDate.parse(d[5]), // ⭐ สำคัญมาก ต้องเป็น LocalDate
                        d[6], // faculty
                        d[7], // major
                        Double.parseDouble(d[8]),
                        Double.parseDouble(d[9]),
                        Double.parseDouble(d[10]),
                        Double.parseDouble(d[11]),
                        Double.parseDouble(d[12]),
                        interests   // ⭐ ตัวที่หายไป!
                );

                profiles.put(p.getStudentID(), p);
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }



    public void clearAllProfiles(){
        profiles.clear();
    }

    public void exportProfilesToCSV(){
        try(PrintWriter pw = new PrintWriter(new File("profiles.csv"))){

            // ===== HEADER =====
            pw.println("StudentID,FirstName,LastName,NickName,Gender,BirthDate,Faculty,Major,"
                    + "SleepTime,WakeTime,Cleanliness,NoiseTolerance,SocialLevel,Interests");

            // ===== DATA =====
            for(UserProfile p : profiles.values()){

                String interests = "";
                if(p.getInterests() != null && !p.getInterests().isEmpty()){
                    interests = String.join("|", p.getInterests());
                }

                pw.println(
                        p.getStudentID() + "," +
                                p.getFirstName() + "," +
                                p.getLastName() + "," +
                                p.getNickName() + "," +
                                p.getGender() + "," +
                                p.getBirthDate() + "," +
                                p.getFaculty() + "," +
                                p.getMajor() + "," +
                                p.getSleepTime() + "," +
                                p.getWakeTime() + "," +
                                p.getCleanliness() + "," +
                                p.getNoiseTolerance() + "," +
                                p.getSocialLevel() + "," +
                                interests
                );
            }

            System.out.println("Export profiles.csv success!");

        }catch(Exception e){
            e.printStackTrace();
        }
    }


}
