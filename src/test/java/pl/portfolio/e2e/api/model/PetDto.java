package pl.portfolio.e2e.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PetDto {
    private Integer id;
    private String name;
    private String birthDate;
    private PetTypeDto type;
    private Integer ownerId;

    public PetDto() {
    }

    public PetDto(Integer id, String name, String birthDate, PetTypeDto type, Integer ownerId) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.type = type;
        this.ownerId = ownerId;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public PetTypeDto getType() {
        return type;
    }

    public Integer getOwnerId() {
        return ownerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Integer id;
        private String name;
        private String birthDate;
        private PetTypeDto type;
        private Integer ownerId;

        public Builder id(Integer id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder birthDate(String birthDate) {
            this.birthDate = birthDate;
            return this;
        }

        public Builder type(PetTypeDto type) {
            this.type = type;
            return this;
        }

        public Builder ownerId(Integer ownerId) {
            this.ownerId = ownerId;
            return this;
        }

        public PetDto build() {
            return new PetDto(id, name, birthDate, type, ownerId);
        }
    }
}