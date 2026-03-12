package ro.emanuel.controller;

import java.sql.SQLException;
import java.util.ArrayList;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import ro.emanuel.dao.PacientDAO;
import ro.emanuel.pojo.Pacient;

@Controller
public class PacientController {

	@GetMapping("/pacient")
	public ModelAndView detaliiPacient(int id) throws ClassNotFoundException, SQLException {
		ModelMap map = new ModelMap();
		Pacient dbPacient = PacientDAO.getPacientById(id);
		if (dbPacient != null) {
			map.put("pacient", dbPacient);
			return new ModelAndView("/pacient", map);
		}
		map.put("errMsg", "Pacientul cu id " + id + " nu a fost gasit");
		return new ModelAndView("/error", map);
	}

	@GetMapping("/pacienti")
	public ModelAndView allPacienti() throws ClassNotFoundException, SQLException {
		ModelMap map = new ModelMap();
		ArrayList<Pacient> pacienti = PacientDAO.getAll();
		map.put("listaPacienti", pacienti);
		return new ModelAndView("/listapacienti", map);
	}

	@GetMapping("/pacient/create")
	public ModelAndView createPacient() {
		ModelMap map = new ModelMap();
		Pacient p = new Pacient();
		map.put("pacient", p);
		return new ModelAndView("/createpacient", map);
	}

	@PostMapping("/pacient/create")
	public ModelAndView createPacient(@ModelAttribute Pacient x) throws ClassNotFoundException, SQLException {
		PacientDAO.create(x);
		return new ModelAndView("redirect:/pacienti");
	}

	@GetMapping("/pacient/edit")
	public ModelAndView editPacient(int id) throws ClassNotFoundException, SQLException {
		ModelMap map = new ModelMap();
		Pacient p = PacientDAO.getPacientById(id);
		map.put("pacient", p);
		return new ModelAndView("/editpacient", map);
	}

	@PostMapping("/pacient/edit")
	public ModelAndView editPacient(@ModelAttribute Pacient x) throws ClassNotFoundException, SQLException {
		PacientDAO.update(x);
		return new ModelAndView("redirect:/pacienti");
	}

	@GetMapping("/pacient/delete")
	public ModelAndView deletePacient(int id) throws ClassNotFoundException, SQLException {
		PacientDAO.delete(id);
		return new ModelAndView("redirect:/pacienti");
	}
}