package uz.booker.visitor;

public interface Visitor {
    void visit(Text text);
    void visit(Image image);
}
