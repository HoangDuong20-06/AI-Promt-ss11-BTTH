package re.edu.restapi.dto;

import java.time.LocalDate;

public class CandidateDTO {

    private Long id;
    private String fullName;
    private String contestantNumber;
    private LocalDate dateOfBirth;
    private String nationality;
    private Double height;
    private Double weight;
    private String representativeRegion;
    private String biography;
    private String profileImageUrl;

    // Constructors
    public CandidateDTO() {
    }

    public CandidateDTO(Long id, String fullName, String contestantNumber, LocalDate dateOfBirth, 
                        String nationality, Double height, Double weight, String representativeRegion, 
                        String biography, String profileImageUrl) {
        this.id = id;
        this.fullName = fullName;
        this.contestantNumber = contestantNumber;
        this.dateOfBirth = dateOfBirth;
        this.nationality = nationality;
        this.height = height;
        this.weight = weight;
        this.representativeRegion = representativeRegion;
        this.biography = biography;
        this.profileImageUrl = profileImageUrl;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getContestantNumber() {
        return contestantNumber;
    }

    public void setContestantNumber(String contestantNumber) {
        this.contestantNumber = contestantNumber;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public Double getHeight() {
        return height;
    }

    public void setHeight(Double height) {
        this.height = height;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public String getRepresentativeRegion() {
        return representativeRegion;
    }

    public void setRepresentativeRegion(String representativeRegion) {
        this.representativeRegion = representativeRegion;
    }

    public String getBiography() {
        return biography;
    }

    public void setBiography(String biography) {
        this.biography = biography;
    }

    public String getProfileImageUrl() {
        return profileImageUrl;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }
}
