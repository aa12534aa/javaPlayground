package second.junit;

public class ProcessQuery {

    HttpQueryClass queryClass;

    public ProcessQuery(HttpQueryClass queryClass) {
        this.queryClass = queryClass;
    }

    public String process() {
        return queryClass.query();
    }

    public String process(String s) {
        return queryClass.query("cos").toUpperCase() + s;
    }

}
