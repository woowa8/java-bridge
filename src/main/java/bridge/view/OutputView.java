package bridge.view;

import bridge.domain.Bridge;
import bridge.service.BridgeGame;

import java.util.List;

/**
 * 사용자에게 게임 진행 상황과 결과를 출력하는 역할을 한다.
 */
public class OutputView {

    public void printStartMessage(){
        System.out.println("다리 건너기 게임을 시작합니다.");
        System.out.println();
    }

    /**
     * 현재까지 이동한 다리의 상태를 정해진 형식에 맞춰 출력한다.
     * <p>
     * 출력을 위해 필요한 메서드의 인자(parameter)는 자유롭게 추가하거나 변경할 수 있다.
     */
    public void printMap(BridgeGame game, Bridge bridge) {
        List<String> history = game.getMoveHistory();

        String up = buildLine(history, bridge, "U");
        String down = buildLine(history, bridge, "D");

        System.out.println(up);
        System.out.println(down);
    }

    private String buildLine(List<String> history, Bridge bridge, String targetLine){
        StringBuilder stb = new StringBuilder();
        stb.append("[");

        for(int i = 0; i< history.size(); i++){
            if(i > 0){
                stb.append("|");    // 이걸 먼저 그리게 해서 delete를 하지 않아도 되도록 한다.
            }
            String choice = history.get(i);
            stb.append(buildCell(choice, bridge, i, targetLine));
        }
        stb.append("]");
        return stb.toString();
    }
    // 셀 하나 단위로 그리는 로직을 마련
    private String buildCell(String choice, Bridge bridge, int num, String targetLine){
        if(!choice.equals(targetLine)){    // 자기 라인이 아니면 빈칸
            return "   ";
        }
        if(bridge.isEquals(choice,num)){
            return " O ";
        }
        return " X ";
    }

    /**
     * 게임의 최종 결과를 정해진 형식에 맞춰 출력한다.
     * <p>
     * 출력을 위해 필요한 메서드의 인자(parameter)는 자유롭게 추가하거나 변경할 수 있다.
     */
    public void printResult(BridgeGame game, Bridge bridge) {
        System.out.println("최종 게임 결과");

        printMap(game, bridge);
        System.out.println();

        if(!game.isSuccess()){
            System.out.println("게임 성공 여부: 실패");
        }else{
            System.out.println("게임 성공 여부: 성공");
        }

        System.out.println("총 시도한 횟수: " + game.getTryCount());
    }
}
