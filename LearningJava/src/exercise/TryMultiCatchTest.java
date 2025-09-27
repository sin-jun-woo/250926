package exercise;

import javax.swing.*;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class TryMultiCatchTest {

    public static void main(String[] args) {

        // try 블록: 예외가 발생할 가능성이 있는 코드를 이 안에 작성합니다.
        try {
            // 1. 파일을 읽으려고 시도합니다. 파일이 없으면 FileNotFoundException이 발생합니다.
            FileInputStream fs = new FileInputStream("src/exercise/test");

            // 2. 산술 연산을 수행합니다. 만약 변수 i가 0이라면 ArithmeticException이 발생합니다.
            // (현재 코드에서는 i가 10이므로 이 예외는 발생하지 않습니다.)
            int i = 10;
            int data = 100 / i;

            // 3. 문자열 메소드를 호출합니다. 만약 변수 str이 null이라면 NullPointerException이 발생합니다.
            // (현재 코드에서는 "abc"이므로 이 예외는 발생하지 않습니다.)
            String str = "abc";
            System.out.println(str.toUpperCase());

            // 4. 배열의 범위를 벗어나는 인덱스에 접근하려고 시도합니다.
            // 배열의 크기는 10 (인덱스 0~9)인데, 인덱스 10에 접근하므로 ArrayIndexOutOfBoundsException이 발생합니다.
            int index = 10;
            int[] intArr = new int[10];
            System.out.println(intArr[index]);


        } 
        // 첫 번째 catch 블록: FileNotFoundException 예외만 잡아서 처리합니다.
        catch (FileNotFoundException e) {
            System.out.println("File을 찾을 수가 없습니다.");
            e.printStackTrace(); // 예외 발생 경로를 콘솔에 출력합니다.
        } 
        // 두 번째 catch 블록 (multi-catch):
        // '|' 기호를 사용하여 ArithmeticException 또는 NullPointerException 두 종류의 예외를 한 번에 처리합니다.
        catch (ArithmeticException | NullPointerException e) {
            System.out.println("Arthimetic Exception 또는 NullPointerException 이 발생했습니다.");
            e.printStackTrace();
        } 
        // 세 번째 catch 블록: Exception 클래스는 모든 예외의 최상위 부모 클래스입니다.
        // 따라서 위 catch 블록들에서 잡지 못한 나머지 모든 예외들이 여기서 처리됩니다.
        // 이 예제에서는 try 블록의 마지막 줄에서 발생한 ArrayIndexOutOfBoundsException이 여기에 해당됩니다.
        catch (Exception e) {
            System.out.println("최종 Exception 필터에 걸렸습니다.");
            e.printStackTrace();
        }
        // 아래 주석 처리된 catch 블록은 컴파일 오류를 발생시킵니다.
        // 왜냐하면 NullPointerException은 이미 위의 multi-catch 블록에서 처리하도록 명시되었기 때문에
        // 이 코드는 절대 실행될 수 없는 'Unreachable code'가 됩니다.
//        catch (NullPointerException e) {
//            System.out.println("NullPointerException이 발생했습니다.");
//            e.printStackTrace();
//        }

        // try-catch 구문이 모두 끝난 후 실행되는 코드입니다.
        // 예외가 발생하고 catch에서 처리되어도 이 부분은 정상적으로 실행됩니다.
        System.out.println("메인 메소드가 종료됩니다.");
    }
}
