package Airbnb_application;

public class Airbnb_Webelements {

    //xpath of all the necessary web elements from Airbnb Homepage
    public static String airbnbLogo = "//a[@aria-label='Airbnb homepage']";
    public static String airbnbSearchicon = "//div[@class='s1n779tz atm_2d_r0d14n atm_7l_1p8m8iw atm_e2_fyhuej os8r dir dir-ltr']";
    public static String where = "//div[contains(text(),'Where')]";
    public static String checkIn = "//div[normalize-space()='Check in']";
    public static String checkOut = "//div[normalize-space()='Check out']";
    public static String who = "//div[normalize-space()='Who']";


    public static String home = "//a[@id='search-block-tab-STAYS']";
    public static String experience = "//a[@id='search-block-tab-EXPERIENCES']";
    public static String service = "//a[@id='search-block-tab-SERVICES']";

    public static String hamburgericon = "//button[contains(@aria-label,'Main navigation menu')]//span[contains(@class,'b15up7el atm_vz_1e032xh atm_uc_10d7vwn atm_mk_h2mmj6 atm_9s_116y0ak atm_fc_1h6ojuz atm_h_1h6ojuz atm_vy_1ylpe5n atm_e2_1ylpe5n dir dir-ltr')]//*[name()='svg']";
    public static String globeicon = "//button[contains(@aria-label,'Choose a language and currency')]//span[contains(@class,'b15up7el atm_vz_1e032xh atm_uc_10d7vwn atm_mk_h2mmj6 atm_9s_116y0ak atm_fc_1h6ojuz atm_h_1h6ojuz atm_vy_1ylpe5n atm_e2_1ylpe5n dir dir-ltr')]//*[name()='svg']";


    //footer elements in homepage
    public static String futureGateways = "//h2[normalize-space()='Inspiration for future getaways']";
    public static String gotIt = "//button[contains(text(),'Got it')]";


}
