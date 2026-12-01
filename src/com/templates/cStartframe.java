package com.templates;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;


import com.partials.cColor;

import com.partials.cFont;


public abstract class cStartframe extends JFrame{
    public cJendela.Kanvas latarbelakang = new cJendela.Kanvas();
    public JPanel kartumulai = new JPanel();
    public JLabel judulmulai = new JLabel("AAAAHHHH ENAKK");



    public cStartframe(){
    super();    

    latarbelakang.setBackground(cColor.BLUE);
    latarbelakang.setBounds(0, 0, 1280, 720);
    latarbelakang.setLayout(null);
    kartumulai.setBackground(cColor.WHITE90);
    kartumulai.setBounds(415, 90, 450, 540);
    kartumulai.setLayout(null);
    judulmulai.setFont(cFont.fontjudulmulai);
    judulmulai.setForeground(cColor.BLACK);
    judulmulai.setBounds(0, 30, 450, 40);
    judulmulai.setVerticalAlignment(JLabel.CENTER);
    judulmulai.setHorizontalAlignment(JLabel.CENTER);
    
    
   
    kartumulai.add(judulmulai);
   
    latarbelakang.add(kartumulai);
    // jendela dengan tombol minimize / maximize / close bawaan Windows
    // semua tampilan ikut membesar/mengecil mengikuti ukuran jendela
    cJendela.pasang(this, latarbelakang, cColor.BLUE);
   }

   public cStartframe(String judul){
    this();
    setTitle(judul);
   }
  
}
