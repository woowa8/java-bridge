package bridge.controller;

import bridge.domain.Bridge;
import bridge.domain.BridgeMaker;
import bridge.service.BridgeGame;
import bridge.util.BridgeRandomNumberGenerator;
import bridge.view.InputView;
import bridge.view.OutputView;

public class BridgeGameController {
    private final InputView inputView;
    private final OutputView outputView;
    private final BridgeMaker maker;

    public BridgeGameController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.maker = new BridgeMaker(new BridgeRandomNumberGenerator());
    }

    public void run(){
        outputView.printStartMessage();
        Bridge bridge = initBridge();
        System.out.println();

        BridgeGame game = new BridgeGame();
        playGame(game, bridge);

        outputView.printResult(game, bridge);
    }

    public Bridge initBridge(){
        int size = inputView.readBridgeSize();
        return new Bridge(maker.makeBridge(size));
    }

    private void playGame(BridgeGame game, Bridge bridge){
        while(!game.isFinished()) {
            String move = inputView.readMoving();
            boolean success = game.move(move, bridge);

            outputView.printMap(game, bridge);
            System.out.println();

            if(!success) {
                handleFailure(game);
            }
        }
    }

    private void handleFailure(BridgeGame game){
        String choose = inputView.readGameCommand();
        if("R".equals(choose)){
            game.retry();
            return;
        }
        game.gameOver();
    }
}
