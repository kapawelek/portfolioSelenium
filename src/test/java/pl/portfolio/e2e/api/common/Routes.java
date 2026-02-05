package pl.portfolio.e2e.api.common;

public class Routes {
    public static final String OWNERS = "/owners";
    public static final String PETS = "/pets";
    public static final String VETS = "/vets";
    public static final String VISITS = "/visits";
    public static final String PET_TYPES = "/pettypes";
    public static final String SPECIALTIES = "/specialties";

    public static final String OWNER_BY_ID = "/owners/{id}";
    public static final String PET_BY_ID = "/pets/{id}";
    public static final String VET_BY_ID = "/vets/{id}";
    public static final String VISIT_BY_ID = "/visits/{id}";
    public static final String TYPE_BY_ID = "/pettypes/{id}";
    public static final String SPECIALTY_BY_ID = "/specialties/{id}";

    public static final String OWNER_PETS = "/owners/{id}/pets";
    public static final String OWNER_PET_VISITS = "/owners/{ownerId}/pets/{petId}/visits";
}