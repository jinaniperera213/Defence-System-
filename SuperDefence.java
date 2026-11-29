import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

abstract class SuperDefence extends JFrame implements Observable{
	private ArrayList<Observer> observers;
	
	protected Strength strength;
	protected String area;
	protected String message;
	
	protected JLabel strengthLabel;
	protected JLabel areaLabel;
	
	protected JTextArea messageArea;
	protected JTextField messageField;
	
	protected JSlider strengthSlider;
	protected JPanel actionPanel;
	protected JPanel buttonPanel;;
	
	protected JSpinner soldiers;
	protected JSpinner ammunition;
	protected JCheckBox position;
	
	SuperDefence(String title){
		
		observers = new ArrayList<Observer>();
		
		strength = strength.LOW;
		area = "Unknown";
		message = "";
		
		setTitle(title);
		setSize(600,450);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout(5,5));
		
		JPanel topPanel = new JPanel(new BorderLayout());
		strengthLabel = new JLabel("\nStrength: LOW");
		areaLabel = new JLabel("Area Not Cleared\n");
		topPanel.add(areaLabel, BorderLayout.WEST);
		topPanel.add(strengthLabel, BorderLayout.CENTER);
		
		messageArea = new JTextArea();
		messageArea.setEditable(false);
		add(new JScrollPane(messageArea),BorderLayout.CENTER);
		
		JPanel bottomPanel = new JPanel(new BorderLayout());
		actionPanel = new JPanel();
		bottomPanel.add(actionPanel,BorderLayout.NORTH);
		
		JPanel inputPanel = new JPanel(new BorderLayout(5,5));
		
		messageField = new JTextField();
		JButton sendButton = new JButton("Send");
		sendButton.setPreferredSize(new Dimension(90,30));

		inputPanel.add(messageField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        bottomPanel.add(inputPanel,BorderLayout.SOUTH);
        add(bottomPanel, BorderLayout.SOUTH);
        
        sendButton.addActionListener(e -> sendMassage());
        messageField.addActionListener(e -> sendMassage());

		JPanel controlPanel = new JPanel(new GridLayout(3,2,5,15));
		controlPanel.add(new JLabel("Soldiers Count:"));
		soldiers = new JSpinner(new SpinnerNumberModel(10,0,1000,1));
		controlPanel.add(soldiers);
		
		controlPanel.add(new JLabel("Ammuition:"));
		ammunition = new JSpinner(new SpinnerNumberModel(50,0,1000,1));
		controlPanel.add(ammunition);
		
		controlPanel.add(new JLabel("Position:"));
		position = new JCheckBox();
		controlPanel.add(position);
		
		JPanel  northPanel = new JPanel(new BorderLayout());
		
		northPanel.add(topPanel,BorderLayout.NORTH);
		northPanel.add(controlPanel,BorderLayout.EAST);
		//northPanel.add(buttonPanel,BorderLayout.WEST);
		
		add(northPanel,BorderLayout.NORTH);
		
		}
	private void sendMassage(){
		String text = messageField.getText().trim();
		if(!text.isEmpty()){
			
			sendUpdate(strength,area,text);
			messageField.setText("");
			}
		}	
	@Override	
	public void addObserver(Observer observer){
		if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
		}	
	@Override	
	public void removeObsevers(Observer observer){
		observers.remove(observer);
		}	
	
	public void notifyObsevers(Strength strength, String area, String message){
		for(Observer observer : observers){
			observer.update(strength, area,message);
			
			}
		}
		
	protected boolean useAmmunition(){
		int am = (Integer) ammunition.getValue();

		if (am > 0) {
            ammunition.setValue(am - 1);
            return true;
        }

        JOptionPane.showMessageDialog(this, "No Ammunition!");

        return false;
		}	
		
	 protected void sendUpdate(
        Strength newStrength, String newArea, String newMessage) {

        strength = newStrength;
        area = newArea;
        message = newMessage;

        strengthLabel.setText("Strength " + strength);
        areaLabel.setText("Area " + area);
        
        messageArea.append(newArea +":"+ newMessage+ "\n");

		notifyObsevers(strength, area, message);
		}	
			
	}
