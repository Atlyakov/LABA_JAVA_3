package ru.Atlyakov.cityes;

import java.util.List;

public class BidirectionalCity extends CityOne {

    public BidirectionalCity(String name) {
        super(name);
    }

    public BidirectionalCity(String name, List<CityOne.Path> initialPaths) {
        super(name, initialPaths);
    }

    @Override
    public void addPath(CityOne target, int cost) {
        if (target == null || target == this) {
            return;
        }

        upsertPath(this.paths, target, cost);
        upsertPath(target.paths, this, cost);
    }

    private void upsertPath(List<CityOne.Path> list, CityOne destination, int cost) {
        for (CityOne.Path p : list) {
            if (p.getTarget() == destination) {
                p.setCost(cost);
                return;
            }
        }
        list.add(new CityOne.Path(destination, cost));
    }
}