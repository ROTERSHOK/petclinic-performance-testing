package org.springframework.samples.petclinic.owner;

import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.samples.petclinic.model.NamedEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "golems")
public class Golem extends NamedEntity {

	@Column
	private String size;

	@Column
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDateTime summoned;

	@ManyToOne
	@JoinColumn(name = "type_id")
	private GolemType type;

	public String getSize() {
		return this.size;
	}

	public void setSize(String size) {
		this.size = size;
	}

	public void setSummoned(LocalDateTime summoned) {
		this.summoned = summoned;
	}

	public LocalDateTime getSummoned() {
		return this.summoned;
	}

	public GolemType getType() {
		return this.type;
	}

	public void setType(GolemType type) {
		this.type = type;
	}

}
