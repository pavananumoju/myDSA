package Patterns.Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EncodeDecodeStrings {

    // Core logic
    public static void solve(List<String> inputArray) {

        // 1. Edge cases
        System.out.println("Input String: "+String.valueOf(inputArray));
        String encodedString = encode(inputArray);
        System.out.println("Encoded String: "+encodedString);

        List<String> decodedString = decode(encodedString);
        System.out.println("Decoded String: "+ String.valueOf(decodedString));

    }

    private static List<String> decode(String encodedString) {
        StringBuilder sb = new StringBuilder();
        List<String> outputStrings = new ArrayList<>();
        for(int i=0;i<encodedString.toCharArray().length;i++){
            if(encodedString.toCharArray()[i] == '/'){
                sb.append(encodedString.toCharArray()[i+1]);
                i = i+1;
            }
            else if(encodedString.toCharArray()[i] == ';'){
                outputStrings.add(sb.toString());
                sb = new StringBuilder();
            }else{
                sb.append(encodedString.toCharArray()[i]);
            }
        }
        return outputStrings;
    }

    private static String encode(List<String> inputList) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<inputList.size();i++){
            while(i<inputList.get(i).length()){
                if(inputList.get(i).contains(";")){
                    inputList.set(i, inputList.get(i).replace(";","/;"));
                }
                if(inputList.get(i).contains("/")){
                    inputList.set(i, inputList.get(i).replace("/","//"));
                }
                sb.append(inputList.get(i)).append(";");
            }

        }
        return sb.toString();
    }

    public static void main(String[] args) {

        solve(Arrays.asList("he//;o","test","world",">>>"));
    }
}