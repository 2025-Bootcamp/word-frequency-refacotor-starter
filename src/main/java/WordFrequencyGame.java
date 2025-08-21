import java.util.*;
import java.util.stream.Collectors;


public class WordFrequencyGame {
    public String getResult(String inputStr){


        if (inputStr.split("\\s+").length==1) {
            return inputStr + " 1";
        } else {

            try {

                //split the input string with 1 to n pieces of spaces
                String[] word_list = inputStr.split("\\s+");

                List<Input> word_count = Arrays.stream(word_list)
                        .map(word -> new Input(word, 1))
                        .collect(Collectors.toList());

                //get the map for the next step of sizing the same word
                Map<String, List<Input>> word_map =getListMap(word_count);

                List<Input> list = word_map.entrySet().stream()
                        .map(entry -> new Input(entry.getKey(), entry.getValue().size()))
                        .collect(Collectors.toList());

                word_count = list;

                word_count.sort((w1, w2) -> w2.getWordCount() - w1.getWordCount());

                String result = word_count.stream()
                        .map(word -> word.getValue() + " " + word.getWordCount())
                        .collect(Collectors.joining("\n"));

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