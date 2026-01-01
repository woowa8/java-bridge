package bridge.service;

import bridge.domain.Bridge;

import java.util.ArrayList;
import java.util.List;

/**
 * 다리 건너기 게임을 관리하는 클래스
 */
public class BridgeGame {
    // TODO : 이동 상태를 표현할 필드 필요
    private List<String> moveHistory;
    // TODO : 이동 횟수를 표현할 필드 필요
    private int moveCount;
    private boolean gameOver;

    public BridgeGame() {
        this.moveHistory = new ArrayList<String>();
        this.moveCount = 1;
        gameOver = false;
    }

    public List<String> getMoveHistory() {
        return moveHistory;
    }

    public int getMoveCount() {
        return moveCount;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    /**
     * 사용자가 칸을 이동할 때 사용하는 메서드
     * <p>
     * 이동을 위해 필요한 메서드의 반환 타입(return type), 인자(parameter)는 자유롭게 추가하거나 변경할 수 있다.
     */
    public boolean move(String move, int ind, Bridge bridge) {
        moveHistory.add(move); // 히스토리에 추가하기
        // move가 현재 bridge의 ind와 같은지 보기
        if(bridge.isEquals(move, ind)){
            return true;
        }
        return false;
    }

    /**
     * 사용자가 게임을 다시 시도할 때 사용하는 메서드
     * <p>
     * 재시작을 위해 필요한 메서드의 반환 타입(return type), 인자(parameter)는 자유롭게 추가하거나 변경할 수 있다.
     */
    public void retry() {
        moveHistory.clear();
        moveCount++;
    }

    public void gameOver() {
        gameOver = true;
    }
}
