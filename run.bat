@echo off
cd "C:\Users\Mobeen\OneDrive\Desktop\OOP Project\Ride Sharing System\src"
javac --module-path "C:\javafx-sdk-21\lib" --add-modules javafx.controls,javafx.fxml MainGui.java
java --module-path "C:\javafx-sdk-21\lib" --add-modules javafx.controls,javafx.fxml MainGui
pause