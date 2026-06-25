package org.springframework.samples.petclinic.owner;

import org.springframework.stereotype.Service;

@Service
public class PetRegistrationService {

    public void registerPet(Pet pet, Owner owner) {
        if (owner == null) {
            throw new IllegalArgumentException("Owner must not be null when registering a pet");
        }
        if (pet == null) {
            throw new IllegalArgumentException("Pet must not be null when registering a pet");
        }
        String telephone = owner.getTelephone();
        if (telephone == null || telephone.isBlank()) {
            throw new IllegalArgumentException("Owner must have a telephone number to register a pet");
        }
        owner.addPet(pet);
    }
}