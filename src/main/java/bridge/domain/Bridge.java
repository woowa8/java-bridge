package bridge.domain;

import java.util.List;

public class Bridge {
    private final List<String> bridge;

    public Bridge(List<String> bridge) {
        validate(bridge);
        this.bridge = bridge;
    }

    // TODO : 내부에 U,D 가 아닌 다른게 들어오면 에러 나게끔 구성
    private void validate(List<String> bridge) {
        for (String s : bridge) {
            if (!"U".equals(s) && !"D".equals(s)) {
                throw new IllegalArgumentException("[ERROR] 다리에는 U나 D만 들어올 수 있습니다.");
            }
        }
    }

    public boolean isEquals(String dir, int ind) {
        if(bridge.get(ind).equals(dir)) {
            return true;
        }
        return false;
    }

    public int getSize() {
        return bridge.size();
    }
}
