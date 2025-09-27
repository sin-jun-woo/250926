package exercise;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class TryCatchFinallyCloseTest {
    // main 메소드가 InterruptedException과 IOException을 던질(throws) 수 있다고 선언되어 있습니다.
    public static void main(String[] args) throws InterruptedException, IOException {
        System.out.println("메인 메소드가 실행됩니다.");

        // 1. FileInputStream 타입의 변수 fs를 선언하고 null로 초기화합니다.
        // 이 변수는 try 블록 안에서 사용될 예정입니다.
        FileInputStream fs = null;

        // 2. try-with-resources 구문입니다.
        // 괄호 안에 선언된 자원(fs1)은 try 블록이 끝나면 자동으로 close() 메소드가 호출되어 해제됩니다.
        // "src/exercise/test.txt" 파일을 열려고 시도하며, 파일이 없으면 FileNotFoundException이 발생합니다.
        try(FileInputStream fs1 = new FileInputStream("src/exercise/test.txt");) {

            int i;
            // 🚨 [오류 발생 지점]
            // while 루프에서 파일을 읽기 위해 fs.read()를 호출하고 있습니다.
            // 하지만 여기서 사용된 'fs'는 try-with-resources에서 선언된 'fs1'이 아니라,
            // 바깥에 선언된 후 초기화되지 않은(여전히 null인) 'fs' 변수입니다.
            // 따라서 이 코드는 파일을 읽기 전에 'NullPointerException'을 발생시키며 즉시 중단됩니다.
            while((i = fs.read()) != -1) {
                System.out.write(i);
            }

            // 위의 NullPointerException 때문에 아래 코드는 절대 실행되지 않습니다. (Unreachable code)
            // 만약 실행되었다면, 0으로 나누려고 시도하여 ArithmeticException이 발생했을 것입니다.
            int myInt = 0;
            int data = 100 / myInt;

        } 
        // 3. catch 블록들입니다.
        // try 블록에서 발생한 NullPointerException을 처리하는 catch 블록이 없으므로,
        // 아래의 어떤 catch 블록도 실행되지 않고 프로그램은 비정상적으로 종료됩니다.
        catch (FileNotFoundException e) {
            System.out.println("file 을 찾을 수 없습니다.");
            e.printStackTrace();
        } catch (IOException e) {
            System.out.println("입출력 과정에서 문제가 생겼습니다.");
            e.printStackTrace();
        } catch (ArithmeticException e) {
            System.out.println("0으로 나눌 수 없습니다");
            e.printStackTrace();
        }
        // 4. 주석 처리된 finally 블록입니다.
        // 만약 활성화되어 있었다면, 예외 발생 여부와 상관없이 항상 실행되어 fs.close()를 호출했을 것입니다.
        // 하지만 fs가 null이므로 여기서도 NullPointerException이 발생했을 것입니다.
//        finally {
//            fs.close();
//        }

        // 5. 프로그램이 비정상 종료되므로 이 라인과 그 아래의 무한 루프는 실행되지 않습니다.
        System.out.println("메인 메소드가 종료됩니다.");

        while (true) {
            Thread.sleep(1000);
        }
    }
}
