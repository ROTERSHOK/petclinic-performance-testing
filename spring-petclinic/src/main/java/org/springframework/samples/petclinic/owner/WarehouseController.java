package org.springframework.samples.petclinic.owner;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import jakarta.validation.Valid;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
class WarehouseController {

	private static final String VIEWS_WAREHOUSE_CREATE_OR_UPDATE_FORM = "warehouses/createOrUpdateWarehouseForm";

	private final WarehouseRepository warehouses;

	public WarehouseController(WarehouseRepository warehouses) {
		this.warehouses = warehouses;
	}

	@InitBinder
	public void setAllowedFields(WebDataBinder dataBinder) {
		dataBinder.setDisallowedFields("id");
	}

	@ModelAttribute("warehouse")
	public Warehouse findWarehouse(@PathVariable(name = "warehouseId", required = false) Integer warehouseId) {
		return warehouseId == null ? new Warehouse()
				: this.warehouses.findById(warehouseId)
					.orElseThrow(() -> new IllegalArgumentException("Warehouse not found with id: " + warehouseId
							+ ". Please ensure the ID is correct " + "and the warehouse exists in the database."));
	}

	@GetMapping("/warehouses/new")
	public String initCreationForm() {
		return VIEWS_WAREHOUSE_CREATE_OR_UPDATE_FORM;
	}

	@PostMapping("/warehouses/new")
	public String processCreationForm(@Valid Warehouse warehouse, BindingResult result, RedirectAttributes redirectAttributes) {
		if (result.hasErrors()) {
			redirectAttributes.addFlashAttribute("error", "There was an error in creating the warehouse.");
			return VIEWS_WAREHOUSE_CREATE_OR_UPDATE_FORM;
		}

		this.warehouses.save(warehouse);
		redirectAttributes.addFlashAttribute("message", "New Warehouse Created");
		return "redirect:/warehouses/" + warehouse.getId();
	}

	@GetMapping("/warehouses/find")
	public String initFindForm() {
		return "warehouses/findWarehouses";
	}

	@GetMapping("/warehouses")
	public String processFindForm(@RequestParam(defaultValue = "1") int page, Warehouse warehouse, BindingResult result,
	                              Model model) {
		String name = warehouse.getName();
		if (name == null) {
			name = ""; // empty string signifies broadest possible search
		}

		// find warehouses by last name
		Page<Warehouse> warehousesResults = findPaginatedForWarehousesName(page, name);
		if (warehousesResults.isEmpty()) {
			// no warehouses found
			result.rejectValue("name", "notFound", "not found");
			return "warehouses/findWarehouses";
		}

		if (warehousesResults.getTotalElements() == 1) {
			// 1 warehouse found
			warehouse = warehousesResults.iterator().next();
			return "redirect:/warehouses/" + warehouse.getId();
		}

		// multiple warehouses found
		return addPaginationModel(page, model, warehousesResults);
	}

	private String addPaginationModel(int page, Model model, Page<Warehouse> paginated) {
		List<Warehouse> listWarehouses = paginated.getContent();
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", paginated.getTotalPages());
		model.addAttribute("totalItems", paginated.getTotalElements());
		model.addAttribute("listWarehouses", listWarehouses);
		return "warehouses/warehousesList";
	}

	private Page<Warehouse> findPaginatedForWarehousesName(int page, String name) {
		int pageSize = 5;
		Pageable pageable = PageRequest.of(page - 1, pageSize);
		return warehouses.findByNameStartingWith(name, pageable);
	}

	@GetMapping("/warehouses/{warehouseId}/edit")
	public String initUpdateWarehouseForm() {
		return VIEWS_WAREHOUSE_CREATE_OR_UPDATE_FORM;
	}

	@PostMapping("/warehouses/{warehouseId}/edit")
	public String processUpdateWarehouseForm(@Valid Warehouse warehouse, BindingResult result, @PathVariable("warehouseId") int warehouseId,
	                                     RedirectAttributes redirectAttributes) {
		if (result.hasErrors()) {
			redirectAttributes.addFlashAttribute("error", "There was an error in updating the warehouse.");
			return VIEWS_WAREHOUSE_CREATE_OR_UPDATE_FORM;
		}

		if (!Objects.equals(warehouse.getId(), warehouseId)) {
			result.rejectValue("id", "mismatch", "The warehouse ID in the form does not match the URL.");
			redirectAttributes.addFlashAttribute("error", "Warehouse ID mismatch. Please try again.");
			return "redirect:/warehouses/{warehouseId}/edit";
		}

		warehouse.setId(warehouseId);
		this.warehouses.save(warehouse);
		redirectAttributes.addFlashAttribute("message", "Warehouse Values Updated");
		return "redirect:/warehouses/{warehouseId}";
	}

	@GetMapping("/warehouses/{warehouseId}")
	public ModelAndView showWarehouse(@PathVariable("warehouseId") int warehouseId) {
		ModelAndView mav = new ModelAndView("warehouses/warehouseDetails");
		Optional<Warehouse> optionalWarehouse = this.warehouses.findById(warehouseId);
		Warehouse warehouse = optionalWarehouse.orElseThrow(() -> new IllegalArgumentException(
				"Warehouse not found with id: " + warehouseId + ". Please ensure the ID is correct "));
		mav.addObject(warehouse);
		return mav;
	}

}
