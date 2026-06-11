package org.springframework.samples.petclinic.owner;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.core.style.ToStringCreator;
import org.springframework.samples.petclinic.model.BaseEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "warehouses")
public class Warehouse extends BaseEntity {

	@Column
	@NotBlank
	private String name;

	@Column
	@NotBlank
	private String allowedType;

	@Column
	@NotBlank
	private String sizeLimit;

	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "warehouse_id")
	@OrderBy("name")
	private final List<Golem> golems = new ArrayList<>();

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAllowedType() {
		return this.allowedType;
	}

	public void setAllowedType(String allowedType) {
		this.allowedType = allowedType;
	}

	public String getSizeLimit() {
		return this.sizeLimit;
	}

	public void setSizeLimit(String sizeLimit) {
		this.sizeLimit = sizeLimit;
	}

	public List<Golem> getGolems() {
		return this.golems;
	}

	public void addGolem(Golem golem) {
		if (golem.isNew()) {
			getGolems().add(golem);
		}
	}

	public Golem getGolem(String name) {
		return getGolem(name, false);
	}

	public Golem getGolem(Integer id) {
		for (Golem golem : getGolems()) {
			if (!golem.isNew()) {
				Integer compId = golem.getId();
				if (Objects.equals(compId, id)) {
					return golem;
				}
			}
		}
		return null;
	}

	public Golem getGolem(String name, boolean ignoreNew) {
		for (Golem golem : getGolems()) {
			String compName = golem.getName();
			if (compName != null && compName.equalsIgnoreCase(name)) {
				if (!ignoreNew || !golem.isNew()) {
					return golem;
				}
			}
		}
		return null;
	}

	@Override
	public String toString() {
		return new ToStringCreator(this).append("id", this.getId())
			.append("new", this.isNew())
			.append("name", this.getName())
			.append("allowedType", this.allowedType)
			.append("sizeLimit", this.sizeLimit)
			.toString();
	}

}
