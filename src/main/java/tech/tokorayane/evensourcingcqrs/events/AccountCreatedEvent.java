package tech.tokorayane.evensourcingcqrs.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import tech.tokorayane.evensourcingcqrs.enums.AccountStatus;

@Getter @AllArgsConstructor
public class AccountCreatedEvent {
    private String id;
    private double initialBalance;
    private String currency;
    private AccountStatus status;
}
