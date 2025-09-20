package uz.booker.visitor;

public class DocumentVisitor implements Visitor{
    private int totalCharacters = 0;
    private int totalSize = 0;

    @Override
    public void visit(Text text) {
        totalCharacters += text.getContent().length();
        System.out.println("Количество символов в тексте: " + text.getContent().length());
    }

    @Override
    public void visit(Image image) {
        totalSize += image.getSize();
        System.out.println("Размер изображения " + image.getFileName() + ": " + image.getSize() + " KB");
    }

    public void printResults() {
        System.out.println("Общее количество символов: " + totalCharacters);
        System.out.println("Общий размер изображений: " + totalSize + " KB");
    }
}
