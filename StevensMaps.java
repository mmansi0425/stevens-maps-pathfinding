package pa3;

import java.io.File;
import java.util.*;

public class StevensMaps {
    public static List<Location> parseFile(File file) {
        try {
            Scanner sc = new Scanner(file);

            int n = Integer.parseInt(sc.nextLine().trim());
            List<Location> locations = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                locations.add(new Location(sc.nextLine().trim()));
            }

            int m = Integer.parseInt(sc.nextLine().trim());

            for (int i = 0; i < m; i++) {
                int start = sc.nextInt();
                int end = sc.nextInt();
                double length = sc.nextDouble();
                if (sc.hasNextLine()) sc.nextLine();

                if (start < 0 || start >= n || end < 0 || end >= n) {
                    return null;
                }

                Location s = locations.get(start);
                Location e = locations.get(end);

                Connection c = new Connection(s, e, length);
                s.addConnection(c);
                e.addConnection(c.reverse());
            }

            sc.close();
            return locations;

        } catch (Exception e) {
            return null;
        }
    }

    ////////////////////////////////////////////////////////////////////////////
    public static Path shortestPath(Location start, Location end) {
        PriorityQueue<Path> pq = new PriorityQueue<>(new Path.PathComparator());
        Set<Location> visited = new HashSet<>();

        pq.add(new Path(start));

        while (!pq.isEmpty()) {
            Path current = pq.poll();
            Location currentEnd = current.getEnd();

            if (currentEnd == end) {
                return current;
            }

            if (visited.contains(currentEnd)) {
                continue;
            }

            visited.add(currentEnd);

            for (Connection conn : currentEnd.getOutgoingConnections()) {
                if (!visited.contains(conn.getEnd())) {
                    pq.add(current.extend(conn));
                }
            }
        }

        return null;
    }

    private static Location findLocation(List<Location> locations, String name) {
        for (Location loc : locations) {
            if (loc.getName().equals(name)) {
                return loc;
            }
        }
        return null;
    }

    ////////////////////////////////////////////////////////////////////////////
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("There is no task file provided.");
            return;
        }

        try {
            Scanner sc = new Scanner(new File(args[0]));

            String mapFileName = sc.nextLine().trim();
            List<Location> locations = parseFile(new File(mapFileName));

            if (locations == null) {
                System.out.println("This is an Invalid map file.");
                return;
            }

            int T = Integer.parseInt(sc.nextLine().trim());

            for (int i = 0; i < T; i++) {
                String startName = sc.nextLine().trim();
                String endName = sc.nextLine().trim();

                Location start = findLocation(locations, startName);
                Location end = findLocation(locations, endName);

                if (start == null || end == null) {
                    System.out.println("Invalid locations.");
                    continue;
                }

                Path path = shortestPath(start, end);

                if (path == null) {
                    System.out.println("There was no path found.");
                    continue;
                }

                System.out.printf("Distance from %s to %s: %.6f\n",
                        startName, endName, path.getLength());

                System.out.println("Locations Along Path:");
                for (Location loc : path) {
                    System.out.println("    " + loc.getName());
                }
            }

            sc.close();

        } catch (Exception e) {
            System.out.println("Error reading task file.");
        }
    }
}