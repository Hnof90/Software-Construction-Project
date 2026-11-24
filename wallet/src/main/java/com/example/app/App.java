package com.example.app;

import javax.swing.SwingUtilities;

import com.example.controller.WalletController;
import com.example.view.WalletFrame;
import com.example.view.WalletLoginFrame;
import com.example.view.WalletCreateAccountFrame;

public class App {
    
    public static void main(String[] args) {

    SwingUtilities.invokeLater(() -> {

        WalletController walletController = new WalletController();

        WalletLoginFrame walletLoginFrame =
            new WalletLoginFrame(walletController);

    });
}
}

