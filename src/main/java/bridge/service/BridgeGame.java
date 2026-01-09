package bridge.service;

import bridge.domain.Bridge;

import java.util.ArrayList;
import java.util.List;

/**
 * 다리 건너기 게임을 관리하는 클래스
 */
public class BridgeGame {
    private List<String> moveHistory;
    private int currentPosition;    // 현재 위치를 여기에 저장한다.
    private int tryCount;
    private boolean isGameOver;
    private boolean isSuccess;

    public BridgeGame() {
        this.moveHistory = new ArrayList<>();
        this.currentPosition = 0;
        this.tryCount = 1;
        this.isGameOver = false;
        this.isSuccess = false;
    }

    /**
     * 사용자가 칸을 이동할 때 사용하는 메서드
     * <p>
     * 이동을 위해 필요한 메서드의 반환 타입(return type), 인자(parameter)는 자유롭게 추가하거나 변경할 수 있다.
     */
    public boolean move(String move, Bridge bridge) {
        moveHistory.add(move); // 히스토리에 추가하기
        boolean success = bridge.isEquals(move, currentPosition);
        if(success){
            currentPosition++;
            checkSuccess(bridge);
        }
        return success;
    }

    private void checkSuccess(Bridge bridge) {
        if (currentPosition == bridge.getSize()) {    // 게임 종료 여부를 이렇게 표현
            isSuccess = true;    // 성공 여부와 게임 종료 여부를 따로 두는 것이 포인트이다.
            isGameOver = true;
        }
    }

    /**
     * 사용자가 게임을 다시 시도할 때 사용하는 메서드
     * <p>
     * 재시작을 위해 필요한 메서드의 반환 타입(return type), 인자(parameter)는 자유롭게 추가하거나 변경할 수 있다.
     */
    public void retry() {
        moveHistory.clear();
        currentPosition = 0;
        tryCount++;
    }

    public void gameOver() {
        isGameOver = true;
        // isSuccess는 false 유지 (실패로 종료)
    }

    public boolean isFinished() {
        return isGameOver;
    }

    public boolean isSuccess() {
        return isSuccess;
    }

    public List<String> getMoveHistory() {
        return moveHistory;
    }

    public int getTryCount() {
        return tryCount;
    }
}
