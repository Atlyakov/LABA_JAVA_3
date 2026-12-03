package ru.Atlyakov.cityes;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CityOne {

    public static class Path {
        private final CityOne target;
        private int cost;

        public Path(CityOne target, int cost) {
            this.target = target;
            this.cost = cost;
        }

        public CityOne getTarget() {
            return target;
        }

        public int getCost() {
            return cost;
        }

        public void setCost(int cost) {
            this.cost = cost;
        }
    }

    private String name;
    protected List<Path> paths = new ArrayList<>();

    public CityOne(String name) {
        this.name = name;
    }

    public CityOne(String name, List<Path> initialPaths) {
        this.name = name;
        if (initialPaths != null) {
            for (Path p : initialPaths) {
                if (p != null) {
                    addPath(p.getTarget(), p.getCost());
                }
            }
        }
    }

    public String getName() {
        return name;
    }

    public void addPath(CityOne target, int cost) {
        if (target == null || target == this) {
            return;
        }
        for (Path p : paths) {
            if (p.getTarget() == target) {
                p.setCost(cost);
                return;
            }
        }
        paths.add(new Path(target, cost));
    }

    public void removePath(CityOne target) {
        if (target == null) {
            return;
        }
        paths.removeIf(p -> p.getTarget() == target);
    }

    // Задание 6.5
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CityOne other)) {
            return false;
        }
        if (this.paths.size() != other.paths.size()) {
            return false;
        }

        for (Path myPath : this.paths) {
            if (!containsMatchingPath(other.paths, myPath)) {
                return false;
            }
        }
        return true;
    }

    private boolean containsMatchingPath(List<Path> targetList, Path expected) {

        String expectedName = (expected.getTarget() != null) ? expected.getTarget().getName() : null;
        for (Path candidate : targetList) {
            String candidateName = (candidate.getTarget() != null) ? candidate.getTarget().getName() : null;
            if (Objects.equals(expectedName, candidateName) && expected.getCost() == candidate.getCost()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int hashCode() {
        int sum = 0;
        for (Path p : paths) {
            String targetName = (p.getTarget() != null) ? p.getTarget().getName() : null;
            sum += Objects.hash(targetName, p.getCost());
        }
        return sum;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name + " [");
        for (int i = 0; i < paths.size(); i++) {
            Path p = paths.get(i);
            sb.append(p.getTarget().getName()).append(":").append(p.getCost());
            if (i < paths.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.append("]").toString();
    }
}