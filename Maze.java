import java.util.Scanner; 

public class Maze 
{
    String[][] maze = new String[16][16];
    int x_loc; 
    int y_loc; 
    int goal_x;
    int goal_y;
    Scanner scanner = new Scanner(System.in);
    String user_input;

    public Maze()
    {
        for (int i = 0; i < maze.length; i++)
        {
            for (int j = 0; j < maze[i].length; j++)
            {
                maze[i][j] = "#";
            }
        }

        int x = (int) (Math.random() * 16);
        int y = (int) (Math.random() * 16);
        maze[x][y] = "0";
        this.x_loc = x; 
        this.y_loc = y;

        
        this.goal_x = (int) (Math.random() * 16);
        this.goal_y = (int) (Math.random() * 16);

        while (goal_x == x_loc && goal_y == y_loc)
        {
            this.goal_x = (int) (Math.random() * 16);
            this.goal_y = (int) (Math.random() * 16);
        }

        maze[goal_x][goal_y] = "G";

    }

    public void print_maze()
    {
        for (int i = 0; i < maze.length; i++)
        {
            for (int j = 0; j < maze[i].length; j++)
            {
                System.out.print(maze[i][j]);
            }

            System.out.println("");
        }
        System.out.println("-----------------");
    }

    public void user_int()
    {
        System.out.println("Welcome to maze game!");
        System.out.println("The circle represents your character");
        System.out.println("Your goal is to progress towards the goal");
        System.out.println("To move up press w, down s, left, a, right d");

        this.print_maze();

        while (x_loc != goal_x || y_loc != goal_y)
        {
            this.user_input = scanner.nextLine();
            while (!user_input.equals("w") && !user_input.equals("s") && !user_input.equals("a") && !user_input.equals("d"))
            {
                System.out.print("enter w, s, a, or d");
                this.user_input = scanner.nextLine();
            }
            if (this.user_input.equals("w"))
            {
                move_up();
            }
            else if (this.user_input.equals("s"))
            {
                move_down();
            }
            else if (this.user_input.equals("a"))
            {
                move_left();
            }
            else
            {
                move_right();
            }

            if (x_loc == goal_x && y_loc == goal_y)
            {
                System.out.print("You WIN!");
                break;
            }

        } 
       

        
    }

    
    public void move_up()
    {
        if (x_loc > 0)
        {
            x_loc --;

            maze[x_loc+1][y_loc] = "#";
            maze[x_loc][y_loc] = "0";
            print_maze();
        }
    }

    public void move_down()
    {
        if (x_loc < 15)
        {
            x_loc ++;

            maze[x_loc-1][y_loc] = "#";
            maze[x_loc][y_loc] = "0";
            print_maze();
        }
    }

    public void move_left()
    {
        if (y_loc > 0)
        {
            y_loc --;
            maze[x_loc][y_loc+1] = "#";
            maze[x_loc][y_loc] = "0";
            print_maze();
        }
    }

    public void move_right()
    {
        if (y_loc < 15)
        {
            y_loc ++;
            maze[x_loc][y_loc-1] = "#";
            maze[x_loc][y_loc] = "0";
            print_maze();
        }
    }
}