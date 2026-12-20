package problems;

import java.util.Arrays;
import java.util.List;

/****
 * MARS ROVERS
 * A squad of robotic rovers are to be landed by NASA on a plateau on Mars.
 * This plateau, which is curiously rectangular, must be navigated by the rovers so that
 * their on-board cameras can get a complete view of the surrounding terrain to send back
 * to Earth.
 * A rover's position is represented by a combination of an x and y co-ordinates and a
 * letter representing one of the four cardinal compass points. The plateau is divided up
 * into a grid to simplify navigation. An example position might be 0, 0, N, which means the
 * rover is in the bottom left corner and facing North.
 * To control a rover, NASA sends a simple string of letters. The possible letters are 'L', 'R'
 * and 'M'. 'L' and 'R' makes the rover spin 90 degrees left or right respectively, without
 * moving from its current spot.
 * 'M' means move forward one grid point and maintain the same heading.
 * Assume that the square directly North from (x, y) is (x, y+1).
 */
public class MarsRoverProblem {
    String [] directionArr={"N","E","S","W"};

    public enum Direction {
        NORTH("N"),
        EAST("E"),
        SOUTH("S"),
        WEST("W");

        String value;

        Direction(String value ) {
            this.value = value;
        }
    }

    public enum Params {
        SIZE,
        INITAL_COORDINATES,
        MOVES,
        RESULT
    }

    public static void main(String[] args){
        MarsRoverProblem roverProblem = new MarsRoverProblem();

        List<String []> params = Arrays.asList(
                new String[]{ "5 5","1 2 N","LMLMLMLMM","3 3 E"},
                new String[]{ "5 5","3 3 E","MMRMMRMRRM","5 1 E"}
        );

        for(String[] rover: params){
            System.out.println(roverProblem.processParams(rover));
        }
    }


    public String processParams(String[] params){
        String[] initialCordinateStrArr = params[Params.INITAL_COORDINATES.ordinal()].split(" ");
        return navigateRovers(
                Arrays.stream(params[Params.SIZE.ordinal()].split(" ")).mapToInt(Integer::parseInt).toArray(),
                Arrays.stream(Arrays.copyOf(initialCordinateStrArr,2)).mapToInt(Integer::parseInt).toArray(),
                initialCordinateStrArr[2],
                params[Params.MOVES.ordinal()].split(""));
    }

    public String navigateRovers(int[] planteauSize, int[] initialCordinates, String initialDirection, String[] moves){
        String finalDirection = initialDirection;
        int[]  finalCordinates = initialCordinates;

        for(String move: moves){
            if(move.equals("M")){
                finalCordinates = movePosition(finalDirection, finalCordinates);
            } else {
                finalDirection = movePointing(finalDirection, move);
            }
        }

        return finalCordinates[0] + " " + finalCordinates[1] + " " + finalDirection;
    }

    public int[] movePosition(String currentPointing, int[] coordinates){
        switch (currentPointing){
            case "N":
                coordinates[1]++;
                break;
            case "S":
                coordinates[1]--;
                break;
            case "E":
                coordinates[0]++;
                break;
            case "W":
                coordinates[0]--;
                break;
        }
        return coordinates;
    }
    public String movePointing(String currentPointing, String move){
        String newPointing = "";
        switch (currentPointing){
            case "N":
                newPointing = (move.equals("R")) ? "E" : "W";
                break;
            case "S":
                newPointing = (move.equals("R")) ? "W" : "E";
                break;
            case "E":
                newPointing = (move.equals("R")) ? "S" : "N";
                break;
            case "W":
                newPointing = (move.equals("R")) ? "N" : "S";
                break;
        }
        return newPointing;
    }
}
