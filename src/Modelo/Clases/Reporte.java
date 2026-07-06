package Modelo.Clases;

import java.util.List;

public class Reporte {
    private final int column;
    private final List<String> heading;
    private final List<String> data; 

    public Reporte(int column, List heading, List data) {
        this.column = column;
        this.heading = heading;
        this.data = data;
    }

    public int getColumn() {
        return column;
    }

    public List getHeading() {
        return heading;
    }

    public List getData() {
        return data;
    }
    
    
}
