package pl.portfolio.e2e.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.ArrayList;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class VetDto {

    private Integer id;
    private String firstName;
    private String lastName;
    private List<SpecialtyDto> specialties;

    public VetDto() {
    }

    public VetDto(Integer id, String firstName, String lastName, List<SpecialtyDto> specialties) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialties = specialties;
    }

    public Integer getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public List<SpecialtyDto> getSpecialties() {
        return specialties;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Integer id;
        private String firstName;
        private String lastName;
        private List<SpecialtyDto> specialties = new ArrayList<>();

        public Builder id(Integer id) {
            this.id = id;
            return this;
        }

        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Builder specialties(List<SpecialtyDto> specialties) {
            this.specialties = specialties;
            return this;
        }

        public Builder addSpecialty(SpecialtyDto specialty) {
            this.specialties.add(specialty);
            return this;
        }

        public VetDto build() {
            return new VetDto(id, firstName, lastName, specialties);
        }
    }
}