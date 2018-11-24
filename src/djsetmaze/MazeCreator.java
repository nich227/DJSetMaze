/*
 * nkc160130
 * Due: 11/24/18
 */
package djsetmaze;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Creates a random maze given rows and column sizes.
 * @author Kevin Chen
 */
public class MazeCreator
{
    private static final int BOTTOM = 2;
    private static final int RIGHT = 3;

    private int rows, cols;

    //Accessors
    public int getSize(){return rows*cols;}
    public int getRows(){return rows;}
    public int getCols(){return cols;}

    //Mutators
    public void setRows(int r){rows = r;}
    public void setCols(int c){cols = c;}

    private static class Wall
    {
        private final int cell;
        private final int neighbor;
        private final int direction;

        private Wall(int cell, int neighbor, int direction)
        {
            this.cell = cell;
            this.neighbor = neighbor;
            this.direction = direction;
        }
    }

    public MazeCreator(int r, int c)
    {
        rows = r;
        cols = c;
        validateDimensions();
    }

    private void validateDimensions()
    {
        if(rows < 1 || cols < 1 || (rows == 1 && cols == 1))
            throw new IllegalArgumentException("Maze must have positive dimensions and at least two cells.");
    }

    public Block[] generateMaze()
    {
        //Also validate here in case the dimensions were changed through mutators
        validateDimensions();

        DisjSets maze;
        Block[] mazeGUI;
        maze = new DisjSets(getSize());
        mazeGUI = new Block[getSize()];
        for(int i=0; i<getSize(); i++)
            mazeGUI[i] = new Block();

        //Knock out walls for first and last blocks
        mazeGUI[0].knockLeft();
        mazeGUI[0].knockTop();
        mazeGUI[getSize()-1].knockBottom();
        mazeGUI[getSize()-1].knockRight();

        //Each interior wall is a possible connection between two cells
        List<Wall> walls = new ArrayList<>();
        for(int row=0; row<rows; row++)
        {
            for(int col=0; col<cols; col++)
            {
                int cell = row * cols + col;
                if(col + 1 < cols)
                    walls.add(new Wall(cell, cell + 1, RIGHT));
                if(row + 1 < rows)
                    walls.add(new Wall(cell, cell + cols, BOTTOM));
            }
        }

        //A random wall order gives randomized Kruskal's algorithm without retries
        Collections.shuffle(walls);

        int setsRemaining = getSize();
        for(Wall wall : walls)
        {
            int root1 = maze.find(wall.cell);
            int root2 = maze.find(wall.neighbor);

            //They are disjoint
            if(root1 != root2)
            {
                maze.union(root1, root2);
                setsRemaining--;

                //Remove the shared wall from both cells
                switch(wall.direction)
                {
                    //Bottom wall out
                    case BOTTOM:
                        mazeGUI[wall.cell].knockBottom();
                        mazeGUI[wall.neighbor].knockTop();
                        break;
                    //Right wall out
                    case RIGHT:
                        mazeGUI[wall.cell].knockRight();
                        mazeGUI[wall.neighbor].knockLeft();
                        break;
                }

                if(setsRemaining == 1)
                    break;
            }
        }

        return mazeGUI;
    }



}
