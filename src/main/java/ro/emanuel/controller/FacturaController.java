package ro.emanuel.controller;

import java.sql.SQLException;
import java.util.ArrayList;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import ro.emanuel.dao.FacturaDAO;
import ro.emanuel.pojo.Factura;

@Controller
public class FacturaController {

	@GetMapping("/factura")
	public ModelAndView detaliiFactura(int id) throws ClassNotFoundException, SQLException {
		ModelMap map = new ModelMap();
		Factura dbFactura = FacturaDAO.getFacturaById(id);
		if (dbFactura != null) {
			map.put("factura", dbFactura);
			return new ModelAndView("/factura", map);
		}
		map.put("errMsg", "Factura cu id " + id + " nu a fost gasita");
		return new ModelAndView("/error", map);
	}

	@GetMapping("/facturi")
	public ModelAndView allFacturi() throws ClassNotFoundException, SQLException {
		ModelMap map = new ModelMap();
		ArrayList<Factura> facturi = FacturaDAO.getAll();
		map.put("listaFacturi", facturi);
		return new ModelAndView("/listafacturi", map);
	}

	@GetMapping("/factura/create")
	public ModelAndView createFactura() {
		ModelMap map = new ModelMap();
		Factura f = new Factura();
		map.put("factura", f);
		return new ModelAndView("/createfactura", map);
	}

	@PostMapping("/factura/create")
	public ModelAndView createFactura(@ModelAttribute Factura x) throws ClassNotFoundException, SQLException {
		FacturaDAO.create(x);
		return new ModelAndView("redirect:/facturi");
	}

	@GetMapping("/factura/edit")
	public ModelAndView editFactura(int id) throws ClassNotFoundException, SQLException {
		ModelMap map = new ModelMap();
		Factura f = FacturaDAO.getFacturaById(id);
		map.put("factura", f);
		return new ModelAndView("/editfactura", map);
	}

	@PostMapping("/factura/edit")
	public ModelAndView editFactura(@ModelAttribute Factura x) throws ClassNotFoundException, SQLException {
		FacturaDAO.update(x);
		return new ModelAndView("redirect:/facturi");
	}

	@GetMapping("/factura/delete")
	public ModelAndView deleteFactura(int id) throws ClassNotFoundException, SQLException {
		FacturaDAO.delete(id);
		return new ModelAndView("redirect:/facturi");
	}
}