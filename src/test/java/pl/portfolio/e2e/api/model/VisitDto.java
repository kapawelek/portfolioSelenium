package pl.portfolio.e2e.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class VisitDto {
    private Integer id;
    private String date;
    private String description;
    private Integer petId;

    public VisitDto() {
    }

    public VisitDto(Integer id, String date, String description, Integer petId) {
        this.id = id;
        this.date = date;
        this.description = description;
        this.petId = petId;
    }

    public Integer getId() {
        return id;
    }

    public String getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public Integer getPetId() {
        return petId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Integer id;
        private String date;
        private String description;
        private Integer petId;

        public Builder id(Integer id) {
            this.id = id;
            return this;
        }

        public Builder date(String date) {
            this.date = date;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder petId(Integer petId) {
            this.petId = petId;
            return this;
        }

        public VisitDto build() {
            return new VisitDto(id, date, description, petId);
        }
    }
}