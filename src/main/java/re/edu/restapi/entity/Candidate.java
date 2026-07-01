package re.edu.restapi.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "candidates")
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "contestant_number", nullable = false, unique = true)
    private String contestantNumber;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "nationality")
    private String nationality;

    @Column(name = "height")
    private Double height; // in cm

    @Column(name = "weight")
    private Double weight; // in kg

    @Column(name = "representative_region")
    private String representativeRegion;

    @Column(name = "biography", length = 1000)
    private String biography;

    @Column(name = "profile_image_url")
    private String profileImageUrl;

    // Constructors
    public Candidate() {
    }

    public Candidate(Long id, String fullName, String contestantNumber, LocalDate dateOfBirth, 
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
