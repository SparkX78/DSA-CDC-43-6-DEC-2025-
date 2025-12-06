import java.util.*;
public class DSA_132 {
    public static List<List<String>> group_anagrams(String[] strs){
        if(strs == null || strs.length == 0){
            return new ArrayList<>();
        }
        Map<String, List<String>> frequencyMap = new HashMap<>();
        for(String str : strs){
            String freqString = getFrequency(str);

            if(frequencyMap.containsKey(freqString)){
                frequencyMap.get(freqString).add(str);
            }
            else{
                List<String> strList = new ArrayList<>();
                strList.add(str);
                frequencyMap.put(freqString, strList);
            }
        }
        return new ArrayList<>(frequencyMap.values());
    }
    private static String getFrequency(String str1){
        StringBuilder freq1 = new StringBuilder();
        int[] freq = new int[26];
        char ch = 'a';
        for(char c : str1.toCharArray()){
            freq[c - 'a']++;
        }
        for(int i : freq){
            freq1.append(ch);
            freq1.append(i);
            ch++;
            
        }
        return freq1.toString();
    }
    public static void main(String[] args){
        String[] strs = {"bat", "ten", "net", "ton", "not", "but", "tub"};
        List<List<String>> result = group_anagrams(strs);
        System.out.println(result.toString());
    }
}
