package pa3;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Comparator;

public class Path implements Iterable<Location> {

    private List<Location> locations;
    private double totalLength;

    public Path(Location start) {
        this.locations = new ArrayList<>();
        this.locations.add(start);
        this.totalLength = 0.0;
    }

    private Path(List<Location> locations, double totalLength) {
        this.locations = locations;
        this.totalLength = totalLength;
    }

    public Path extend(Connection connection) {
        if (connection.getStart() != getEnd()) {
            throw new EdgeConsistencyException("Not a valid extension", connection);
        }
        List<Location> newLocations = new ArrayList<>(this.locations);
        newLocations.add(connection.getEnd());
        return new Path(newLocations, this.totalLength + connection.getLength());
    }
    //////////////////////////////////////////////////
    public double getLength() {
        return totalLength;
    }
    //////////////////////////////////////////////////

    public Location getEnd() {
        return locations.get(locations.size() - 1);
    }
    //////////////////////////////////////////////////

    public Iterator<Location> iterator() {
        return locations.iterator();
    }
    //////////////////////////////////////////////////
    public static class PathComparator implements Comparator<Path> {
        @Override
        public int compare(Path p1, Path p2) {
            return Double.compare(p1.getLength(), p2.getLength());
        }
    }
}