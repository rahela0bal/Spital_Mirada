package ro.emanuel.controller;

import java.sql.SQLException;
import java.util.ArrayList;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import ro.emanuel.dao.InventarDAO;
import ro.emanuel.pojo.Inventar;

@Controller
public class InventarController {

	@GetMapping("/inventar")
	public ModelAndView detaliiInventar(int id) throws ClassNotFoundException, SQLException {
		ModelMap map = new ModelMap();
		Inventar dbInventar = InventarDAO.getInventarById(id);
		if (dbInventar != null) {
			map.put("inventar", dbInventar);
			return new ModelAndView("/inventar", map);
		}
		map.put("errMsg", "Articolul cu id " + id + " nu a fost gasit");
		return new ModelAndView("/error", map);
	}

	@GetMapping("/inventare")
	public ModelAndView allInventar() throws ClassNotFoundException, SQLException {
		ModelMap map = new ModelMap();
		ArrayList<Inventar> inventare = InventarDAO.getAll();
		map.put("listaInventar", inventare);
		return new ModelAndView("/listainventar", map);
	}

	@GetMapping("/inventar/create")
	public ModelAndView createInventar() {
		ModelMap map = new ModelMap();
		Inventar i = new Inventar();
		map.put("inventar", i);
		return new ModelAndView("/createinventar", map);
	}

	@PostMapping("/inventar/create")
	public ModelAndView createInventar(@ModelAttribute Inventar x) throws ClassNotFoundException, SQLException {
		InventarDAO.create(x);
		return new ModelAndView("redirect:/inventare");
	}

	@GetMapping("/inventar/edit")
	public ModelAndView editInventar(int id) throws ClassNotFoundException, SQLException {
		ModelMap map = new ModelMap();
		Inventar i = InventarDAO.getInventarById(id);
		map.put("inventar", i);
		return new ModelAndView("/editinventar", map);
	}

	@PostMapping("/inventar/edit")
	public ModelAndView editInventar(@ModelAttribute Inventar x) throws ClassNotFoundException, SQLException {
		InventarDAO.update(x);
		return new ModelAndView("redirect:/inventare");
	}

	@GetMapping("/inventar/delete")
	public ModelAndView deleteInventar(int id) throws ClassNotFoundException, SQLException {
		InventarDAO.delete(id);
		return new ModelAndView("redirect:/inventare");
	}
}