
/**
 * Abstract base class representing a generic electrical appliance.
 * Implements Comparable to define default sorting behavior (by power).
 */
abstract class ElectricalAppliance implements Comparable<ElectricalAppliance> {
    private String name;
    private double powerConsumption; // in Watts
    private double electromagneticRadiation; // arbitrary units (e.g., µT)
    private boolean isPluggedIn;

    /**
     * Constructor for ElectricalAppliance.
     *
     * @param name Name of the appliance.
     * @param powerConsumption Power consumption in Watts.
     * @param electromagneticRadiation Emission level.
     * @throws InvalidApplianceParamException if numeric values are negative.
     */
    public ElectricalAppliance(String name, double powerConsumption, double electromagneticRadiation) 
            throws InvalidApplianceParamException {
        if (powerConsumption < 0 || electromagneticRadiation < 0) {
            throw new InvalidApplianceParamException("Power and radiation must be non-negative.");
        }
        this.name = name;
        this.powerConsumption = powerConsumption;
        this.electromagneticRadiation = electromagneticRadiation;
        this.isPluggedIn = false; // Default state
    }

    // Getters and Setters
    public String getName() { return name; }
    public double getPowerConsumption() { return powerConsumption; }
    public double getElectromagneticRadiation() { return electromagneticRadiation; }
    public boolean isPluggedIn() { return isPluggedIn; }

    /**
     * Plugs the device into the socket.
     */
    public void plugIn() {
        this.isPluggedIn = true;
        System.out.println(name + " is now plugged in.");
    }

    /**
     * Unplugs the device from the socket.
     */
    public void unplug() {
        this.isPluggedIn = false;
        System.out.println(name + " is now unplugged.");
    }

    @Override
    public String toString() {
        return String.format("Appliance{name='%s', power=%.1fW, EMR=%.2f, pluggedIn=%s}", 
                name, powerConsumption, electromagneticRadiation, isPluggedIn);
    }

    @Override
    public int compareTo(ElectricalAppliance other) {
        return Double.compare(this.powerConsumption, other.powerConsumption);
    }
}

/**
 * Subclass representing kitchen appliances (e.g., Fridge, Microwave).
 */
class KitchenAppliance extends ElectricalAppliance {
    public KitchenAppliance(String name, double power, double emr) throws InvalidApplianceParamException {
        super(name, power, emr);
    }
}

/**
 * Subclass representing entertainment appliances (e.g., TV, PC).
 */
class EntertainmentAppliance extends ElectricalAppliance {
    public EntertainmentAppliance(String name, double power, double emr) throws InvalidApplianceParamException {
        super(name, power, emr);
    }
}

/**
 * Subclass representing cleaning appliances (e.g., Vacuum cleaner).
 */
class CleaningAppliance extends ElectricalAppliance {
    public CleaningAppliance(String name, double power, double emr) throws InvalidApplianceParamException {
        super(name, power, emr);
    }
}