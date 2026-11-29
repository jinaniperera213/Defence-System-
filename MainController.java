import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
class MainController extends JFrame implements Observer{
	private JTextArea messageArea;
	private JLabel strengthLabel;
	
	private Helicopter helicopter;
	private Tank tank;
	private Submarine submarine;
	
	private JComboBox<String> defenceBox;
	private JTextField messageField;
	
	private HashMap<String, Strength> defenceStrength;
	
	private JSlider positionSlider;
	private JCheckBox areaClear;
	private JCheckBox sendPrivate;

	MainController(Helicopter helicopter,Tank tank,Submarine submarine){
		this.helicopter = helicopter;
		this.tank = tank;
		this.submarine = submarine;
		
		defenceStrength = new HashMap<>();
		defenceStrength.put("Air",Strength.LOW);
		defenceStrength.put("Land",Strength.LOW);
		defenceStrength.put("Sea",Strength.LOW);
		
		setTitle("Main Controller");
		setSize(500,400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5,5));
        
        JPanel topPanel = new JPanel(new BorderLayout());
        strengthLabel = new JLabel("Overall Strength: LOW");
        strengthLabel.setHorizontalAlignment(JLabel.CENTER);
        topPanel.add(strengthLabel,BorderLayout.NORTH);
        
        JPanel selectionPanel = new JPanel();
        defenceBox = new JComboBox<>(new String[]{"Helicopter", "Tank", "Submarine"});
       
        JButton collectButton = new JButton("Collect Information");
        JButton startButton = new JButton("Start Defence");
        
        selectionPanel.add(new JLabel("Select Defence:"));
        selectionPanel.add(defenceBox);
        selectionPanel.add(collectButton);
        selectionPanel.add(startButton);
        topPanel.add(selectionPanel,BorderLayout.CENTER);
        add(topPanel,BorderLayout.NORTH);
        
        messageArea = new JTextArea();
        messageArea.setEditable(false);
        add(new JScrollPane(messageArea),BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel(new BorderLayout(5,5));
        messageField = new JTextField();
        JButton sendButton = new JButton("Send");
        
        JButton privateButton = new JButton("Send Private");
        JButton clearButton = new JButton("Area Clear");
        JPanel buttonPanel = new JPanel();
        
        buttonPanel.add(sendButton);
        buttonPanel.add(privateButton);
        buttonPanel.add(clearButton);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        bottomPanel.add(messageField,BorderLayout.CENTER);
        add(bottomPanel,BorderLayout.SOUTH);
        
        setLocation(650,550);
        
        startButton.addActionListener(e -> startDefence());
        collectButton.addActionListener(e -> collectInformation());
        privateButton.addActionListener(e -> sendPrivateMessage());
        clearButton.addActionListener(e -> clearArea());
        messageField.addActionListener(e -> sendGlobalMessage());
        
        JPanel leftPanel = new JPanel(new BorderLayout());
        JLabel positionLabel = new JLabel("Position");
        
        positionSlider = new JSlider(0,100,0);
        positionSlider.setMajorTickSpacing(20);
        positionSlider.setMinorTickSpacing(10);
        positionSlider.setPaintTicks(true);
        positionSlider.setPaintLabels(true);
       
       leftPanel.add(positionLabel, BorderLayout.NORTH);
	   leftPanel.add(positionSlider, BorderLayout.CENTER);

	   topPanel.add(leftPanel, BorderLayout.SOUTH);
       
       positionSlider.addChangeListener(e -> {
		   
		 SuperDefence defence = getSelectedDefence();

		if (defence != null) {
				defence.position.setSelected(positionSlider.getValue() >= 50);
				}
			});
		JPanel checkPanel = new JPanel();
		areaClear = new JCheckBox("Area Clear");
		sendPrivate = new JCheckBox("Send Private");
		checkPanel.add(areaClear);
		checkPanel.add(sendPrivate);
		
		JPanel controlPanel = new JPanel(new BorderLayout());
		controlPanel.add(leftPanel, BorderLayout.CENTER);
		controlPanel.add(checkPanel, BorderLayout.SOUTH);
		topPanel.add(controlPanel, BorderLayout.SOUTH);
        
        setVisible(true);
	}
	
	public void startDefence(){
		messageArea.append("\n--- GLOBAL DEFENCE STARTED---\n");
		helicopter.shoot();
		tank.shoot();
		submarine.useSonar();
		}
	public void collectInformation(){
		String selected = (String) defenceBox.getSelectedItem();
		messageArea.append("\nCollecting information from "+selected+ "...\n");
		
		if(selected.equals("Helicopter")){
			helicopter.shoot();
			
		}else if(selected.equals("Tank")){
			tank.shoot();
			
		}else if(selected.equals("Submarine")){
			submarine.useSonar();
			
			}
		}		
		
	public void sendGlobalMessage(){
		String message = messageField.getText().trim();
		
		if(!message.isEmpty()){
			
			messageArea.append("\n[GLOBAL MESAGE] "+ message+ "\n");
			messageField.setText("");
			
			}
		}	
		
	public void sendPrivateMessage(){
		String message = messageField.getText().trim();
		String selected = (String) defenceBox.getSelectedItem();
		if(!message.isEmpty()){
			
			messageArea.append("\n[PRIVATE MESSAGE to"+selected+"] "+ message+ "\n");
			messageField.setText("");
			
			}
		}
		
	public void  clearArea(){
		messageArea.setText("");
		messageArea.append("---Message Area Cleared ---\n");
		}
		 		
	@Override
	public void update(Strength strength,String area, String message){
	    defenceStrength.put(area,strength);
	    calculateOverallStrength();
	    
		messageArea.append("["+area +"] "+ message +"\n");
		
		}
		 
	public void calculateOverallStrength(){
		int total = 0;
		 for(Strength s : defenceStrength.values()){
			 if(s == Strength.LOW){
				 total += 1;
				
			 }else if(s == Strength.MEDIUM){
				 total +=2;
				 
			 }else if(s == Strength.STRONG){
				 total += 3;
				 
			 }else if(s == Strength.HIGH){
				 total += 4;
				 
				}
			 }
			
			if(total <= 3){
				strengthLabel.setText("Overall Strength: LOW");
				
			}else if(total <=6){
				strengthLabel.setText("Overall Strength : MEDIUM");
				
			}else if (total <=9){
				strengthLabel.setText("Overall Strength : STRONG");
				
			}else{
				strengthLabel.setText("Overall Strength : HIGH");
				}
		}
	private SuperDefence getSelectedDefence() {
			String selected = (String) defenceBox.getSelectedItem();

			switch (selected) {
				case "Helicopter":
					return helicopter;

				case "Tank":
					return tank;

				case "Submarine":
					return submarine;

				default:
					return null;
				}	
			}	
	}
