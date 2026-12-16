package model;

public class MonthlyBudget {
    private double _amount;

    public MonthlyBudget(double amount){
        this._amount = amount;
    }

    public double getMonthlyBudget(){
        return this._amount;
    }

    public void setMonthlyBudget(double amount){
        this._amount = amount;
    }
}
