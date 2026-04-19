import java.util.Scanner;

public class Solution {
    public int solution(String word) {
        int answer = word.length();
        String vowels = "AEIOU";
        // 가중치 설정 
        int[] weights = {781, 156, 31, 6, 1};

        for (int i = 0; i < word.length(); i++) {
            int index = vowels.indexOf(word.charAt(i));
            answer += index * weights[i];
        }

        return answer;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        Scanner sc = new Scanner(System.in);

        System.out.println("알파벳 모음(A, E, I, O, U)으로 이루어진 단어를 입력하세요 (최대 5글자):");
        System.out.print("> ");
        
          if (sc.hasNext()) {
            String userInput = sc.next().toUpperCase(); // 소문자 입력 대응
            int result = sol.solution(userInput);
            
            System.out.println("사전 순서 결과: " + result);
        }


        sc.close();
    }
}