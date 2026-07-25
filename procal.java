import java.awt.*;
import java.awt.event.*;

class procal extends WindowAdapter implements ActionListener {
    static double a = 0, b = 0, result = 0;
    static int operation = 0, d = 0;
    Frame f;
    Font fo, fo1;
    Label ll;
    Button b1, b2, b3, b4, b5, b6, b7, b8, b9, b0, bA, bD, bS, bM, bE, AC, C, Dec, PN, EO, EU, NFA, PAN, PI, MOD;

    procal() {
        f = new Frame("GUI CALCULATOR");
        f.setBackground(Color.ORANGE);
        fo = new Font("Serif", Font.BOLD, 15);
        fo1 = new Font("Serif", Font.BOLD, 20);

        ll = new Label();
        ll.setBackground(Color.WHITE);
        ll.setBounds(50, 80, 550, 80);

        b1 = new Button("1");
        b1.setFont(fo);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.setBounds(50, 480, 110, 70);

        b2 = new Button("2");
        b2.setFont(fo);
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.setBounds(160, 480, 110, 70);

        b3 = new Button("3");
        b3.setFont(fo);
        b3.setBackground(Color.BLACK);
        b3.setForeground(Color.WHITE);
        b3.setBounds(270, 480, 110, 70);

        b4 = new Button("4");
        b4.setFont(fo);
        b4.setBackground(Color.BLACK);
        b4.setForeground(Color.WHITE);
        b4.setBounds(50, 410, 110, 70);

        b5 = new Button("5");
        b5.setFont(fo);
        b5.setBackground(Color.BLACK);
        b5.setForeground(Color.WHITE);
        b5.setBounds(160, 410, 110, 70);

        b6 = new Button("6");
        b6.setFont(fo);
        b6.setBackground(Color.BLACK);
        b6.setForeground(Color.WHITE);
        b6.setBounds(270, 410, 110, 70);

        b7 = new Button("7");
        b7.setFont(fo);
        b7.setBackground(Color.BLACK);
        b7.setForeground(Color.WHITE);
        b7.setBounds(50, 340, 110, 70);

        b8 = new Button("8");
        b8.setFont(fo);
        b8.setBackground(Color.BLACK);
        b8.setForeground(Color.WHITE);
        b8.setBounds(160, 340, 110, 70);

        b9 = new Button("9");
        b9.setFont(fo);
        b9.setBackground(Color.BLACK);
        b9.setForeground(Color.WHITE);
        b9.setBounds(270, 340, 110, 70);

        b0 = new Button("0");
        b0.setFont(fo);
        b0.setBackground(Color.BLACK);
        b0.setForeground(Color.WHITE);
        b0.setBounds(160, 550, 110, 70);

        bA = new Button("+");
        bA.setFont(fo);
        bA.setBackground(Color.GREEN);
        bA.setBounds(160, 270, 110, 70);

        bD = new Button("/");
        bD.setFont(fo);
        bD.setBackground(Color.GREEN);
        bD.setBounds(50, 200, 110, 70);

        bS = new Button("-");
        bS.setFont(fo);
        bS.setBackground(Color.GREEN);
        bS.setBounds(160, 200, 110, 70);

        bM = new Button("*");
        bM.setFont(fo);
        bM.setBackground(Color.GREEN);
        bM.setBounds(270, 200, 110, 70);

        bE = new Button("=");
        bE.setFont(fo1);
        bE.setBackground(Color.RED);
        bE.setBounds(270, 270, 110, 70);

        AC = new Button("AC");
        AC.setFont(fo1);
        AC.setBackground(Color.RED);
        AC.setBounds(50, 550, 110, 70);

        C = new Button("C");
        C.setFont(fo1);
        C.setBackground(Color.RED);
        C.setBounds(270, 550, 110, 70);

        Dec = new Button(".");
        Dec.setFont(fo);
        Dec.setBackground(Color.GREEN);
        Dec.setBounds(50, 270, 110, 70);

        PN = new Button("PRIME NUMBER");
        PN.setFont(fo);
        PN.setBackground(Color.CYAN);
        PN.setBounds(380, 270, 220, 70);

        EO = new Button("EVEN OR ODD NUMBER");
        EO.setFont(fo);
        EO.setBackground(Color.CYAN);
        EO.setBounds(380, 200, 220, 70);

        EU = new Button("EULER'S NUMBER");
        EU.setFont(fo);
        EU.setBackground(Color.YELLOW);
        EU.setBounds(380, 340, 220, 70);

        NFA = new Button("N FACTORIAL");
        NFA.setFont(fo);
        NFA.setBackground(Color.CYAN);
        NFA.setBounds(380, 410, 220, 70);

        PAN = new Button("PALINDROME NUMER");
        PAN.setFont(fo);
        PAN.setBackground(Color.CYAN);
        PAN.setBounds(380, 480, 220, 70);

        PI = new Button("PI");
        PI.setFont(fo);
        PI.setBackground(Color.YELLOW);
        PI.setBounds(380, 550, 110, 70);

        MOD = new Button("%");
        MOD.setFont(fo);
        MOD.setBackground(Color.GREEN);
        MOD.setBounds(490, 550, 110, 70);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);
        b0.addActionListener(this);
        bA.addActionListener(this);
        bD.addActionListener(this);
        bS.addActionListener(this);
        bM.addActionListener(this);
        bE.addActionListener(this);
        AC.addActionListener(this);
        C.addActionListener(this);
        PN.addActionListener(this);
        EO.addActionListener(this);
        Dec.addActionListener(this);
        EU.addActionListener(this);
        NFA.addActionListener(this);
        PAN.addActionListener(this);
        PI.addActionListener(this);
        MOD.addActionListener(this);

        f.addWindowListener(this);

        f.add(ll);
        f.add(b1);
        f.add(b2);
        f.add(b3);
        f.add(b4);
        f.add(b5);
        f.add(b6);
        f.add(b7);
        f.add(b8);
        f.add(b9);
        f.add(b0);
        f.add(bA);
        f.add(bS);
        f.add(bD);
        f.add(bM);
        f.add(bE);
        f.add(AC);
        f.add(C);
        f.add(Dec);
        f.add(PN);
        f.add(EO);
        f.add(EU);
        f.add(NFA);
        f.add(PAN);
        f.add(PI);
        f.add(MOD);

        f.setSize(660, 700);
        f.setLayout(null);
        f.setVisible(true);
    }

    public void windowClosing(WindowEvent e) {
        f.dispose();
    }

    public void actionPerformed(ActionEvent e) {
        String z, zt;

        if (e.getSource() == b1) {
            zt = ll.getText();
            z = zt + "1";
            ll.setText(z);
        }
        if (e.getSource() == b2) {
            zt = ll.getText();
            z = zt + "2";
            ll.setText(z);
        }
        if (e.getSource() == b3) {
            zt = ll.getText();
            z = zt + "3";
            ll.setText(z);
        }
        if (e.getSource() == b4) {
            zt = ll.getText();
            z = zt + "4";
            ll.setText(z);
        }
        if (e.getSource() == b5) {
            zt = ll.getText();
            z = zt + "5";
            ll.setText(z);
        }
        if (e.getSource() == b6) {
            zt = ll.getText();
            z = zt + "6";
            ll.setText(z);
        }
        if (e.getSource() == b7) {
            zt = ll.getText();
            z = zt + "7";
            ll.setText(z);
        }
        if (e.getSource() == b8) {
            zt = ll.getText();
            z = zt + "8";
            ll.setText(z);
        }
        if (e.getSource() == b9) {
            zt = ll.getText();
            z = zt + "9";
            ll.setText(z);
        }
        if (e.getSource() == b0) {
            zt = ll.getText();
            z = zt + "0";
            ll.setText(z);
        }
        if (e.getSource() == Dec) {
            zt = ll.getText();
            z = zt + ".";
            ll.setText(z);
        }
        if (e.getSource() == bA) {
            a = Double.parseDouble(ll.getText());
            operation = 1;
            ll.setText("");
        }
        if (e.getSource() == bD) {
            a = Double.parseDouble(ll.getText());
            operation = 2;
            ll.setText("");
        }
        if (e.getSource() == bS) {
            a = Double.parseDouble(ll.getText());
            operation = 3;
            ll.setText("");
        }
        if (e.getSource() == bM) {
            a = Double.parseDouble(ll.getText());
            operation = 4;
            ll.setText("");
        }
        if (e.getSource() == bE) {
            b = Double.parseDouble(ll.getText());
            switch (operation) {
                case 1:
                    result = a + b;
                    ll.setText("ANS=" + result);
                    break;
                case 2:
                    result = a / b;
                    ll.setText("ANS=" + result);
                    break;
                case 3:
                    result = a - b;
                    ll.setText("ANS=" + result);
                    break;
                case 4:
                    result = a * b;
                    ll.setText("ANS=" + result);
                    break;
                case 5:
                    z = "ANS=NOT PRIME NUMBER";
                    ll.setText(z);
                    break;
                case 6:
                    z = "ANS=PRIME NUMBER";
                    ll.setText(z);
                    break;
                case 7:
                    z = "ANS=EVEN NUMBER";
                    ll.setText(z);
                    break;
                case 8:
                    z = "ANS=ODD NUMBER";
                    ll.setText(z);
                    break;
                case 11:
                    z = "ANS=PALINDROME NUMER";
                    ll.setText(z);
                    break;
                case 12:
                    z = "ANS=NOT PALINDROME NUMER";
                    ll.setText(z);
                    break;
                case 13:
                    result = a % b;
                    ll.setText("ANS=" + result);
                    break;
            }
        }
        if (e.getSource() == AC) {
            ll.setText("");
        }
        if (e.getSource() == C) {
            zt = ll.getText();
            ll.setText("");
            for (int i = 0; i < zt.length() - 1; i++) {
                ll.setText(ll.getText() + zt.charAt(i));
            }
        }
        if (e.getSource() == PN) {
            d = Integer.parseInt(ll.getText());
            operation = 6;
            for (int j = 2; j < d; j++) {
                if (d % j == 0) {
                    operation = 5;
                    break;
                }
            }
        }
        if (e.getSource() == EO) {
            d = Integer.parseInt(ll.getText());
            if (d % 2 == 0)
                operation = 7;
            else
                operation = 8;
        }
        if (e.getSource() == EU) {
            z = "2.71";
            ll.setText(z);
        }
        if (e.getSource() == NFA) {
            d = Integer.parseInt(ll.getText());
            int i, re = 1;
            for (i = 1; i <= d; i++) {
                re = re * i;
            }
            ll.setText("ANS=" + re);
        }
        if (e.getSource() == PAN) {
            d = Integer.parseInt(ll.getText());
            int fg = d, i, re = 0, jk;
            while (fg != 0) {
                jk = fg % 10;
                re = (re * 10) + jk;
                fg = fg / 10;
            }
            if (d == re)
                operation = 11;
            else
                operation = 12;
        }
        if (e.getSource() == PI) {
            z = "3.14";
            ll.setText(z);
        }
        if (e.getSource() == MOD) {
            a = Double.parseDouble(ll.getText());
            operation = 13;
            ll.setText("");
        }
    }

    public static void main(String args[]) {
        new procal();
    }
}