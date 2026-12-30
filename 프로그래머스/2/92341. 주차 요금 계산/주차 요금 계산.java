import java.util.*;

class Solution {
    
    static class Pair{
        String inboundTime;
        int totalMinute;
        
        Pair(String inboundTime, int totalMinute){
            this.inboundTime = inboundTime;
            this.totalMinute = totalMinute;
        }
    }
    
    public int[] solution(int[] fees, String[] records) {
        int[] answer;
        SortedMap<String, Pair> feesPerCar = new TreeMap<>();
        
        for(String record : records){
            StringTokenizer st = new StringTokenizer(record);
            
            String time = st.nextToken();
            String carNum = st.nextToken();
            
            if("IN".equals(st.nextToken())){
                if(feesPerCar.containsKey(carNum)){
                    int totalMinute = feesPerCar.get(carNum).totalMinute;
                    feesPerCar.replace(carNum, new Pair(time, totalMinute));
                }else{
                    feesPerCar.put(carNum, new Pair(time, 0));
                }
            }else{
                String inboundTime = feesPerCar.get(carNum).inboundTime;
                int totalMinute = feesPerCar.get(carNum).totalMinute;
                
                int minute = (Integer.parseInt(time.split(":")[0]) - Integer.parseInt(inboundTime.split(":")[0])) * 60 + Integer.parseInt(time.split(":")[1])- Integer.parseInt(inboundTime.split(":")[1]);
                
                feesPerCar.replace(carNum, new Pair("", totalMinute + minute));
            }
        }
        int cnt = 0;
        answer = new int[feesPerCar.size()];
        for(Map.Entry<String, Pair> e : feesPerCar.entrySet()){
            int totalMinute = e.getValue().totalMinute;
            
            if(e.getValue().inboundTime.equals("") == false){
                int minute = (23 - Integer.parseInt(e.getValue().inboundTime.split(":")[0])) * 60 + 59 - Integer.parseInt(e.getValue().inboundTime.split(":")[1]);
                
                totalMinute += minute;
            }
            
            int totalFee = 0;
            
            if(totalMinute - fees[0] <= 0){
                    totalFee += fees[1];
                }else{
                    totalMinute -= fees[0];
                    totalFee += fees[1];
                    
                    int unitCnt = totalMinute / fees[2];
                    if(totalMinute % fees[2] != 0) unitCnt++;
                    
                    totalFee += unitCnt * fees[3];
                }
            
            
            answer[cnt++] = totalFee;
        }
        
        return answer;
    }
}