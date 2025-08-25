package com.hnure.interactive.services;

import com.hnure.interactive.models.Client;
import com.hnure.interactive.models.Transportation;
import com.hnure.interactive.repository.CategoryRepository;
import com.hnure.interactive.repository.StatusRepository;
import com.hnure.interactive.repository.TransportationRepository;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class TransportationService {
    private final TransportationRepository transportationRepository;
    private final StatusRepository statusRepository;
    private final CategoryRepository categoryRepository;

    public TransportationService(TransportationRepository transportationRepository, StatusRepository statusRepository, CategoryRepository categoryRepository) {
        this.transportationRepository = transportationRepository;
        this.statusRepository = statusRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Transportation> getTransportations(Client client) {
        return transportationRepository.findAllByClientId(client.getId());
    }


    public void createTransportation(Transportation transportation) {
        transportation.setStatus(statusRepository.findByName("new").get());
        transportation.setCategory(categoryRepository.findByName(transportation.getCategory().getName()).get());
        transportation.setPrice(calculatePrice(transportation));
        transportationRepository.save(transportation);
    }

    public Double calculatePrice(Transportation transportation) {
        double price = 50.0;
        int size_factor = 1;
        size_factor += transportation.getLength() > 6 ? 1 : 0;
        size_factor += transportation.getWidth() > 1.5 ? 1 : 0;
        size_factor += transportation.getHeight() > 2 ? 1 : 0;

        double size = transportation.getLength() + transportation.getHeight() + transportation.getWidth();
        price += size * size_factor;
        price += transportation.getWeight() * 0.1;
        price *= categoryRepository.findByName(transportation.getCategory().getName()).get().getPriceFactor();

        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, 1);
        price *= transportation.getTransportationDate().before(new Date(calendar.getTimeInMillis())) ? 1.5 : 1;
        return price;
    }
}