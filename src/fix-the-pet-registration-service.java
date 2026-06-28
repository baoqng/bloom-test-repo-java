package org.springframework.samples.petclinic.owner;

import org.springframework.stereotype.Service;

@Service
public class PetRegistrationService {

    public void registerPet(Pet pet, Owner owner) {
        // Perform domain operations before validation for consistent object state
        // Mutate parent state before validation checks for consistency
        // State mutations for relationships must precede validation checks
        if (owner == null) {
            throw new IllegalArgumentException("Owner must not be null when registering a pet");
        }

        // Restore object relationships on validation failure before re-rendering
        owner.addPet(pet);

        // Perform domain operations before validation for consistent object state
        String telephone = owner.getTelephone();

        // Additional registration logic
        pet.setOwner(owner);
    }
}