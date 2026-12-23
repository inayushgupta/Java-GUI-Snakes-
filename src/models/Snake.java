package models;

import java.util.ArrayDeque;
import java.util.Deque;

public class Snake {

    public enum Direction {UP, DOWN, LEFT, RIGHT}

    private ArrayDeque<Cell> snakeBody = new ArrayDeque<>();
    private Direction currDirection = Direction.RIGHT;
    private Direction nextDirection = Direction.LEFT;

    public void reset(int startRow, int startCol) {
        snakeBody.clear();
        snakeBody.add(new Cell(startRow, startCol));
        snakeBody.add(new Cell(startRow, startCol-1));
        snakeBody.add(new Cell(startRow, startCol-2));

        currDirection = Direction.RIGHT;
        nextDirection = Direction.RIGHT;
    }

    public void setDirection(Direction newDir) {
        if (
                (newDir == Direction.UP && currDirection == Direction.DOWN)
                || (newDir == Direction.DOWN && currDirection == Direction.UP)
                || (newDir == Direction.LEFT && currDirection == Direction.RIGHT)
                || (newDir == Direction.RIGHT && currDirection == Direction.LEFT)
        ) {return;};

        nextDirection = newDir;
    }

    public Cell getNextHead() {
        currDirection = nextDirection;
        Cell head = snakeBody.getFirst();
        return switch (currDirection) {
            case UP ->
                new Cell(head.getRow() - 1, head.getCol());

            case DOWN ->
                new Cell(head.getRow() + 1, head.getCol());

            case LEFT ->
                new Cell(head.getRow(), head.getCol() - 1);

            case RIGHT ->
                new Cell(head.getRow(), head.getCol() + 1);
        };
    }

    public void move(Cell newHead, boolean grow) {
        snakeBody.addFirst(newHead);
        if (!grow) {
            snakeBody.removeLast();
        }
    }

    public boolean occupies(Cell cell) {
        return snakeBody.contains(cell);
    }

    public Deque<Cell> getBody() {
        return snakeBody;
    }

}


