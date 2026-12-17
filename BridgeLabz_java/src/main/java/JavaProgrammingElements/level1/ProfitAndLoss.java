package main.java.JavaProgrammingElements.level1;

public class ProfitAndLoss {
    public static void main(String[] args){
        // define the cost price and selling price
        double costPrice = 129.0;
        double sellingPrice = 191.0;

        // calculate profit and profit percentage
        double profit = sellingPrice - costPrice;
        double profitPercentage = (profit / costPrice) * 100.0;

        // display multiline output using a single print statement
        System.out.println("""
                The Cost Price is INR %.0f and Selling Price is INR %.0f
                The Profit is INR %.0f and the Profit Percentage is %.2f%%
                """.formatted(costPrice, sellingPrice, profit, profitPercentage).stripTrailing());
    }
}
