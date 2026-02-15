package competition;

/**
 * Represents the name of a competitor.
 */
public class Name {
    private String firstName;
    private String middleName;
    private String lastName;

    /**
     * Constructor for Name.
     * 
     * @param firstName
     * @param middleName
     * @param lastName
     */
    public Name(String firstName, String middleName, String lastName) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
    }

    /**
     * Constructor for Name without middle name.
     * 
     * @param firstName
     * @param lastName
     */
    public Name(String firstName, String lastName) {
        this.firstName = firstName;
        this.middleName = "";
        this.lastName = lastName;
    }

    // Getters and Setters
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * @return Full name as a string.
     */
    public String getFullName() {
        if (middleName == null || middleName.isEmpty()) {
            return firstName + " " + lastName;
        }
        return firstName + " " + middleName + " " + lastName;
    }

    /**
     * @return Initials of the name.
     */
    public String getInitials() {
        String initials = "" + firstName.charAt(0);
        if (middleName != null && !middleName.isEmpty()) {
            initials += middleName.charAt(0);
        }
        initials += lastName.charAt(0);
        return initials.toUpperCase();
    }
}
