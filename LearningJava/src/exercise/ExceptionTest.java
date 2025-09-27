package exercise;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class ExceptionTest {
    // main 메소드가 FileNotFoundException을 던질(throws) 수 있다고 선언합니다.
    // 이는 makeCheckException() 메소드가 던지는 예외를 처리하지 않고,
    // 이 메소드를 호출한 상위 환경(JVM)으로 책임을 넘기겠다는 의미입니다.
    public static void main(String[] args) throws FileNotFoundException {
        System.out.println("메인메소드 실행합니다.");

        // 1. Unchecked Exception을 발생시키는 메소드를 호출합니다.
        // 이 메소드 안에서 예외가 발생하고 처리되지 않으므로, 프로그램은 여기서 비정상적으로 종료됩니다.
        makeUncheckException();

        // 🚨 위 라인에서 프로그램이 종료되기 때문에 아래의 코드는 절대 실행되지 않습니다.
        makeCheckException();
        System.out.println("메인메소드 종료합니다.");
    }

    /**
     * Unchecked Exception (RuntimeException)을 발생시키는 메소드입니다.
     * Unchecked Exception은 컴파일 시점에는 확인되지 않고, 실행 중에 발생할 수 있는 예외입니다.
     * (예: NullPointerException, ArrayIndexOutOfBoundsException 등)
     * 컴파일러가 예외 처리를 강제하지 않습니다.
     */
    public static void makeUncheckException() {
        // 크기가 10인 배열을 생성합니다 (인덱스는 0부터 9까지).
        int[] intArr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        // 존재하지 않는 인덱스인 10에 접근하려고 시도합니다.
        int index = 10;

        // 이 라인에서 ArrayIndexOutOfBoundsException (Unchecked Exception)이 발생합니다.
        System.out.println("값 : " + intArr[index]);
    }

    /**
     * Checked Exception을 발생시키는 메소드입니다.
     * Checked Exception은 컴파일 시점에 반드시 처리해야 하는 예외입니다.
     * (예: IOException, FileNotFoundException, SQLException 등)
     * try-catch로 감싸거나, 메소드 시그니처에 'throws'를 명시하여 예외 처리 책임을 호출자에게 넘겨야 합니다.
     * @throws FileNotFoundException - 파일을 찾지 못했을 때 발생하는 예외
     */
    public static void makeCheckException() throws FileNotFoundException {
        // 파일을 나타내는 File 객체를 생성합니다.
        File file = new File("src/exercise/test");
        // 파일을 읽기 위해 FileInputStream을 생성합니다.
        // 이 과정에서 파일이 존재하지 않으면 FileNotFoundException (Checked Exception)이 발생할 수 있습니다.
        // 이 예외를 처리하기 위해 메소드 선언부에 'throws FileNotFoundException'이 추가되었습니다.
        FileInputStream fs = new FileInputStream(file);

        System.out.println("fs 실행됩니다.");
    }
}
