/**
 * Custom exception thrown when appliance parameters (like power or radiation) 
 * are invalid (e.g., negative numbers).
 */
class InvalidApplianceParamException extends Exception {
    public InvalidApplianceParamException(String message) {
        super(message);
    }
}