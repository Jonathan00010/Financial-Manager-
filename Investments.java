import java.util.LinkedList;

public class Investments {

    String name;
    String currency; // what currency the Investment value is in
    String InvestmentType;
    String InvestmentPosition; // is the investment open/ongoing or is it closed/sold


    int dayPurchased;
    int monthPurchased;
    int yearPurchased;

    float currentValue;
    float purchasePrice;
    float sellPrice;
    float tax;



    //getters

    public String getName() {
        return name;
    }// end getName

    public String getCurrency() {
        return currency;
    }// end getCurrency

    public String getInvestmentPosition() {
        return InvestmentPosition;
    }// end getInvestmentPosition

    public String getInvestmentType() {
        return InvestmentType;
    }// end getInvestmentType

    public int getDayPurchased() {
        return dayPurchased;
    }// get getDayPurchased

    public int getMonthPurchased() {
        return monthPurchased;
    }// end getMonthPurchased

    public int getYearPurchased() {
        return yearPurchased;
    }// end getYearPurchased

    public float getCurrentValue() {
        return currentValue;
    }// end getCurrentValue

    public float getPurchasePrice() {
        return purchasePrice;
    }// end getPurchasedPrice

    public float getSellPrice() {
        return sellPrice;
    }// end getSellPrice

    public float getTax() {
        return tax;
    }// end getTax







}// end Investment class
