import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import java.util.stream.Collectors;


public class WordFrequencyGame {
    public String getResult(String inputStr) {
        try {
            List<Input> splitInputList = getSplitInputs(inputStr);

            //get the map for the next step of sizing the same word
            Map<String, List<Input>> splitInputMap = getListMap(splitInputList);

            List<Input> sortedSolitInputList = getSortedInputList(splitInputMap);

            StringJoiner joiner = new StringJoiner("\n");
            for (Input w : sortedSolitInputList) {
                String s = w.getValue() + " " + w.getWordCount();
                joiner.add(s);
            }
            return joiner.toString();
        } catch (Exception e) {
            return "Calculate Error";
        }

    }

    private List<Input> getSortedInputList(Map<String, List<Input>> map) {
        List<Input> splitInputList;
        List<Input> list = new ArrayList<>();
        for (Map.Entry<String, List<Input>> entry : map.entrySet()) {
            Input input = new Input(entry.getKey(), entry.getValue().size());
            list.add(input);
        }
        splitInputList = list;

        splitInputList.sort((w1, w2) -> w2.getWordCount() - w1.getWordCount());
        return splitInputList;
    }

    private List<Input> getSplitInputs(String inputStr) {
        //split the input string with 1 to n pieces of spaces
        String[] arr = inputStr.split("\\s+");

        List<Input> inputList = new ArrayList<>();
        Arrays.stream(arr)
                .forEach(s -> inputList.add(new Input(s, 1)));
        return inputList;
    }


    private Map<String, List<Input>> getListMap(List<Input> inputList) {
        return inputList.stream()
                .collect(Collectors.groupingBy(Input::getValue));
    }


}