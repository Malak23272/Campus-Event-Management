package policy;

import java.util.Arrays;
import java.util.List;

public class PolicyFactory {
    public static RegistrationPolicy create(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Policy type cannot be null");
        }
        switch (type) {
            case "StudentOnlyPolicy":
                return new StudentOnlyPolicy();
            case "StaffOnlyPolicy":
                return new StaffOnlyPolicy();
            case "StaffPriorityPolicy":
                return new StaffPriorityPolicy();
            default:
                throw new IllegalArgumentException("Unknown policy type: " + type);
        }
    }

    public static List<String> availableTypes() {
        return Arrays.asList("StudentOnlyPolicy", "StaffOnlyPolicy", "StaffPriorityPolicy");
    }
}
