package main;

import service.ProfileService;

public class Main {

    public static void main(String[] args) {

        ProfileService profileService = new ProfileService();

        // 🔥 ลบข้อมูลที่เคย register ทั้งหมด
        profileService.clearAllProfiles();

        System.out.println("All profiles deleted successfully!");
    }
}
