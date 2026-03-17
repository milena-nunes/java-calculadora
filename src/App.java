import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.*;
import java.util.ArrayList;
 
public class App {
    public static void main(String[] args) throws Exception {
        JFrame frame = new JFrame("Calculadora");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 600);
        frame.setLayout(new BorderLayout());


        JPanel topPanel = new JPanel();
        frame.add(topPanel, BorderLayout.NORTH);
        topPanel.setSize(500,100);
        topPanel.setLayout(new BorderLayout());

        
        topPanel.setBackground(java.awt.Color.BLACK);

        JTextArea text = new JTextArea( 1, 10);
        topPanel.add(text, BorderLayout.NORTH);
        text.setPreferredSize(new java.awt.Dimension(300, 30));
        text.setLayout(new BorderLayout());
        text.setLineWrap(false);
        text.setFont(new Font("Arial", Font.PLAIN, 28));
        text.setForeground(new Color(255, 255, 255));
        text.setBackground(new Color(33, 33, 33));

        JLabel textResult = new JLabel("= 0");
        topPanel.add(textResult);
        topPanel.add(textResult, BorderLayout.LINE_END);
        textResult.setFont(new Font("Arial", Font.BOLD, 25));
        textResult.setForeground(new Color(255, 255, 255));
    

        JPanel panel = new JPanel(new GridLayout(0,4));
        panel.setSize(300,400);
        frame.add(panel, BorderLayout.CENTER);
        panel.setFont(new Font("Arial", Font.PLAIN, 100));
        panel.setBackground(java.awt.Color.BLACK);

        JButton cleanLefButton = new JButton("←");
        JButton porceButton = new JButton("%");
        JButton rooButton = new JButton("√");
        JButton divideButton = new JButton("/");
        JButton button1 = new JButton("1");
        JButton button2 = new JButton("2");
        JButton button3 = new JButton("3");
        JButton timeButton = new JButton("x");
        JButton button4 = new JButton("4");
        JButton button5 = new JButton("5");
        JButton button6 = new JButton("6");
        JButton lessButton = new JButton("-");
        JButton button7 = new JButton("7");
        JButton button8 = new JButton("8");
        JButton button9 = new JButton("9");
        JButton plusButton = new JButton("+");
        JButton cleanButton = new JButton("C");
        JButton button0 = new JButton("0");
        JButton dotbButton = new JButton(",");
        JButton equalButton = new JButton("="); 

        for (JButton btn : new JButton[]{cleanLefButton, porceButton, rooButton , divideButton,button1, button2, button3, timeButton, button4, button5, button6, lessButton, button7, button8, button9, plusButton,cleanButton, button0, dotbButton, equalButton}) {
            btn.setFont(new Font("Arial", Font.PLAIN, 30));
            btn.setForeground(new Color(85, 85, 85));
            btn.setBackground(new Color(33, 33, 33));
            btn.setFocusPainted(false);
            btn.setBorderPainted(true);
            btn.setContentAreaFilled(false);
            btn.setSize(20, 30);
            panel.add(btn);
            btn.setVisible(true);
            if (btn != equalButton && btn != cleanButton && btn != cleanLefButton ) {
                btn.addActionListener(e -> {
                text.append(e.getActionCommand());
            });   
            }
        }
        
        cleanButton.addActionListener(e -> {
            text.setText("");
            textResult.setText("");
            e.getActionCommand();
            if (text.getText().isBlank()) {
                text.setText("");
                textResult.setText("0");
            }
        });

        cleanLefButton.addActionListener(e -> {
            String currentText = text.getText();
            if (currentText.length() > 0) {
                currentText = currentText.substring(0, currentText.length() - 1);
                text.setText(currentText);
            }
            if (text.getText().isBlank()) {
                text.setText("");
                textResult.setText("0");
            }
            e.getActionCommand();
        });

        text.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    equalButton.doClick();
                    text.setLineWrap(false);
                }
            
            }
        });
        equalButton.addActionListener(e -> { 
            String textValue = text.getText();
            textValue = textValue.replaceAll("√", "r");
            textValue = textValue.replaceAll("%", "p");
            String[] o = textValue.replaceAll("[0-9\\., ]+", "" ).split("");
            String[] parts = textValue.replaceAll(",",".").split("[+\\-x*/pr]");            
            ArrayList<String> operador = new ArrayList<>();
            ArrayList<Float> Arraypart = new ArrayList<>();
              
            for (String op : o) {
                operador.add(op);
            }

            for (String part : parts) { 
                Arraypart.add(Float.parseFloat(part)); 
            }
            
            Calcular calcular = new Calcular();
            float result = 0;
            float r = 0;
            float r1 = 0;
            float percentResult = 0;
            float raizResult = 0;
            
            while (operador.contains("p") || operador.contains("r")) {  
                for (int i = 0; i < Arraypart.size(); i++) {
                    switch (operador.get(i)) {
                        case "p":
                            float num1 = 0;
                            float num2 = 0;
                            num1 = Arraypart.get(i);
                            if (Arraypart.get(0) == num1) {
                                num2 = Arraypart.get(i + 1);
                            }if (Arraypart.get(i) == Arraypart.get(1) ) {
                                num2 = Arraypart.get(i - 1); 
                            }else {
                            percentResult = calcular.porcentagem(num1, 0);  
                            }
                            percentResult = calcular.porcentagem(num1, num2);
                            Arraypart.set(i, percentResult);
                            operador.remove(i);
                            break; 
                        case "r":
                            float num3 = Arraypart.get(i);
                            raizResult = (float) calcular.raiz(num3);
                            Arraypart.set(i, raizResult);  
                            operador.remove(i);   
                            break;  
                    }
                }           
                r1 = raizResult;
            }
            while (operador.contains("x") || operador.contains("*") || operador.contains("/")) {
                for (int i = 0; i < Arraypart.size() - 1; i++) {
                    switch (operador.get(i)) {
                        case "x", "*":
                            r = Arraypart.get(i);
                            float num1 = r;                       
                            float num2 = Arraypart.get(i + 1); 
                            r = calcular.multiplicar(num1, num2);
                            Arraypart.set(i + 1, r);
                            Arraypart.remove(i);
                            operador.remove(i); 
                            break;
                        case "/":
                            r = Arraypart.get(i);
                            float num3 = r;                        
                            float num4 = Arraypart.get(i + 1); 
                            r = calcular.dividir(num3, num4);
                            Arraypart.set(i + 1, r);
                            Arraypart.remove(i);
                            operador.remove(i); 
                            break; 
                    }
                }
                r1 = r;    
            }
            while (Arraypart.size() > 1)  {
                for (int i = 0; i < Arraypart.size() - 1; i ++) {   
                    switch (operador.get(i)) {
                        case "+" :
                            r1 = Arraypart.get(i);
                            float num1 = r1;
                            float num2 = Arraypart.get(i + 1);
                            r1 = calcular.somar(num1, num2);
                            Arraypart.set(i + 1, r1);
                            Arraypart.remove(i);
                            operador.remove(i);
                            break;
                        case "-" :
                            r1 = Arraypart.get(i);
                            float num3 = r1;                        
                            float num4 = Arraypart.get(i + 1); 
                            r1 = calcular.subtrair(num3, num4);
                            Arraypart.set(i + 1, r1);
                            Arraypart.remove(i);
                            operador.remove(i);
                            break;
                    }
                }
                
            }
            if (Arraypart.size() == 1) {
                result = r1;
            }
            String formattedResult = String.format("%.2f", result).replace(".", ",");  
            textResult.setText(" = " + formattedResult);
            e.getActionCommand();

        });
        frame.setVisible(true);
        topPanel.setVisible(true);
        text.setVisible(true);
        textResult.setVisible(true);
        panel.setVisible(true);
    }
}
