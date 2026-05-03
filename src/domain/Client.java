package domain;
import java.util.UUID;
import domain.enums.KycStatus;

public class Client {
    private UUID id;
    private String email;
    private String phoneNumber;
    private String firstName;
    private String lastName;
    private String middleName;
    private String passportNumber;
    private KycStatus kycStatus;

    public Client(String email, String phoneNumber,
                  String firstName, String lastName,
                  String middleName, String passportNumber) {
        this.id = UUID.randomUUID();
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = middleName;
        this.passportNumber = passportNumber;
        this.kycStatus = KycStatus.PENDING; // Default KYC status
    }

    public void verifyKyc() {
        // Simulate KYC verification process
        // In a real application, this would involve more complex logic and possibly external services
        if (email != null && phoneNumber != null && passportNumber != null) {
            this.kycStatus = KycStatus.VERIFIED;
        } else {
            this.kycStatus = KycStatus.FAILED;
        }
    }

    public UUID getId() {return id;}

    public String getEmail() {return email;}

    public String getPhoneNumber() {return phoneNumber;}

    public String getFirstName() {return firstName;}

    public String getLastName() {return lastName;}

    public String getMiddleName() {return middleName;}

    public String getPassportNumber() {return passportNumber;}

    public KycStatus getKycStatus() {return kycStatus;}
}
