package com.jpmc.midascore.component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Transaction;
import com.jpmc.midascore.repository.UserRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class TransactionConsumer {

    private final UserRepository userRepository;
    private final ObjectMapper objectMapper;

    public TransactionConsumer(UserRepository userRepository,
                                ObjectMapper objectMapper) {
        this.userRepository = userRepository;
        this.objectMapper = objectMapper;
    }


    @KafkaListener(
        topics = "trader-updates",
        groupId = "midas-group"
    )
    public void consume(String message) {

        try {

            System.out.println("RAW MESSAGE = " + message);

            Transaction transaction =
                    objectMapper.readValue(message, Transaction.class);

            System.out.println("TRANSACTION = " + transaction);


            UserRecord sender =
                    userRepository.findById(transaction.getSenderId());

            UserRecord receiver =
                    userRepository.findById(transaction.getRecipientId());


            if(sender != null && receiver != null){

                sender.setBalance(
                    sender.getBalance() - transaction.getAmount()
                );

                receiver.setBalance(
                    receiver.getBalance() + transaction.getAmount()
                );


                userRepository.save(sender);
                userRepository.save(receiver);


                System.out.println(
                    "UPDATED sender=" + sender +
                    " receiver=" + receiver
                );

            } else {

                System.out.println(
                    "USER NOT FOUND " + transaction
                );

            }


        } catch(Exception e){

            e.printStackTrace();

        }
    }
}