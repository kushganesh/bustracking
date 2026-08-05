package com.college.bustracking.service;

import com.college.bustracking.model.DriverDetails;
import com.college.bustracking.model.User;
import com.college.bustracking.repository.BusRepository;
import com.college.bustracking.repository.DriverDetailsRepository;
import com.college.bustracking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DriverDetailsRepository driverDetailsRepository;

    @Autowired
    private BusRepository busRepository;

    // ✅ Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ✅ Get user by ID
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    // ✅ Create new user
    public User createUser(User user) {
        // If the user is a driver, link the driverDetails with the user
        System.out.println(user);
        if (user.getDriverDetails() != null) {
            DriverDetails driver = user.getDriverDetails();
            System.out.println(driver);
            driver.setUser(user);
        }
        return userRepository.save(user);
    }

    // ✅ Update user details
    public User updateUser(Long id, User updatedUser) {
        return userRepository.findById(id).map(user -> {
            user.setName(updatedUser.getName());
            user.setEmail(updatedUser.getEmail());
            user.setPhone(updatedUser.getPhone());
            user.setPasswordHash(updatedUser.getPasswordHash());
            user.setRole(updatedUser.getRole());

            if (updatedUser.getDriverDetails() != null) {
                DriverDetails driver = updatedUser.getDriverDetails();
                driver.setUser(user);
                user.setDriverDetails(driver);
            }

            return userRepository.save(user);
        }).orElseThrow(() -> new RuntimeException("User not found with id " + id));
    }

    // ✅ Delete user (with business rule)
    public String deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 👉 Check if user is a driver
        if (user.getDriverDetails() != null) {
            DriverDetails driver = user.getDriverDetails();

            // ✅ Count buses assigned to this driver
            long assignedBusCount = busRepository.countByDriverId(driver.getId());

            if (assignedBusCount > 0) {
                return "Cannot delete driver — assigned to " + assignedBusCount + " bus(es)";
            }

            // ✅ Safe to delete driver details first
            driverDetailsRepository.delete(driver);
        }

        // ✅ Finally delete user
        userRepository.delete(user);
        return "User deleted successfully";
    }
}
