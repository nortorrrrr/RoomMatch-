package service;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class AuthService {

    // studentID -> password
    private Map<String, String> accounts = new HashMap<>();
    //private static final String FILE = "accounts.dat";
    private static final String FILE = "accounts.csv";
    private String currentUserId;


    public AuthService(){
        loadAccounts();
    }

    // =========================
    // REGISTER
    // =========================
    public boolean register(String studentId, String password){

        if(accounts.containsKey(studentId))
            return false;

        accounts.put(studentId, password);
        saveAccounts();

        return true;
    }


    // =========================
    // LOGIN
    // =========================
    public boolean login(String id, String password){
        // ⭐ โหลดไฟล์ใหม่ทุกครั้งก่อนเช็ค
        loadAccounts();

        if(accounts.containsKey(id) && accounts.get(id).equals(password)){
            currentUserId = id;
            return true;
        }
        return false;
    }


    public String getCurrentUserId(){
        return currentUserId;
    }

    public boolean changePassword(String studentID, String currentPassword, String newPassword) {

        // เช็คว่ามี account ไหม
        if(!accounts.containsKey(studentID)) return false;

        // เช็ครหัสผ่านเดิม
        String oldPassword = accounts.get(studentID);

        if(!oldPassword.equals(currentPassword)){
            return false;
        }

        // เปลี่ยนเป็นรหัสใหม่
        accounts.put(studentID, newPassword);

        // บันทึกไฟล์
        saveAccounts();

        return true;
    }






    // =========================
    // SAVE FILE
    // =========================
    /*private void saveAccounts(){
        try(ObjectOutputStream oos =
                    new ObjectOutputStream(new FileOutputStream(FILE))){
            oos.writeObject(accounts);
        }catch(Exception e){
            e.printStackTrace();
        }
    }*/
    private void saveAccounts(){
        try(PrintWriter pw = new PrintWriter(new File(FILE))){

            // header
            pw.println("StudentID,Password");

            // data
            for(String id : accounts.keySet()){
                pw.println(id + "," + accounts.get(id));
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }


    // =========================
    // LOAD FILE
    // =========================
//    private void loadAccounts(){
//        try(ObjectInputStream ois =
//                    new ObjectInputStream(new FileInputStream(FILE))){
//            accounts = (Map<String,String>) ois.readObject();
//        }catch(Exception e){
//            // ครั้งแรกยังไม่มีไฟล์ ไม่ต้องตกใจ
//            System.out.println("No account file yet.");
//        }
//    }

    private void loadAccounts(){

        File file = new File(FILE);
        if(!file.exists()) return;

        try(BufferedReader br = new BufferedReader(new FileReader(file))){

            accounts.clear();

            String line = br.readLine(); // skip header

            while((line = br.readLine()) != null){
                String[] data = line.split(",");
                String id = data[0];
                String pass = data[1];
                accounts.put(id, pass);
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }


    // =========================
// DELETE ACCOUNT
// =========================
    public void deleteAccount(String studentId){

        if(!accounts.containsKey(studentId))
            return;

        accounts.remove(studentId);   // ลบออกจาก Map
        saveAccounts();               // เซฟไฟล์ใหม่ ⭐ สำคัญมาก
        currentUserId = null;         // logout อัตโนมัติ
    }

    public void exportAccountsToCSV(){
        try(PrintWriter pw = new PrintWriter(new File("accounts.csv"))){

            // ⭐ หัวตาราง (Header)
            pw.println("Student ID,Password");

            // ⭐ ข้อมูล
            for(Map.Entry<String,String> entry : accounts.entrySet()){
                String studentId = entry.getKey();
                String password = entry.getValue();

                pw.println(studentId + "," + password);
            }

            System.out.println("Export accounts.csv success!");

        }catch(Exception e){
            e.printStackTrace();
        }
    }




}
