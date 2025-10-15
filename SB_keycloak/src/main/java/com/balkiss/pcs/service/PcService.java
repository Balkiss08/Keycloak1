package com.balkiss.pcs.service;

import java.util.List;

import com.balkiss.pcs.entities.Marque;
import com.balkiss.pcs.entities.Pc;

public interface PcService {
	
	 Pc savePc(Pc p);
	 Pc updatePc(Pc p);
	 void deletePc(Pc p);
     void deletePcById(Long id);
     Pc getPc(Long id);
	 List<Pc> getAllPcs();
	 
	 List<Pc> findByNomPc(String nom);
	 List<Pc> findByNomPcContains(String nom);
	 List<Pc> findByNomPrix (String nom, Double prix);
	 List<Pc> findByMarque (Marque categorie);
	 List<Pc> findByMarqueIdMarque(Long id);
	 List<Pc> findByOrderByNomPcAsc();
	 List<Pc> trierPcsNomsPrix();

}
