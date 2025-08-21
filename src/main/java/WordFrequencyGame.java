import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class WordFrequencyGame {
    public String getResult(String inputStr){


        if (inputStr.split("\\s+").length==1) {
            return inputStr + " 1";
        } else {

            try {

                //split the input string with 1 to n pieces of spaces
                String[] wordsList = inputStr.split("\\s+");

                List<Input> inputWordsList = new ArrayList<>();
                for (String word : wordsList) {
//                    Input input = new Input(word, 1);
//                    inputWordsList.add(input);
                    inputWordsList.add(new Input(word, 1));
                }
//                Map<String, List<Input>> wordsListMap =getListMap(inputWordsList);
                Map<String, Input> wordMap = new HashMap<>();

                for (Input input : inputWordsList) {
                    String word = input.getValue();
                    if (wordMap.containsKey(word)) {
                        wordMap.get(word).setWordCount(wordMap.get(word).getWordCount() + 1);
                    } else {
                        wordMap.put(word, input);
                    }
                }
                //get the map for the next step of sizing the same word


//                List<Input> list = new ArrayList<>();
//                for (Map.Entry<String, List<Input>> wordsCountResult : wordsListMap.entrySet()){
//                    Input input = new Input(wordsCountResult.getKey(), wordsCountResult.getValue().size());
//                    list.add(input);
//                }
//                inputWordsList = list;
                List<Input> resultList = new ArrayList<>(wordMap.values());
                resultList.sort((w1, w2) -> w2.getWordCount() - w1.getWordCount());

                StringJoiner result = new StringJoiner("\n");
                for (Input w : resultList) {
                    String s = w.getValue() + " " +w.getWordCount();
                    result.add(s);
                }
                return result.toString();
            } catch (Exception error) {


                return "Calculate Error";
            }
        }
    }


    private Map<String,List<Input>> getListMap(List<Input> inputList) {
        Map<String, List<Input>> map = new HashMap<>();
        for (Input input :  inputList){
       map.computeIfAbsent(input.getValue(), k -> new ArrayList<>()).add(input);
//            if (!map.containsKey(input.getValue())){
//                List<Input> inputGroup = new ArrayList<>();
//                inputGroup.add(input);
//                map.put(input.getValue(), inputGroup);
//            }
//
//            else {
//                map.get(input.getValue()).add(input);
//            }
        }


        return map;
    }


}