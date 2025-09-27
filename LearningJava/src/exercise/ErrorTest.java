package exercise;

// 이 클래스는 Java의 'Error'에 대해 설명하기 위한 예제입니다.
// 'Error'는 시스템 레벨의 심각한 문제(예: 메모리 부족, 스택 오버플로우)를 나타내며,
// 프로그램이 일반적으로 복구할 수 없는 상태임을 의미합니다.
// 'Exception'과 달리 개발자가 코드 내에서 처리(catch)하는 것을 권장하지 않습니다.
public class ErrorTest {

    // Java 애플리케이션의 시작점인 main 메소드입니다.
    public static void main(String[] args) {
        // 현재 코드에는 Error를 발생시키는 코드가 없으며, 단순히 메시지만 출력합니다.
        System.out.println("메인메소드 실행합니다.");
        System.out.println("메인메소드 실행합니다. 2");

        // --- 참고: Error 발생 예시 ---
        // 아래 주석 처리된 코드는 StackOverflowError를 의도적으로 발생시키는 예시입니다.
        // main 메소드가 자기 자신을 무한히 호출(재귀 호출)하여
        // 메소드 호출 정보를 저장하는 '콜 스택(Call Stack)' 메모리를 모두 소진하게 만듭니다.
        // 이 코드의 주석을 해제하고 실행하면 프로그램이 StackOverflowError와 함께 비정상적으로 종료됩니다.
        // main(null);
    }
}
