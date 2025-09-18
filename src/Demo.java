import java.util.*;

public class Demo {
    public static void main(String[] args) {
        String arrWord [] = {"java", "python", "golang", "java", "python"};
        int freq = 2;
        Demo demo = new Demo();
        System.out.println(demo.topKFrequent(arrWord,freq));
        }


    public List<String> topKFrequent(String [] words, int k){
       Map<String, Integer> countWord = new HashMap<>();
        List<String> result = new ArrayList<>();

        for(String word: words){
            countWord.put(word,countWord.getOrDefault(word,0)+1);
        }

        PriorityQueue<String> freq = new PriorityQueue<>(
            (a,b)-> {
                int compare =countWord.get(b) - countWord.get(a);
                if(compare == 0){
                    return a.compareTo(b);
                }
                return compare;
            }
        );

        freq.addAll(countWord.keySet());
        for(int i=0; i<k && !freq.isEmpty(); i++){
            result.add(freq.poll());
        }
    return result;
    }
}