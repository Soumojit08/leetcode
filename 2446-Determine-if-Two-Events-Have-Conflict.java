class Solution {
    public boolean haveConflict(String[] event1, String[] event2) {
        //Event 1
        int e1StartHour = Integer.parseInt(event1[0].substring(0,2));
        int e1StartMin = Integer.parseInt(event1[0].substring(3,5));
        int e1EndHour = Integer.parseInt(event1[1].substring(0,2));
        int e1EndMin = Integer.parseInt(event1[1].substring(3,5));

        int e1StartTime = e1StartHour * 60 + e1StartMin;
        int e1EndTime = e1EndHour * 60 + e1EndMin;

        //Event 2
        int e2StartHour = Integer.parseInt(event2[0].substring(0,2));
        int e2StartMin = Integer.parseInt(event2[0].substring(3,5));
        int e2EndHour = Integer.parseInt(event2[1].substring(0,2));
        int e2EndMin = Integer.parseInt(event2[1].substring(3,5));

        int e2StartTime = e2StartHour * 60 + e2StartMin;
        int e2EndTime = e2EndHour * 60 + e2EndMin;

        System.out.println(e1StartTime);
        System.out.println(e1EndTime);
        System.out.println(e2StartTime);
        System.out.println(e2EndTime);

        return e1StartTime <= e2EndTime && e2StartTime <= e1EndTime;
    }
}