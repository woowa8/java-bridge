package bridge.view;

import bridge.domain.Bridge;
import bridge.service.BridgeGame;

/**
 * 사용자에게 게임 진행 상황과 결과를 출력하는 역할을 한다.
 */
public class OutputView {

    /**
     * 현재까지 이동한 다리의 상태를 정해진 형식에 맞춰 출력한다.
     * <p>
     * 출력을 위해 필요한 메서드의 인자(parameter)는 자유롭게 추가하거나 변경할 수 있다.
     */
    public void printMap(BridgeGame game, Bridge bridge, int ind) {
        StringBuilder up = new StringBuilder();
        StringBuilder down = new StringBuilder();

        up.append("[ ");
        down.append("[ ");

        for(int i = 0; i<=ind; i++){
            String input = "O";
            if(!bridge.isEquals(game.getMoveHistory().get(i),i)){
                input = "X";
            }

            if("U".equals(game.getMoveHistory().get(i))){
                up.append(input);
                down.append(" ");
            }else{
                down.append(input);
                up.append(" ");
            }

            up.append(" | ");
            down.append(" | ");
        }
        up.delete(up.length()-3, up.length());
        down.delete(down.length()-3, down.length());
        up.append(" ]");
        down.append(" ]");

        System.out.println(up.toString());
        System.out.println(down.toString());
    }

    /**
     * 게임의 최종 결과를 정해진 형식에 맞춰 출력한다.
     * <p>
     * 출력을 위해 필요한 메서드의 인자(parameter)는 자유롭게 추가하거나 변경할 수 있다.
     */
    public void printResult(BridgeGame game, Bridge bridge, int ind) {
        System.out.println("최종 게임 결과");

        printMap(game, bridge, ind);
        System.out.println();

        if(game.isGameOver()){
            System.out.println("게임 성공 여부: 실패");
        }else{
            System.out.println("게임 성공 여부: 성공");
        }

        System.out.println("총 시도한 횟수: " + game.getMoveCount());
    }
}
