package exercise;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class TryCatchTest3 {
    public static void main(String[] args) {
        // try 블록: 예외가 발생할 가능성이 있는 코드를 감싸는 영역입니다.
        try {
            // 주석 처리된 코드: "src/exercise/test" 파일을 열려고 시도합니다.
//            FileInputStream fs = new FileInputStream("src/exercise/test");
            
            // "src/exercise/test1" 파일을 열기 위해 FileInputStream 객체를 생성합니다.
            // 만약 'test1' 파일이 존재하지 않으면, 이 시점에서 FileNotFoundException이 발생합니다.
            FileInputStream fs = new FileInputStream("src/exercise/test1");

            int i;
            // while 루프: 파일의 끝(-1)에 도달할 때까지 파일의 내용을 한 바이트씩 읽습니다.
            // fs.read() 메소드는 파일 읽기 중 문제가 생기면 IOException을 발생시킬 수 있습니다.
            while((i = fs.read()) != -1) {
                // 읽어온 바이트(문자)를 콘솔에 출력합니다.
                System.out.write(i);
            }
        } 
        // 첫 번째 catch 블록: FileNotFoundException을 처리합니다.
        // try 블록에서 파일을 찾지 못했을 때 이 블록이 실행됩니다.
        catch (FileNotFoundException e) {
            System.out.println("file 을 찾을 수 없습니다.");
            // 예외가 발생한 경로와 상세 정보를 콘솔에 출력하여 디버깅을 돕습니다.
            e.printStackTrace();
        } 
        // 두 번째 catch 블록: IOException을 처리합니다.
        // FileNotFoundException 이외의 다른 모든 입출력 관련 예외(예: 파일 읽기 실패)가 발생했을 때 이 블록이 실행됩니다.
        // (참고: FileNotFoundException은 IOException의 자식 클래스이므로, 더 구체적인 예외를 먼저 catch해야 합니다.)
        catch (IOException e) {
            System.out.println("입출력 과정에서 문제가 생겼습니다.");
            e.printStackTrace();
        }
    }
}
