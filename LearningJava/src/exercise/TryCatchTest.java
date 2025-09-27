package exercise;

public class TryCatchTest {
    public static void main(String[] args) {
        // 1. 프로그램 시작을 알리는 메시지를 콘솔에 출력합니다.
        System.out.println("메인 메소드 실행합니다.");

        // 2. try 블록: 예외가 발생할 가능성이 있는 코드를 이 안에 작성합니다.
        try {
            // 변수 i를 10으로 초기화합니다.
            // 만약 이 값을 0으로 바꾸면 ArithmeticException이 발생합니다.
            int i = 10;
            
            // 50을 i로 나누는 산술 연산을 수행합니다.
            int data = 50 / i;
            
            // 예외가 발생하지 않았으므로, 연산 결과를 출력합니다.
            System.out.println("data : " + data);
        } 
        // 3. catch 블록: try 블록 안에서 ArithmeticException이 발생했을 경우에만 실행됩니다.
        catch (ArithmeticException e) {
            // 예외가 발생했음을 알리는 사용자 정의 메시지를 출력합니다.
            System.out.println("0으로는 나눌 수 가 없습니다.");
            
            // 예외 상황에 대한 대체 결과(0)를 출력합니다.
            System.out.println("data : " + 0);
            
            // e.printStackTrace()는 어떤 예외가 어디서 발생했는지 상세한 정보를 콘솔에 출력하여
            // 개발자가 오류를 쉽게 찾을 수 있도록 도와줍니다.
            e.printStackTrace();
        }

        // 4. try-catch 구문이 끝난 후 실행되는 코드입니다.
        // 예외가 발생하든 안 하든 이 부분은 항상 실행됩니다. (catch 블록에서 프로그램이 종료되지 않는 한)
        System.out.println("메인 메소드 종료합니다.");
    }
}
