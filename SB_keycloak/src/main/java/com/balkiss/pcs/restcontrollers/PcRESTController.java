package com.balkiss.pcs.restcontrollers;

import java.util.List;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.balkiss.pcs.entities.Pc;
import com.balkiss.pcs.repos.PcRepository;
import com.balkiss.pcs.service.PcService;
@RestController 
@RequestMapping("/api/pcs")
@CrossOrigin(origins = "http://localhost:4200")
public class PcRESTController {
	@Autowired
	PcService pcService;
	@Autowired
	PcRepository pcRepository;
	
	@GetMapping("/auth")
	Authentication getAuth(Authentication auth)
	{
	return auth;
	}
	
	@RequestMapping(path="all",method =RequestMethod.GET)
	public List<Pc> getAllPcs() {
		return pcService.getAllPcs();
	 } 		
	
	@RequestMapping(value="/getbyid/{id}",method = RequestMethod.GET)
	//@GetMapping("/getbyid/{id}")
	public Pc getPcById(@PathVariable("id") Long id) {	
		return pcService.getPc(id);
    }
	
	@RequestMapping(value="/addpc",method = RequestMethod.POST)
	
	public Pc createPc(@RequestBody Pc pc) {
		return pcService.savePc(pc);
	}

	@RequestMapping(value="/updatepc",method = RequestMethod.PUT)
	//@PutMapping("/updateprod")
	public Pc updatePc(@RequestBody Pc pc) {
		return pcService.updatePc(pc);
	}

	@RequestMapping(value="/delpc/{id}",method = RequestMethod.DELETE)
	public void deletePc(@PathVariable("id") Long id)
	{
		pcService.deletePcById(id);
	}
	
	@RequestMapping(value="/pcsmarq/{idMarque}",method = RequestMethod.GET)
	public List<Pc> getPcsByMarqueId(@PathVariable("idMarque") Long idMarque) {
		return pcService.findByMarqueIdMarque(idMarque);
	 }


}
