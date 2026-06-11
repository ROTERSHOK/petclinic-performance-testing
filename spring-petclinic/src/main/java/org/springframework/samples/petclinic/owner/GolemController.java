package org.springframework.samples.petclinic.owner;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.validation.Valid;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/warehouses/{warehouseId}")
class GolemController {

	private static final String VIEWS_GOLEMS_CREATE_OR_UPDATE_FORM = "golems/createOrUpdateGolemForm";

	private final WarehouseRepository warehouses;

	private final GolemTypeRepository types;

	public GolemController(WarehouseRepository warehouses, GolemTypeRepository types) {
		this.warehouses = warehouses;
		this.types = types;
	}

	@ModelAttribute("types")
	public Collection<GolemType> populateGolemTypes() {
		return this.types.findGolemTypes();
	}

	@ModelAttribute("warehouse")
	public Warehouse findWarehouse(@PathVariable("warehouseId") int warehouseId) {
		Optional<Warehouse> optionalWarehouse = this.warehouses.findById(warehouseId);
		Warehouse warehouse = optionalWarehouse.orElseThrow(() -> new IllegalArgumentException(
				"Warehouse not found with id: " + warehouseId + ". Please ensure the ID is correct "));
		return warehouse;
	}

	@ModelAttribute("golem")
	public Golem findGolem(@PathVariable("warehouseId") int warehouseId,
	                     @PathVariable(name = "golemId", required = false) Integer golemId) {

		if (golemId == null) {
			return new Golem();
		}

		Optional<Warehouse> optionalWarehouse = this.warehouses.findById(warehouseId);
		Warehouse warehouse = optionalWarehouse.orElseThrow(() -> new IllegalArgumentException(
				"Warehouse not found with id: " + warehouseId + ". Please ensure the ID is correct "));
		return warehouse.getGolem(golemId);
	}

	@InitBinder("warehouse")
	public void initWarehouseBinder(WebDataBinder dataBinder) {
		dataBinder.setDisallowedFields("id", "name", "allowedType", "sizeLimit");
	}

	@InitBinder("golem")
	public void initGolemBinder(WebDataBinder dataBinder) {
		dataBinder.setValidator(new GolemValidator());
	}

	@GetMapping("/golems/new")
	public String initCreationForm(Warehouse warehouse, ModelMap model) {
		Golem golem = new Golem();
		warehouse.addGolem(golem);
		return VIEWS_GOLEMS_CREATE_OR_UPDATE_FORM;
	}

	@PostMapping("/golems/new")
	public String processCreationForm(Warehouse warehouse, @Valid Golem golem, BindingResult result,
	                                  RedirectAttributes redirectAttributes) {

		if (StringUtils.hasText(golem.getName()) && golem.isNew() && warehouse.getGolem(golem.getName(), true) != null) {
			result.rejectValue("name", "duplicate", "already exists");
		}

		// тип голема должен совпадать с allowed_type склада
		String warehouseAllowedType = warehouse.getAllowedType();
		String golemTypeName = golem.getType().getName();

		if (!golemTypeName.equals(warehouseAllowedType)) {
			result.rejectValue("type", "invalid",
				"only " + warehouseAllowedType + " golems are allowed in this warehouse");
		}

		// размер голема должен совпадать с size_limit склада
		String warehouseSizeLimit = warehouse.getSizeLimit();
		String golemSize = golem.getSize();

		if (warehouseSizeLimit != null && !warehouseSizeLimit.equals(golemSize)) {
			result.rejectValue("size", "invalid",
				"only " + warehouseSizeLimit + " golems are allowed in this warehouse");
		}

		if (result.hasErrors()) {
			return VIEWS_GOLEMS_CREATE_OR_UPDATE_FORM;
		}

		golem.setSummoned(LocalDateTime.now());
		warehouse.addGolem(golem);
		this.warehouses.save(warehouse);
		redirectAttributes.addFlashAttribute("message", "New Golem has been Added");
		return "redirect:/warehouses/{warehouseId}";
	}

	@GetMapping("/golems/{golemId}/edit")
	public String initUpdateForm() {
		return VIEWS_GOLEMS_CREATE_OR_UPDATE_FORM;
	}

	@PostMapping("/golems/{golemId}/edit")
	public String processUpdateForm(Warehouse warehouse, @Valid Golem golem, BindingResult result,
	                                RedirectAttributes redirectAttributes) {

		String golemName = golem.getName();

		// не должно быть дублей имени голема на складе
		if (StringUtils.hasText(golemName)) {
			Golem existingGolem = warehouse.getGolem(golemName, false);
			if (existingGolem != null && !Objects.equals(existingGolem.getId(), golem.getId())) {
				result.rejectValue("name", "duplicate", "already exists");
			}
		}

		if (result.hasErrors()) {
			return VIEWS_GOLEMS_CREATE_OR_UPDATE_FORM;
		}

		updateGolemDetails(warehouse, golem);
		redirectAttributes.addFlashAttribute("message", "Golem details has been edited");
		return "redirect:/warehouses/{warehouseId}";
	}

	/**
	 * Updates the golem details if it exists or adds a new golem to the warehouse.
	 * @param warehouse The warehouse of the golem
	 * @param golem The golem with updated details
	 */
	private void updateGolemDetails(Warehouse warehouse, Golem golem) {
		Integer id = golem.getId();
		Assert.state(id != null, "'golem.getId()' must not be null");
		Golem existingGolem = warehouse.getGolem(id);
		if (existingGolem != null) {
			// Update existing golem's properties
			existingGolem.setName(golem.getName());
			existingGolem.setSummoned(golem.getSummoned());
			existingGolem.setType(golem.getType());
		}
		else {
			warehouse.addGolem(golem);
		}
		this.warehouses.save(warehouse);
	}

}
