package bridge;

import bridge.domain.Bridge;
import bridge.domain.BridgeMaker;
import bridge.service.BridgeGame;
import bridge.util.BridgeRandomNumberGenerator;
import bridge.view.InputView;
import bridge.view.OutputView;

public class Application {

    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        BridgeMaker maker = new BridgeMaker(new BridgeRandomNumberGenerator());

        // 1. 다리 사이즈를 입력 받는다.
        System.out.println("다리 건너기 게임을 시작합니다.");
        System.out.println();
        int size = inputView.readBridgeSize();
        Bridge bridge = new Bridge(maker.makeBridge(size));
        BridgeGame game = new BridgeGame();

        // 2. 반복해서 게임을 진행한다.
        int ind = 0;

        while(ind < size) {
            System.out.println();
            String move = inputView.readMoving();
            boolean isMove = game.move(move, ind, bridge);

            outputView.printMap(game, bridge, ind);

            if(!isMove) {
                String choose = inputView.readGameCommand();
                if("R".equals(choose)){
                    game.retry();
                    ind = 0;
                    continue;
                }
                game.gameOver();    // 성공 실패를 표현하기 위해 게임 오버 처리
                break;
            }
            ind++;
        }

        System.out.println();
        outputView.printResult(game, bridge, ind-1);
    }
}
