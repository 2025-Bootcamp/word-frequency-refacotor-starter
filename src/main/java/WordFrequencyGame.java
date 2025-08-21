import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import java.util.stream.Collectors;


public class WordFrequencyGame {
    public String getResult(String inputStr){


        if (inputStr.split("\\s+").length==1) {
            return inputStr + " 1";
        } else {

            try {

                //split the input string with 1 to n pieces of spaces
                String[] word_list = inputStr.split("\\s+");

                List<Input> word_count = new ArrayList<>();
                for (String word : word_list) {
                    Input input = new Input(word, 1);
                    word_count.add(input);
                }

                //get the map for the next step of sizing the same word
                Map<String, List<Input>> word_map =getListMap(word_count);

                List<Input> list = new ArrayList<>();
                for (Map.Entry<String, List<Input>> entry : word_map.entrySet()){
                    Input input = new Input(entry.getKey(), entry.getValue().size());
                    list.add(input);
                }
                word_count = list;

                word_count.sort((w1, w2) -> w2.getWordCount() - w1.getWordCount());

                StringJoiner result = new StringJoiner("\n");
                for (Input word : word_count) {
                    String s = word.getValue() + " " +word.getWordCount();
                    result.add(s);
                }
                return result.toString();
            } catch (Exception e) {
                return "Calculate Error";
            }
        }
    }


    private Map<String, List<Input>> getListMap(List<Input> inputList) {
        return inputList.stream().collect(Collectors.groupingBy(Input::getValue));
    }



}