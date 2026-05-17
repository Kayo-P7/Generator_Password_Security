package application;

import model.entities.SecurityPassword;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Passwaord: " + SecurityPassword.passwordGenerator(n).toString());
    }
}
