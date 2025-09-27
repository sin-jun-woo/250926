package exercise;

import java.util.ArrayList;
import java.util.List;

public class TryCatchTest2 {
    public static void main(String[] args) {
        // 1. 프로그램 시작을 알리는 메시지를 콘솔에 출력합니다.
        System.out.println("메인 메소드 실행합니다.");

        // 2. 문자열(String)을 저장할 수 있는 ArrayList를 생성합니다.
        List<String> stringList = new ArrayList<>();

        // 3. 리스트에 여러 문자열과 중간에 null 값을 추가합니다.
        stringList.add("Hello");
        stringList.add("World");
        stringList.add("I");
        stringList.add("Love");
        stringList.add(null); // 4번째 인덱스에 null을 추가합니다.
        stringList.add("Coding");

        // 4. for 루프를 실행합니다.
        // 루프의 조건이 리스트의 실제 크기(6)보다 5만큼 더 크게 설정되어 있어,
        // 의도적으로 리스트의 범위를 벗어나는 접근을 시도하게 됩니다.
        for(int i = 0; i < stringList.size() + 5; i++) {
            // 5. try 블록: 예외가 발생할 가능성이 있는 코드를 이 안에 작성합니다.
            try {
                // 현재 반복 횟수(인덱스)를 출력합니다.
                System.out.println("i : " + i);
                
                // 리스트에서 i번째 요소를 가져옵니다.
                // - i가 4일 때: str 변수에는 null이 할당됩니다.
                // - i가 6 이상일 때: 리스트의 범위를 벗어나므로 IndexOutOfBoundsException이 발생합니다.
                String str = stringList.get(i);
                
                // 가져온 문자열을 대문자로 변환하여 출력합니다.
                // - str이 null일 때 (i=4): NullPointerException이 발생합니다.
                System.out.println(str.toUpperCase());
            } 
            // 6. 첫 번째 catch 블록: NullPointerException이 발생했을 때 실행됩니다.
            catch (NullPointerException e) {
                System.out.println("null은 들어갈 수 없습니다.");
            } 
            // 7. 두 번째 catch 블록: IndexOutOfBoundsException이 발생했을 때 실행됩니다.
            catch (IndexOutOfBoundsException e) {
                System.out.println("Index 는 Array Bound를 넘어갈 수 없습니다.");
                // 예외가 발생하면 더 이상 루프를 진행할 의미가 없으므로 break를 통해 루프를 탈출합니다.
                break;
            }
        }

        // 8. for 루프가 완전히 종료된 후, 프로그램 종료 메시지를 출력합니다.
        System.out.println("메인 메소드 종료합니다.");
    }
}
