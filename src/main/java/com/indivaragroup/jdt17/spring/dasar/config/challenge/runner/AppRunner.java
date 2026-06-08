package com.indivaragroup.jdt17.spring.dasar.config.challenge.runner;

import com.indivaragroup.jdt17.spring.dasar.config.challenge.service.GreetingMessageService;
import com.indivaragroup.jdt17.spring.dasar.config.challenge.service.ResourceReaderService;
import com.indivaragroup.jdt17.spring.dasar.config.challenge.service.StoreInfoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Locale;

@Component
public class AppRunner implements CommandLineRunner {
    private final StoreInfoService storeInfoService;
    private final ResourceReaderService resourceReaderService;
    private final GreetingMessageService greetingMessageService;

    public AppRunner(
            StoreInfoService storeInfoService,
            ResourceReaderService resourceReaderService,
            GreetingMessageService greetingMessageService
    ) {
        this.storeInfoService = storeInfoService;
        this.resourceReaderService = resourceReaderService;
        this.greetingMessageService = greetingMessageService;
    }

    @Override
    public void run(String... args) throws IOException {
        System.out.println(resourceReaderService.readBanner());

        storeInfoService.printInfo();
        System.out.println();

        System.out.println("[EN] " + greetingMessageService.getGreeting(Locale.ENGLISH));
        System.out.println(greetingMessageService.getStatus(Locale.ENGLISH));
        System.out.println();

        Locale localeId = new Locale("id", "ID");
        System.out.println("[ID] " + greetingMessageService.getGreeting(localeId));
        System.out.println(greetingMessageService.getStatus(localeId));
    }
}
