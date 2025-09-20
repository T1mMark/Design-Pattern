package uz.booker.visitor;

public class Image implements Element{
    private String fileName;
    private int size; // размер в килобайтах

    public Image(String fileName, int size) {
        this.fileName = fileName;
        this.size = size;
    }

    public String getFileName() {
        return fileName;
    }

    public int getSize() {
        return size;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
