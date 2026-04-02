package sit707_week2;

public class Main {
    public static void main(String[] args) {

        String officeworksUrl = "https://www.officeworks.com.au/app/identity/create-account";
        String beilbyUrl = "https://www.beilbydt.com.au/register";

        SeleniumOperations.officeworks_registration_page(officeworksUrl);
        SeleniumOperations.beilby_registration_page(beilbyUrl);
    }
}