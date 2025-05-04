package pack;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;

public class MusicListPage extends JFrame implements ActionListener{

	
	public MusicListPage() {
		// TODO Auto-generated constructor stub
		this.setTitle("Mood Tunes-Be always in the Mood");
        this.setSize(800, 600);
        this.setLocationRelativeTo(null);
        this.setLayout(null);
        this.getContentPane().setBackground(new Color(24, 24, 32));
        
        
        
        //Add a row 
        JPanel cat1 = createHorizontalPane();
        cat1.setBounds(50,100,700,300);
        this.add(cat1);
        
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
        
	}
	
	private static JPanel createHorizontalPane() {
		JPanel cardPanel = new JPanel();
		cardPanel.setBackground(new Color(24, 24, 32));
		cardPanel.setLayout(new BoxLayout(cardPanel,BoxLayout.X_AXIS));
		
		for(int i= 0;i<10;i++) {
			CardComponent card = new CardComponent("Kaho na Pyar Hai"+(i+1),"src/music/KahoNaPyarHai.mp3","src/images/kahoNaPyarHai.jpeg");
			card.setMaximumSize(new Dimension(300,300));
			card.setPreferredSize(new Dimension(300,300));
			cardPanel.add(card);
			//this below line creates a gap between each card item
			cardPanel.add(Box.createRigidArea(new Dimension(10,0)));	
		}
		
		//Scroll Pane with scrollbar hidden
		JScrollPane scrollPane = new JScrollPane(cardPanel);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
		scrollPane.setBorder(null);
		scrollPane.getViewport().setOpaque(false);
		scrollPane.setOpaque(false);
		
		JButton leftBtn = new RoundButton("<");
		JButton rightBtn = new RoundButton(">");
		
		int scrollAmount = 300;
		
		leftBtn.addActionListener(e->{
			JScrollBar hBar = scrollPane.getHorizontalScrollBar();
			hBar.setValue(hBar.getValue() - scrollAmount);
			
		});
		
		rightBtn.addActionListener(e->{
			JScrollBar hBar = scrollPane.getHorizontalScrollBar();
			hBar.setValue(hBar.getValue() + scrollAmount);
			
		});
		
		JPanel leftPanel = new JPanel(new GridBagLayout());
		leftPanel.setOpaque(false);
		leftPanel.add(leftBtn);

		JPanel rightPanel = new JPanel(new GridBagLayout());
		rightPanel.setOpaque(false);
		rightPanel.add(rightBtn);

		
		
		//Row panel with buttons + scroll pane in center
		JPanel rowPanel = new JPanel(new BorderLayout());
		rowPanel.setOpaque(false);
		rowPanel.setMaximumSize(new Dimension(1000,200));
//		rowPanel.add(leftBtn,BorderLayout.WEST);
//		rowPanel.add(rightBtn,BorderLayout.EAST);
		rowPanel.add(scrollPane,BorderLayout.CENTER);
		rowPanel.add(leftPanel, BorderLayout.WEST);
		rowPanel.add(rightPanel, BorderLayout.EAST);
		
		
		return rowPanel;
		
		
	}
	
	

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
	}

}
