import javax.swing.*;

public class KalkulatorBMI extends JFrame {

    private JTextField textKilogramy;
    private JTextField textWzrost;
    private JButton obliczButton;
    private JLabel Wynik;
    private JPanel panel1;
    private JLabel label1;
    private JLabel label2;


    public KalkulatorBMI() {
        setContentPane(panel1);
        setTitle("Kalkulator BMI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setVisible(true);
        obliczButton.addActionListener(e -> oblicz());


    }
    private void oblicz() {
        try {
            double waga = Double.parseDouble(textKilogramy.getText());
            double wzrost = Double.parseDouble(textWzrost.getText());

            double wzrost_m = wzrost / 100.0;
            double bmi = waga / (wzrost_m * wzrost_m);

            Wynik.setText("Twoje BMI: " + String.format("%.2f", bmi));

        } catch (NumberFormatException ex) {
            Wynik.setText("Wpisz liczby");
        }
    }
    public static void main(String[] args) {
        new KalkulatorBMI();
    }
    }



