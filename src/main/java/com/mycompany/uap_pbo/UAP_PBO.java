/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.uap_pbo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class UAP_PBO extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        ManajerKeuangan manajer = new ManajerKeuangan("CampusWallet");
        manajer.muatDariFile();
        if (manajer.getJumlahPengguna() == 0) {
            manajer.tambahPengguna(new Pengguna("2517051006", "Riska Febriani", 500000));
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/DashboardView.fxml"));
        Scene scene = new Scene(loader.load());

        DashboardController controller = loader.getController();
        controller.initData(manajer);

        stage.setTitle("CampusWallet — Catatan Keuangan Mahasiswa");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
