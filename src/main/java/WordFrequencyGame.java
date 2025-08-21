import java.util.*;
import java.util.stream.Collectors;


public class WordFrequencyGame {
    public String getResult(String inputStr){


        if (inputStr.split("\\s+").length==1) return inputStr + " 1";
        try {
            //split the input string with 1 to n pieces of spaces
            String[] word_list = inputStr.split("\\s+");

            List<Input> word_count = countWords(word_list);

            //get the map for the next step of sizing the same word
            Map<String, List<Input>> word_map =getListMap(word_count);


            List<Input> list = buildFrequenceList(word_map);

            word_count = list;

            sort(word_count);

            String result = buildOutputString(word_count);
            return result;
        } catch (Exception e) {
            return "Calculate Error";
        }
    }

    private static List<Input> countWords(String[] word_list) {
        List<Input> word_count = Arrays.stream(word_list)
                .map(word -> new Input(word, 1))
                .collect(Collectors.toList());
        return word_count;
    }

    private static List<Input> buildFrequenceList(Map<String, List<Input>> word_map) {
        List<Input> list = word_map.entrySet().stream()
                .map(entry -> new Input(entry.getKey(), entry.getValue().size()))
                .collect(Collectors.toList());
        return list;
    }

    private static String buildOutputString(List<Input> word_count) {
        String result = word_count.stream()
                .map(word -> word.getValue() + " " + word.getWordCount())
                .collect(Collectors.joining("\n"));
        return result;
    }

    private static void sort(List<Input> word_count) {
        word_count.sort((w1, w2) -> w2.getWordCount() - w1.getWordCount());
    }


    private Map<String, List<Input>> getListMap(List<Input> inputList) {
        return inputList.stream().collect(Collectors.groupingBy(Input::getValue));
    }



}