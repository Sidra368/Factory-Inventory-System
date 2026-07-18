import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
public class ChooseFrame extends JFrame implements ActionListener {

     Factory f ;

	JFrame frame = new JFrame();
	
	JButton button1 =new JButton("Maneger");
	JButton button2 = new JButton("Supervisor");
    JPanel panel = new JPanel(new GridBagLayout());
  
	public ChooseFrame(String userID,Factory f ){
		this.f=f;

		panel.setBackground(new Color(0x6D2932));
		
		button1.setBackground(new Color(0xE8D8C4));

		button2.setBackground(new Color(0xE8D8C4));
        button1.setFocusable(false);
        button2.setFocusable(false);


        frame.getContentPane().setBackground(new Color(0x6D2932));
	
	
		button1.addActionListener(this);
		button2.addActionListener(this);
		this.setTitle("choose");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(420, 420);
		frame.setLayout(null);
		frame.setVisible(true);
              
        setExtendedState(JFrame.MAXIMIZED_BOTH); 
        setLayout(new GridBagLayout());


 
        Font font = new Font("Arial", Font.BOLD, 40);
        button1.setFont(font);
        button2.setFont(font);

        button1.setPreferredSize(new Dimension(300, 150));
        button2.setPreferredSize(new Dimension(300, 150));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 30, 0, 30); 
        gbc.gridx = 0;
       panel. add(button1, gbc);

        gbc.gridx = 1;
       panel. add(button2, gbc);

    setContentPane(panel);
        setVisible(true);}
    

	@Override
	public void actionPerformed(ActionEvent e) {
		
	
	   if(e.getSource()==button1) {
			 

		 new manager(f).setVisible(true);;}
	
		if(e.getSource()==button2) {
			  new supervisor(f).setVisible(true);



		}


	}

}
