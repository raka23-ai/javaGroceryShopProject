package groceryShop;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class GroceryShop extends JFrame implements ActionListener{
    private JPanel panel ;
    private ImageIcon icon,spinach,tomato,potato,onion,capsicum,cauliflower;
    private JLabel labelSpinachImage,labelTomatoImage,labelPotatoImage,labelOnionImage,labelCapsicumImage,labelCauliflowerImage,labelSpinach,labelTomato,labelPotato,labelOnion,labelCapsicum,labelCauliflower,labelSpinachStock,labelTomatoStock,labelPotatoStock,labelOnionStock,labelCapsicumStock,labelCauliflowerStock,labelSpinachPrice,labelTomatoPrice,labelPotatoPrice,labelOnionPrice,labelCapsicumPrice,labelCauliflowerPrice,labelName,labelPhone,labelAddress,labelPayment,labelInfo;
    private Font fontItemName,fontStock,fontButton,fontName;
	private double stock[] = new double[6] ;
	private JButton []buttonMinus = new JButton[6];
	private JButton []buttonPlus = new JButton[6];
	private JButton buttonConfirm;
	private JTextField []textFieldQuantity = new JTextField[6];
	private JTextField textFieldName,textFieldPhone,textFieldAddress;
    private JTextArea textArea;
	private double quantity[] = new double[6];
	private JComboBox combo;
	private String orders = "";
	private boolean isConfirm;
	private double total=0;
	private Color c1,c2;
	

    public GroceryShop(){
        super("Sunbeams!");
        setBounds(100, 100, 1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0, 0, 1200, 600);
		c1 = new Color(255,228,225);
		panel.setBackground(c1);

        icon = new ImageIcon("picture\\logo.png");
        setIconImage(icon.getImage());

        //spinach
        spinach = new ImageIcon("picture\\p1.png");
        labelSpinachImage = new JLabel(spinach);
        labelSpinachImage.setBounds(30,30,150,150);
        panel.add(labelSpinachImage);
		
		
		labelSpinach = new JLabel("Organic Baby Spinach");
		fontItemName = new Font("Times New Roman",Font.BOLD,16);
		labelSpinach.setFont(fontItemName);
        labelSpinach.setBounds(30,160,150,70);
		panel.add(labelSpinach);
		
		stock[0] = 200;
		labelSpinachStock = new JLabel("Stock: "+ Double.toString(stock[0]) + " kg");
		fontStock = new Font("Times New Roman", Font.PLAIN, 14);
		labelSpinachStock.setFont(fontStock);
		labelSpinachStock.setBounds(60,180,150,70);
		panel.add(labelSpinachStock);
		
		labelSpinachPrice = new JLabel("Price:70Tk/kg");
		labelSpinachPrice.setFont(fontStock);
		labelSpinachPrice.setBounds(60,200,150,70);
		panel.add(labelSpinachPrice);
		
		buttonMinus[0] = new JButton("-");
		fontButton = new Font("Times New Roman",Font.BOLD,20);
		buttonMinus[0].setFont(fontButton);
		buttonMinus[0].setBounds(20,250,40,24);
		buttonMinus[0].addActionListener(this);
		panel.add(buttonMinus[0]);
		
		textFieldQuantity[0] = new JTextField("       0");
		textFieldQuantity[0].setBounds(60,250,60,25);
		c2 = new Color(255, 248, 220);
		textFieldQuantity[0].setBackground(c2);
		textFieldQuantity[0].addActionListener(this);
		panel.add(textFieldQuantity[0]);
		
		buttonPlus[0] = new JButton("+");
		fontButton = new Font("Times New Roman",Font.BOLD,20);
		buttonPlus[0].setFont(fontButton);
		buttonPlus[0].setBounds(120,250,45,24);
		buttonPlus[0].addActionListener(this);
		panel.add(buttonPlus[0]);
		
		
		
        //tomato
        tomato = new ImageIcon("picture\\p2.png");
        labelTomatoImage = new JLabel(tomato);
        labelTomatoImage.setBounds(250,30,150,150);
        panel.add(labelTomatoImage);
		
		labelTomato = new JLabel("RIVOLO Cherry Tomatoes");
		labelTomato.setFont(fontItemName);
		labelTomato.setBounds(230,160,200,70);
		panel.add(labelTomato);
		
		stock[1] = 300;
		labelTomatoStock = new JLabel("Stock: "+ Double.toString(stock[1])+ " kg");
		labelTomatoStock.setFont(fontStock);
		labelTomatoStock.setBounds(280,180,150,70);
		panel.add(labelTomatoStock);
		
	    labelTomatoPrice = new JLabel("Price:150Tk/kg");
		labelTomatoPrice.setFont(fontStock);
		labelTomatoPrice.setBounds(280,200,150,70);
		panel.add(labelTomatoPrice);
		
		buttonMinus[1] = new JButton("-");
		buttonMinus[1].setFont(fontButton);
		buttonMinus[1].setBounds(240,250,40,24);
	    buttonMinus[1].addActionListener(this);
		panel.add(buttonMinus[1]);
		
		textFieldQuantity[1] = new JTextField("       0");
		textFieldQuantity[1].setBounds(280,250,60,25);
		textFieldQuantity[1].setBackground(c2);
		textFieldQuantity[1].addActionListener(this);
		panel.add(textFieldQuantity[1]);
		
		buttonPlus[1] = new JButton("+");
		buttonPlus[1].setFont(fontButton);
		buttonPlus[1].setBounds(340,250,45,24);
		buttonPlus[1].addActionListener(this);
		panel.add(buttonPlus[1]);

		
		
        //potato
        potato = new ImageIcon("picture\\p3.png");
        labelPotatoImage = new JLabel(potato);
        labelPotatoImage.setBounds(470,30,150,150);
        panel.add(labelPotatoImage);
		
		labelPotato = new JLabel("KILO'TJE IETS Potatoes");
		labelPotato.setFont(fontItemName);
		labelPotato.setBounds(460,160,200,70);
		panel.add(labelPotato);
		
		stock[2] = 500;
		labelPotatoStock = new JLabel("Stock: "+ Double.toString(stock[2])+ " kg");
		labelTomatoStock.setFont(fontStock);
		labelPotatoStock.setBounds(500,180,150,70);
		panel.add(labelPotatoStock);
		
		
		labelPotatoPrice = new JLabel("Price:30Tk/kg");
		labelPotatoPrice.setFont(fontStock);
		labelPotatoPrice.setBounds(500,200,150,70);
		panel.add(labelPotatoPrice);
		
		buttonMinus[2] = new JButton("-");
		buttonMinus[2].setFont(fontButton);
		buttonMinus[2].setBounds(460,250,40,24);
	    buttonMinus[2].addActionListener(this);
		panel.add(buttonMinus[2]);
		
		textFieldQuantity[2] = new JTextField("       0");
		textFieldQuantity[2].setBounds(500,250,60,25);
		textFieldQuantity[2].setBackground(c2);
		textFieldQuantity[2].addActionListener(this);
		panel.add(textFieldQuantity[2]);
		
		buttonPlus[2] = new JButton("+");
		buttonPlus[2].setFont(fontButton);
		buttonPlus[2].setBounds(560,250,45,24);
		buttonPlus[2].addActionListener(this);
		panel.add(buttonPlus[2]);
		
		
        //onion
        onion = new ImageIcon("picture\\p4.png");
        labelOnionImage = new JLabel(onion);
        labelOnionImage.setBounds(30,300,150,150);
        panel.add(labelOnionImage);
		
		labelOnion = new JLabel("Small Red Onions");
		labelOnion.setFont(fontItemName);
		labelOnion.setBounds(45,430,200,70);
		panel.add(labelOnion);
		
		stock[3] = 450;
		labelOnionStock = new JLabel("Stock: "+ Double.toString(stock[3])+ " kg");
		labelOnionStock.setFont(fontStock);
		labelOnionStock.setBounds(60,450,150,70);
		panel.add(labelOnionStock);
		
		labelOnionPrice = new JLabel("Price:50Tk/kg");
		labelOnionPrice.setFont(fontStock);
		labelOnionPrice.setBounds(60,470,150,70);
		panel.add(labelOnionPrice);
		
		buttonMinus[3] = new JButton("-");
		buttonMinus[3].setFont(fontButton);
		buttonMinus[3].setBounds(20,520,40,24);
		buttonMinus[3].addActionListener(this);
		panel.add(buttonMinus[3]);
		
		textFieldQuantity[3] = new JTextField("       0");
		textFieldQuantity[3].setBounds(60,520,60,25);
		textFieldQuantity[3].setBackground(c2);
		textFieldQuantity[3].addActionListener(this);
		panel.add(textFieldQuantity[3]);
		
		buttonPlus[3] = new JButton("+");
		buttonPlus[3].setFont(fontButton);
		buttonPlus[3].setBounds(120,520,45,24);
		buttonPlus[3].addActionListener(this);
		panel.add(buttonPlus[3]);
		
        //capsicum
        capsicum = new ImageIcon("picture\\p5.png");
        labelCapsicumImage = new JLabel(capsicum);
        labelCapsicumImage.setBounds(250,300,150,150);
        panel.add(labelCapsicumImage);
		
		labelCapsicum = new JLabel("Stoplight Capsicum");
		labelCapsicum.setFont(fontItemName);
		labelCapsicum.setBounds(260,430,200,70);
		panel.add(labelCapsicum);
		
		stock[4] = 150;
		labelCapsicumStock = new JLabel("Stock: "+ Double.toString(stock[4])+ " kg");
		labelCapsicumStock.setFont(fontStock);
		labelCapsicumStock.setBounds(280,450,150,70);
		panel.add(labelCapsicumStock);
		
		labelCapsicumPrice = new JLabel("Price:76Tk/kg");
		labelCapsicumPrice.setFont(fontStock);
		labelCapsicumPrice.setBounds(280,470,150,70);
		panel.add(labelCapsicumPrice);
		
		buttonMinus[4] = new JButton("-");
		buttonMinus[4].setFont(fontButton);
		buttonMinus[4].setBounds(240,520,40,24);
		buttonMinus[4].addActionListener(this);
		panel.add(buttonMinus[4]);
		
		textFieldQuantity[4] = new JTextField("       0");
		textFieldQuantity[4].setBounds(280,520,60,25);
		textFieldQuantity[4].setBackground(c2);
		textFieldQuantity[4].addActionListener(this);
		panel.add(textFieldQuantity[4]);
		
		buttonPlus[4] = new JButton("+");
		buttonPlus[4].setFont(fontButton);
		buttonPlus[4].setBounds(340,520,45,24);
		buttonPlus[4].addActionListener(this);
		panel.add(buttonPlus[4]);
		
		
        //cauliflower
        cauliflower = new ImageIcon("picture\\p6.png");
        labelCauliflowerImage = new JLabel(cauliflower);
        labelCauliflowerImage.setBounds(470,300,150,150);
        panel.add(labelCauliflowerImage);
		
		labelCauliflower = new JLabel("OCADO Organic Cauliflower");
		labelCauliflower.setFont(fontItemName);
		labelCauliflower.setBounds(450,430,200,70);
		panel.add(labelCauliflower);
		
		stock[5] = 120;
		labelCauliflowerStock = new JLabel("Stock: "+ Double.toString(stock[5])+ " kg");
		labelCauliflowerStock.setFont(fontStock);
		labelCauliflowerStock.setBounds(500,450,150,70);
		panel.add(labelCauliflowerStock);
		
		labelCauliflowerPrice = new JLabel("Price:65Tk/kg");
		labelCauliflowerPrice.setFont(fontStock);
		labelCauliflowerPrice.setBounds(500,470,150,70);
		panel.add(labelCauliflowerPrice);
		
		buttonMinus[5] = new JButton("-");
		buttonMinus[5].setFont(fontButton);
		buttonMinus[5].setBounds(460,520,40,24);
		buttonMinus[5].addActionListener(this);
		panel.add(buttonMinus[5]);
		
		textFieldQuantity[5] = new JTextField("       0");
		textFieldQuantity[5].setBounds(500,520,60,25);
		textFieldQuantity[5].setBackground(c2);
		textFieldQuantity[5].addActionListener(this);
		panel.add(textFieldQuantity[5]);
		
		buttonPlus[5] = new JButton("+");
		buttonPlus[5].setFont(fontButton);
		buttonPlus[5].setBounds(560,520,45,24);
		buttonPlus[5].addActionListener(this);
		panel.add(buttonPlus[5]);
		
		//Customer Information;
		
		labelInfo = new JLabel("Customer Information");
		fontName = new Font("Times New Roman",Font.BOLD,22);
		labelInfo.setFont(fontName);
		labelInfo.setBounds(800,5,500,70);
		panel.add(labelInfo);
		
		//Name
		labelName = new JLabel("Name               : ");
		labelName.setFont(fontName);
		labelName.setBounds(720,20,500,150);
		panel.add(labelName);
		
		textFieldName = new JTextField();
		textFieldName.setBounds(875,80,300,30);
		textFieldName.setBackground(c2);
		panel.add(textFieldName);
		
		
		//Phone
		labelPhone = new JLabel("Phone Number : ");
		labelPhone.setFont(fontName);
		labelPhone.setBounds(720,61,500,150);
		panel.add(labelPhone);
		
		textFieldPhone = new JTextField();
		textFieldPhone.setBounds(875,121,300,30);
		textFieldPhone.setBackground(c2);
		textFieldPhone.addActionListener(this);
		panel.add(textFieldPhone);
		
		//Address
		labelAddress = new JLabel("Address            : ");
		labelAddress.setFont(fontName);
		labelAddress.setBounds(720,101,500,150);
		panel.add(labelAddress);
		
		textFieldAddress = new JTextField();
		textFieldAddress.setBounds(875,161,300,30);
		textFieldAddress.setBackground(c2);
		panel.add(textFieldAddress);
		
		//Payment
		labelPayment = new JLabel("Payment Option:");
		labelPayment.setFont(fontName);
		labelPayment.setBounds(720,150,500,150);
		panel.add(labelPayment);
		
		String[] option = {"Cash On Delivery","Bkash","Nagad"};
		combo = new JComboBox<String>(option);
		combo.setBounds(885,210,290,32);
		combo.setBackground(c2);
		panel.add(combo);
		
		textArea = new JTextArea();
		textArea.setBounds(720,300,450,200);
		textArea.setBackground(c2);
		panel.add(textArea);
		
		buttonConfirm = new JButton("Confirm");
		buttonConfirm.setBounds(1080,510,90,40);
		buttonConfirm.addActionListener(this);
		panel.add(buttonConfirm);

        super.add(panel);
		
    }
	//Methods
	public boolean isValidMobileNumber(String num){
		if(num != null && num.length()==11 && num.charAt(0)=='0' && num.charAt(1)=='1'){
			for(int i =0;i<num.length();i++){
				if(num.charAt(i)>='0' && num.charAt(i)<='9'){
					return true;
				}
			}
		}
		return false;
	}
	public double priceCalculation(double pricePerKg,double quantity){
		return pricePerKg*quantity;
	}
	public void setTextOfQuantity(int i){
		textFieldQuantity[i].setText(Double.toString(quantity[i]));
	}
	
	//Action
	public void actionPerformed(ActionEvent e){
		for(int i = 0; i<quantity.length; i++){
			if(e.getSource() == buttonPlus[i]) {
				if (quantity[i] <= stock[i]) {
					quantity[i]++;
					setTextOfQuantity(i);
				}
			}else if (e.getSource() == buttonMinus[i]) {

				quantity[i]--;
				if (quantity[i] < 0) {
					quantity[i] = 0;
				}
				setTextOfQuantity(i);
			} else if(e.getSource() == textFieldQuantity[i]) {

				try {
					quantity[i] = Double.parseDouble(textFieldQuantity[i].getText());
					if (quantity[i] < 0 || quantity[i] > stock[i]) {
						quantity[i] = 0;
						setTextOfQuantity(i);
					}

				} catch (NumberFormatException ex) {
					quantity[i] = 0;
					setTextOfQuantity(i);
					JOptionPane.showMessageDialog(this, "Invaild.Enter a number");
				}
			}
        }
		if(e.getSource() == textFieldPhone){
			if(isValidMobileNumber(textFieldPhone.getText())==false){
				JOptionPane.showMessageDialog(this,"Invalid Phone Number.");
			}
		}else if (e.getSource() == buttonConfirm){
			if(isValidMobileNumber(textFieldPhone.getText()) == true && textFieldName.getText().isEmpty() == false && textFieldAddress.getText().isEmpty() == false && (quantity[0] > 0 || quantity[1] > 0 || quantity[2] > 0 || quantity[3] > 0 || quantity[4] > 0 || quantity[5] > 0)){
				if(quantity[0]>0){
					stock[0] -= quantity[0];
					total += priceCalculation(70,quantity[0]);
					labelSpinachStock.setText("Stock: "+ Double.toString(stock[0]) + " kg");
					orders += "Organic Baby Spinach "+Double.toString(quantity[0]) + " kg --- Price:" + Double.toString(priceCalculation(70,quantity[0])) + "Tk\n";
				}
				if(quantity[1]>0){
					stock[1] -= quantity[1];
					total += priceCalculation(150,quantity[1]);
					labelTomatoStock.setText("Stock: "+ Double.toString(stock[1]) + " kg");
					orders += "RIVOLO Cherry Tomatoes "+Double.toString(quantity[1]) + " kg --- Price:" + Double.toString(priceCalculation(150,quantity[1])) + "Tk\n";
				}
				if(quantity[2]>0){
					stock[2] -= quantity[2];
					total += priceCalculation(30,quantity[2]);
					labelPotatoStock.setText("Stock: "+ Double.toString(stock[2]) + " kg");
					orders += "KILO'TJE IETS Potatoes "+Double.toString(quantity[2]) + " kg --- Price:" + Double.toString(priceCalculation(30,quantity[2])) + "Tk\n";
				}
				if(quantity[3]>0){
					stock[3] -= quantity[3];
					total += priceCalculation(50,quantity[3]);
					labelOnionStock.setText("Stock: "+ Double.toString(stock[3]) + " kg");
					orders += "Small Red Onions "+Double.toString(quantity[3]) + " kg --- Price:" + Double.toString(priceCalculation(50,quantity[3])) + "Tk\n";
				}
				if(quantity[4]>0){
					stock[4] -= quantity[4];
					total += priceCalculation(76,quantity[4]);
					labelCapsicumStock.setText("Stock: "+ Double.toString(stock[4]) + " kg");
					orders += "Stoplight Capsicum "+Double.toString(quantity[4]) + " kg --- Price:" + Double.toString(priceCalculation(76,quantity[4])) + "Tk\n";
				}
				if(quantity[5]>0){
					stock[5] -= quantity[5];
					total += priceCalculation(65,quantity[5]);
					labelCauliflowerStock.setText("Stock: "+ Double.toString(stock[5]) + " kg");
					orders += "OCADO Organic Cauliflower "+Double.toString(quantity[5]) + " kg --- Price:" + Double.toString(priceCalculation(65,quantity[5])) + "Tk\n";
				}
				orders += "Total Price : " + Double.toString(total) + "Tk\n";
				orders += "-------------------OrderConfirmed.Thank you for choosing us.-----------------";
				textArea.setText(orders);
				
			}else {
				JOptionPane.showMessageDialog(this,"Sorry order can't be cornfirmed.Kindly fill up all the customer Information, give a valid phone number and atleast need to choose one item.");
			} 
		}
		
		
		
		//file.io 
		if(e.getSource() == buttonConfirm){
			String name = textFieldName.getText();
			String phone = textFieldPhone.getText();
			String address = textFieldAddress.getText();
			String s1 = orders;
			
			
			try{
				File file = new File("./Data/userdata.txt");
				if(!file.exists()){
					file.getParentFile().mkdirs();
					file.createNewFile();
				}
				try(
				FileWriter fw = new FileWriter(file, true);
                BufferedWriter bw = new BufferedWriter(fw);
                PrintWriter pw = new PrintWriter(bw);
				){
					if(isValidMobileNumber(textFieldPhone.getText()) == true && textFieldName.getText().isEmpty() == false && textFieldAddress.getText().isEmpty() == false && (quantity[0] > 0 || quantity[1] > 0 || quantity[2] > 0 || quantity[3] > 0 || quantity[4] > 0 || quantity[5] > 0)){
					
						pw.println("Customer Information:");
						pw.println("Name : "+ name);
						pw.println("Phone : "+ phone );
						pw.println("Address : "+ address);
						pw.println("List of Items: ");
						pw.println(s1);
						pw.println("----------");
						
						pw.close();
						
				        JOptionPane.showMessageDialog(this,"Order Confirmed Successfully!");
					}				
				}
			
			}
				catch(IOException ioe){
					ioe.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error writing to file!");
				}
			
		}
	}
	
}	