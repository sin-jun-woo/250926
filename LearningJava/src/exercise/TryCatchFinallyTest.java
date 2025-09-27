package exercise;

public class TryCatchFinallyTest {
    public static void main(String[] args) {

        // 1. 프로그램 시작을 알리는 메시지를 콘솔에 출력합니다.
        System.out.println("메인 메소드가 실행됩니다.");

        // 2. try 블록: 예외 발생 가능성이 있는 코드를 감싸는 영역입니다.
        try {
            // Integer 타입의 변수 myInt를 10으로 초기화합니다.
            Integer myInt = 10;
            // 100을 10으로 나누는 연산을 수행합니다. 예외가 발생하지 않습니다.
            Integer data = 100 / myInt;

            // Integer 타입의 변수 myInt2를 14로 초기화합니다.
            Integer myInt2 = 14;
            // myInt2가 14와 같은지 확인합니다. 조건이 참(true)이므로,
            // return 문이 실행되어 main 메소드를 즉시 종료하려고 시도합니다.
            if(myInt2 == 14) return;

            // 위의 return 문 때문에 이 코드는 절대 실행되지 않습니다. (Unreachable code)
            System.out.println("data : " + data);
        } 
        // 3. catch 블록: try 블록에서 ArithmeticException이 발생했을 때 실행됩니다.
        // 이 예제에서는 0으로 나누는 연산이 없으므로 이 블록은 실행되지 않습니다.
        catch (ArithmeticException e) {
            System.out.println("myInt는 0이 될 수 없습니다.");
            e.printStackTrace();
        }
        // 4. finally 블록: 이 블록은 try 블록의 실행이 어떻게 끝나든 (정상 종료, 예외 발생, return 문)
        // 상관없이 '항상' 실행되는 것을 보장합니다.
        finally {
            System.out.println("여기는 무조건 실행되는 finally 영역입니다.");
        }

        // 5. try 블록 안의 return 문 때문에 main 메소드가 이미 종료되었으므로,
        // 이 코드는 절대 실행되지 않습니다. (Unreachable code)
        System.out.println("메인 메소드가 종료됩니다.");
    }
}
