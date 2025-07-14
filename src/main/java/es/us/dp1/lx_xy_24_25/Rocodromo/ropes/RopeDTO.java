package es.us.dp1.lx_xy_24_25.Rocodromo.ropes;

public class RopeDTO {
    private String name;
    private int length;

    public RopeDTO(String name, int length) {
        this.name = name;
        this.length = length;
    }

    public String getName() {
        return name;
    }

    public int getLength() {
        return length;
    }
}