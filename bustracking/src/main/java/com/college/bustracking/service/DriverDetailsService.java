package com.college.bustracking.service;

import com.college.bustracking.model.DriverDetails;
import com.college.bustracking.model.User;
import com.college.bustracking.repository.BusRepository;
import com.college.bustracking.repository.DriverDetailsRepository;
import com.college.bustracking.repository.UserRepository;
import com.college.bustracking.enums.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DriverDetailsService {

    @Autowired
    private DriverDetailsRepository driverDetailsRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BusRepository busRepository;

    // ✅ Get all drivers
    public List<DriverDetails> getAllDrivers() {
        return driverDetailsRepository.findAll();
    }

    // ✅ Get driver by ID
    public Optional<DriverDetails> getDriverById(Long id) {
        return driverDetailsRepository.findById(id);
    }

    // ✅ Create Driver + corresponding User
    public DriverDetails createDriver(DriverDetails driver) {
        User user = driver.getUser();

        if (user == null) {
            throw new RuntimeException("User details required to create a driver.");
        }

        // ensure driver has DRIVER role
        user.setRole(Role.DRIVER);

        // Step 1️⃣ Save user first (parent)
        userRepository.save(user);

        // Step 2️⃣ Link back to driver
        driver.setUser(user);

        // Step 3️⃣ Save driver
        return driverDetailsRepository.save(driver);
    }

    // ✅ Update driver + user details
    public DriverDetails updateDriver(Long id, DriverDetails updatedDriver) {
        return driverDetailsRepository.findById(id)
                .map(driver -> {
                    driver.setLicenseNo(updatedDriver.getLicenseNo());
                    driver.setExperienceYears(updatedDriver.getExperienceYears());
                    driver.setStatus(updatedDriver.getStatus());

                    // update user details too
                    if (updatedDriver.getUser() != null) {
                        User user = driver.getUser();
                        User updatedUser = updatedDriver.getUser();

                        user.setName(updatedUser.getName());
                        user.setEmail(updatedUser.getEmail());
                        user.setPhone(updatedUser.getPhone());

//                        user.setPasswordHash(updatedUser.getPasswordHash());

                        userRepository.save(user);
                    }

                    return driverDetailsRepository.save(driver);
                })
                .orElseThrow(() -> new RuntimeException("Driver not found with id " + id));
    }

    // ✅ Delete driver safely
    public String deleteDriver(Long id) {
        DriverDetails driver = driverDetailsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Driver not found with id " + id));

        long assignedBusCount = busRepository.countByDriverId(id);
        if (assignedBusCount > 0) {
            return "Cannot delete driver — assigned to " + assignedBusCount + " bus(es)";
        }

        // Delete driver first
        driverDetailsRepository.delete(driver);

        // Delete corresponding user
        if (driver.getUser() != null) {
            userRepository.delete(driver.getUser());
        }

        return "✅ Driver and linked user deleted successfully.";
    }
}
