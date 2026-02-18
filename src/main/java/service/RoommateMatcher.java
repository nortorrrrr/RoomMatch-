package service;

import model.UserProfile;
import java.util.*;

public class RoommateMatcher {

    // ⭐ คำนวณคะแนนความเข้ากัน 0-100
    public Map<UserProfile, Double> findMatches(UserProfile me, List<UserProfile> all){

        Map<UserProfile, Double> results = new HashMap<>();

        for(UserProfile other : all){

            if(other.getStudentID().equals(me.getStudentID()))
                continue;

            double score = 0.0;

            // ===== lifestyle (เต็ม 50) =====
            score += score5(me.getSleepTime(), other.getSleepTime());
            score += score5(me.getWakeTime(), other.getWakeTime());
            score += score5(me.getCleanliness(), other.getCleanliness());
            score += score5(me.getNoiseTolerance(), other.getNoiseTolerance());
            score += score5(me.getSocialLevel(), other.getSocialLevel());

            // ===== gender match (10) =====
            if(me.getGender().equalsIgnoreCase(other.getGender()))
                score += 10.0;

            // ===== same faculty (10) =====
            if(me.getFaculty().equalsIgnoreCase(other.getFaculty()))
                score += 10.0;

            // ===== interests match (20) =====
            double sameInterest = 0.0;
            for(String i : me.getInterests()){
                if(other.getInterests().contains(i)) sameInterest++;
            }
            score += sameInterest * 5.0;

            results.put(other, Math.min(score,100.0));
        }

        return sortByScore(results);
    }

    private double score5(double a,double b){
        return 10.0 - Math.abs(a-b)*2.0; // ยิ่งใกล้ยิ่งได้เยอะ
    }

    private Map<UserProfile,Double> sortByScore(Map<UserProfile,Double> map){
        return map.entrySet()
                .stream()
                .sorted((a,b)->Double.compare(b.getValue(),a.getValue()))
                .collect(
                        LinkedHashMap::new,
                        (m,e)->m.put(e.getKey(),e.getValue()),
                        LinkedHashMap::putAll
                );
    }
}
