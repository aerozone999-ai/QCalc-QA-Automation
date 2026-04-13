package com.crio.qcalc;

public class StandardCalculator {

    public static void getVersion() {
        System.out.println("Standard Calculator 1.0");
    }
private int result;
    public int getResult(){
        return result;
    }
    private void setResult(int result){
     this.result = result;
    }
    public int add(int num1, int num2) {
        int output = num1 + num2;
        setResult(output);
        return output;
    }

    public int subtract(int num1, int num2) {
        int output = num1 - num2;
        setResult(output);
        return output; 
    }

    public int multiply(int num1, int num2) {
        int output = num1 * num2;
        setResult(output);
        return output;
        
    }

    public int divide(int num1, int num2) {
        int output = num1 / num2;
        setResult(output);
        return output;
       
    }
}
