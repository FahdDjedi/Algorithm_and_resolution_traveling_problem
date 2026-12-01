# Algorithm and resolution of the traveling problem

## Compile

From the repository root:

```bat
javac -d out ROAD_TRIP_PROBLEM_RESOLUTION\Classes\*.java
```

## Run

```bat
java -cp out Classes.Main
```

To run the TP4 exercise entry point:

```bat
java -cp out Classes.Exercise
```

The program compares depth-first search, A* with an MST lower bound, and
branch-and-bound on the 5, 10, 15, 20, 25, and 30 first cities.