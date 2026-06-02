package second.shortcuts;

import java.util.List;

public class ClassThatHaveItAll implements InterfaceOne {
    String name;
    Integer number;
    List<Long> list;

    @Override
    public void printMe(String info) {  }

    public List<Long> getList() {
        return list;
    }

    public void setList(List<Long> list) {
        this.list = list;
    }
}
