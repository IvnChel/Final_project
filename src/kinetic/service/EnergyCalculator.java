package kinetic.service;

import kinetic.model.Body;
import kinetic.model.EnergyReport;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class EnergyCalculator {

    public double totalEnergy(Collection<Body> bodies) {
        double total = 0;
        for (Body body : bodies) {
            total += body.kineticEnergy();
        }
        return total;
    }

    public Optional<Body> findMaxEnergy(Collection<Body> bodies) {
        return bodies.stream().max(Comparator.comparingDouble(Body::kineticEnergy));
    }

    public List<EnergyReport> buildRanking(Collection<Body> bodies) {
        return bodies.stream()
                .map(body -> new EnergyReport(body.getName(), body.getType(), body.kineticEnergy()))
                .sorted(Comparator.comparingDouble(EnergyReport::energy).reversed())
                .toList();
    }
}
