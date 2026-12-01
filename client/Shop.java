import javax.swing.JComponent;
/*
	The shop class! Defines all of the names
	for our skins and creates all of their associated
	shop boxes
*/
class Shop extends JComponent{
	ShopBox[] shopButtons = new ShopBox[Nexus.numSkins];
	TemplateBox welcome;
	String descriptions[] = {
		"Trom",
		"Torstein",
		"Hans",
		"Dwarfy",
		"Ben",
		"Harald",
		"Luke",
		"Sid",
		"J\u00F3n",
		"Blue Astronaut",
		"Red Astronaut",
		"Green Astronaut",
		"Yellow Astronaut",
		"Purple Astronaut",
		"White Astronaut",
		"Fancy Man Ken",
		"Fancy Man Jeremy",
		"Fancy Man Paul",
		"Fancy Man Remi",
		"Princess Lea",
		"Princess Carmen",
		"Lady Alyssa",
		"Lady Kelly",
		"Necromancer",
		"Blood Mage",
		"Fire Wizard",
		"Lightning Wizard",
		"Jerry",
		"Dendromancer",
		"Ice Witch",
		"Moon Mage",
		"Hypnomancer",
		"Queen Wizard",
		"White Wizard",
		"Fire Elemental",
		"Water Elemental",
		"Earth Elemental",
		"Air Elemental",
		"Knight of England",
		"Knight of Ireland",
		"Knight of Iceland",
		"Knight of Norway",
		"Knight of France",
		"Knight of Denmark",
		"Death Knight",
		"Dark Knight",
		"Fire Dragon",
		"Lightning Dragon",
		"Forest Dragon",
		"Vatnadreki",
		"Purp Dreggy",
		"Drake Noir",
		"Green Elf #1",
		"Green Elf #2",
		"Red Elf #1",
		"Red Elf #2",
		"Santa",
		"The Kill3r",
		"Officer Chad",
		"Officer Correy",
		"Officer Linda",
		"Officer Betty",
		"Skat\u00ED",
		"Bjor",
		"\u00DE\u00E1gr",
		"Pj\u00F3\u00F0r the Goblin King",
		"Chef Darren",
		"Chef Julie",
		"Chef Neil",
		"Chef Courtney",
		"Physicist",
		"Chemist",
		"Peld the Gnome",
		"Weren the Gnome",
		"Cleekle the Gnome",
		"\u00DE\u00EDr the Gnome",
		"Chrome Gnome"
	};
	Shop(){
		
		setBounds(0,0,Nexus.l,Nexus.h);
		welcome = new TemplateBox((Nexus.l/2)-320,144,640,32,"Welcome to the shop! Use N and M to scroll. Use the mouse to purchase.");
		add(welcome);
		for(int i = 4;i<Nexus.numSkins;i++){
			shopButtons[i] = new ShopBox((Nexus.l/4)+((i-4) * (ShopBox.shopButtonSize+8)),208,i);
			if(i > 12 && i < 19){
				shopButtons[i].cost = 20;
			}else if(i > 18 && i < 27){
				shopButtons[i].cost = 25;
			}else if(i > 26 && i < 38){
				shopButtons[i].cost = 45;
			}else if(i > 37 && i < 42){
				shopButtons[i].cost = 50;
			}else if(i > 41 && i < 48){
				shopButtons[i].cost = 60;
			}else if(i > 47 && i < 50){
				shopButtons[i].cost = 80;
			}else if(i > 49 && i < 55){
				shopButtons[i].cost = 50;
			}else if(i == 55){
				shopButtons[i].cost = 75;
			}else if(i > 55 && i < 60){
				shopButtons[i].cost = 30;
			}else if(i == 60){
				shopButtons[i].cost = 90;
			}else if(i > 60 && i < 66){
				shopButtons[i].cost = 35;
			}else if(i > 65 && i < 69){
				shopButtons[i].cost = 45;
			}else if(i == 69){
				shopButtons[i].cost = 75;
			}else if(i > 69 && i < 74){
				shopButtons[i].cost = 30;
			}else if(i > 73 && i < 76){
				shopButtons[i].cost = 55;
			}else if(i > 75 && i < 80){
				shopButtons[i].cost = 50;
			}else if(i == 80){
				shopButtons[i].cost = 100;
			}
			shopButtons[i].updateCost();
			try{
				shopButtons[i].updateDescription(descriptions[i-4]);
			}catch(Exception e){}
			if(Nexus.unlockedSkins[i] == 1){
				shopButtons[i].purchase(1);
			}
			add(shopButtons[i]);
		}
	}
	void change(){
		setBounds(0,0,Nexus.l,Nexus.h);
		welcome.change((Nexus.l/2)-320,144,640,32);
		for(int i = 4;i<Nexus.numSkins;i++){
			shopButtons[i].change((Nexus.l/4)+((i-4) * (ShopBox.shopButtonSize+8)),208);
		}
	}
}
