/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.class2;

/**
 *
 * @author 6237800
 */
public class ZipCode {
        public int Zip;
    
    public ZipCode(int code) {
        this.Zip = code;
    }

    public ZipCode(String binary) {
        boolean valid = true;
        
        if (binary.length() != 27) {
            System.out.println("Invalid zipcode length");
            valid = false;
            
        }
        else if (binary.charAt(0) != '1' || binary.charAt(binary.length() - 1) != '1') {
            System.out.println("the first or end character of the code is not a 1");
            valid = false;
        }
        
        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) != '1' && binary.charAt(i) != '0') {
                System.out.println("barcode character " + binary.charAt(i) + " must be a 1 or 0");
                valid = false;
            }
        }
        
        if (valid == true) {
            Zip = returnBarCode(binary);
        }
    }
    
    /**
     * returns
the ZIP code of the digit code as a properly constructed string of binary digits. If the ZIP code is invalid, the method
will report a specific error message
     * @return the binary string of the bar code
     */
    public String GetBarCode() {
        String barcode = "";
        for (int i = 0; i < Integer.toString(Zip).length() ; i++) {
            switch (Integer.toString(Zip).charAt(i)) {
                case ('0') -> barcode += "11000";
                case ('1') -> barcode += "00011";
                case ('2') -> barcode += "00101";
                case ('3') -> barcode += "00110";
                case ('4') -> barcode += "01001";
                case ('5') -> barcode += "01010";
                case ('6') -> barcode += "01100";
                case ('7') -> barcode += "10001";
                case ('8') -> barcode += "10010";
                case ('9') -> barcode += "10100";
            }
        }
        
        while (barcode.length() < 25) {
            barcode = "11000" + barcode;
        }
        
        barcode = "1" + barcode + "1";
        if(barcode.length() != 27) {
            return "zip code is more than 5 digits";
        }
        else {
            return barcode;
        }
    }
    
    /**
     * Turns a string bar code into 5 numbers and returns those numbers as an integer
     * @param binary the binary string
     * @return the integer 
     */
    private int returnBarCode(String binary) {
        
        String code = "";
        String read = binary.substring(1, 26);
        while (read.length() > 0) {
            switch(read.substring(0, 5)) {
                case ("11000") -> code += "0";
                case ("00011") -> code += "1";
                case ("00101") -> code += "2";
                case ("00110") -> code += "3";
                case ("01001") -> code += "4";
                case ("01010") -> code += "5";
                case ("01100") -> code += "6";
                case ("10001") -> code += "7";
                case ("10010") -> code += "8";
                case ("10100") -> code += "9";
                default -> { 
                    System.out.println("has an invalid sequence in the bar code");
                    return 0;
                }
            }
            read = read.substring(5);
        }
        return Integer.parseInt(code);
    }

}
