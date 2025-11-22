import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents an Apartment containing a collection of electrical appliances.
 * Provides methods to calculate usage, sort, and filter devices.
 */
class Apartment {
    private List<ElectricalAppliance> appliances;

    public Apartment() {
        this.appliances = new ArrayList<>();
    }

    /**
     * Adds an appliance to the apartment.
     * @param appliance The appliance object to add.
     */
    public void addAppliance(ElectricalAppliance appliance) {
        if (appliance != null) {
            appliances.add(appliance);
        }
    }

    /**
     * Calculates the total power consumption of all PLUGGED IN devices.
     * @return Total power in Watts.
     */
    public double calculateTotalPowerConsumption() {
        double totalPower = 0;
        for (ElectricalAppliance app : appliances) {
            if (app.isPluggedIn()) {
                totalPower += app.getPowerConsumption();
            }
        }
        return totalPower;
    }

    /**
     * Sorts the appliances list by power consumption (ascending).
     */
    public void sortByPower() {
        appliances.sort(Comparator.comparingDouble(ElectricalAppliance::getPowerConsumption));
    }

    /**
     * Finds appliances within a specific range of electromagnetic radiation.
     *
     * @param minRange Minimum EMR value.
     * @param maxRange Maximum EMR value.
     * @return A list of matching appliances.
     * @throws InvalidApplianceParamException if range is invalid.
     */
    public List<ElectricalAppliance> findByEmissionRange(double minRange, double maxRange) 
            throws InvalidApplianceParamException {
        
        if (minRange > maxRange || minRange < 0) {
            throw new InvalidApplianceParamException("Invalid range values.");
        }

        return appliances.stream()
                .filter(app -> app.getElectromagneticRadiation() >= minRange 
                            && app.getElectromagneticRadiation() <= maxRange)
                .collect(Collectors.toList());
    }

    /**
     * Prints all appliances currently in the apartment.
     */
    public void printAppliances() {
        if (appliances.isEmpty()) {
            System.out.println("The apartment is empty.");
        } else {
            appliances.forEach(System.out::println);
        }
    }
    
    public List<ElectricalAppliance> getAppliances() {
        return appliances;
    }
}