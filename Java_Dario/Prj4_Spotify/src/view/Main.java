package view;

import java.util.Iterator;

import controller.PlayListCtrl;
import model.Brano;
import model.Canzone;
import model.Podcast;

public class Main {
	public static void main(String[] args) {

		PlayListCtrl playlistCtrlITA = new PlayListCtrl("Canzoni Italiane");
		playlistCtrlITA.caricaCanzoniAMano();
		
		System.out.println(playlistCtrlITA.stampaInfo());
		
//		System.out.println("=== Carico in Playlist da File ===");
//		PlayListCtrl playListCtrlFile = new PlayListCtrl("Canzoni Varie da File");
//		playListCtrlFile.caricaCanzoniDaFile("./canzoni.csv");
//		System.out.println(playListCtrlFile.stampaInfo());
		
//		System.out.println("___ Cerco una canzone ___");
//		playListCtrlFile.cerca("Love").forEach(c -> System.out.println(c));
		Brano b1 = new Canzone(null, null, 0, null);
		Brano b2 = new Podcast(null, null, 0, 0);
		
	}
}
