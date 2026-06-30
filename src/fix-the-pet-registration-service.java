package org.springframework.samples.petclinic.owner;

import org.springframework.stereotype.Service;

@Service
public class PetRegistrationService {

    public String registerPet(Pet pet, Owner owner) {
        if (owner == null) {
            throw new IllegalArgumentException("Owner must not be null when registering a pet");
        }
        String telephone = owner.getTelephone();
        owner.addPet(pet);
        return "Pet registered for owner with telephone: " + telephone;
    }
}