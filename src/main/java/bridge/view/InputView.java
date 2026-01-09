package bridge.view;

import bridge.domain.BridgeMaker;
import camp.nextstep.edu.missionutils.Console;

import java.util.function.Supplier;

/**
 * 사용자로부터 입력을 받는 역할을 한다.
 */
public class InputView {

    /**
     * 다리의 길이를 입력받는다.
     */
    public int readBridgeSize() {
        return retryOnError(() -> {
            System.out.println("다리의 길이를 입력해주세요.");
            String len = Console.readLine();

            if(!len.matches("[0-9]+")){  // 숫자가 아닐 경우
                throw new IllegalArgumentException("[ERROR] 다리 길이 입력은 숫자만 가능합니다.");
            }
            return Integer.parseInt(len);
        });
    }

    /**
     * 사용자가 이동할 칸을 입력받는다.
     */
    public String readMoving() {
        return retryOnError(() -> {
            System.out.println("이동할 칸을 선택해주세요. (위: U, 아래: D)");
            String dir = Console.readLine();

            if(!"U".equals(dir) && !"D".equals(dir)){
                throw new IllegalArgumentException("[ERROR] 이동 칸은 U또는 D만 입력 가능합니다.");
            }
            return dir;
        });
    }

    /**
     * 사용자가 게임을 다시 시도할지 종료할지 여부를 입력받는다.
     */
    public String readGameCommand() {
        return retryOnError(() -> {
            System.out.println("게임을 다시 시도할지 여부를 입력해주세요. (재시도: R, 종료: Q)");
            String status = Console.readLine();

            if(!"R".equals(status) && !"Q".equals(status)){
                throw new IllegalArgumentException("[ERROR] 종료 여부는 R또는 Q만 입력 가능합니다.");
            }
            return status;
        });
    }

    private <T> T retryOnError(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
