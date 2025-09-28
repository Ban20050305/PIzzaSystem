public class Customer {
    private String name;
    private String date;
    private boolean isMember;
    private String dineOption;
    private boolean isBirthday;

    public Customer(String name, String date, boolean isMember, String dineOption, boolean isBirthday) {
        this.name = name;
        this.date = date;
        this.isMember = isMember;
        this.dineOption = dineOption;
        this.isBirthday = isBirthday;
    }

    public String getName() { return name; }
    public String getDate() { return date; }
    public boolean isMember() { return isMember; }
    public String getDineOption() { return dineOption; }
    public boolean isBirthday() { return isBirthday; }
}
