package tech.tokorayane.evensourcingcqrs.commands.aggregates;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import tech.tokorayane.evensourcingcqrs.commands.commands.AddAccountCommand;
import tech.tokorayane.evensourcingcqrs.enums.AccountStatus;
import tech.tokorayane.evensourcingcqrs.events.AccountCreatedEvent;

@Aggregate
@Slf4j
public class AccountAggregate {
    @AggregateIdentifier
    private String accountId;
    private double balance;
    private AccountStatus status;

    public AccountAggregate() {}

    @CommandHandler
    public AccountAggregate(AddAccountCommand addAccountCommand) {
        if (addAccountCommand.getInitialBalance() < 0) {
            throw new IllegalArgumentException("Le solde initial doit être positif");
        }

        log.info("=================== AddAccountCommand Received ===================");
        AggregateLifecycle.apply(new AccountCreatedEvent(
                addAccountCommand.getId(),
                addAccountCommand.getInitialBalance(),
                addAccountCommand.getCurrency(),
                AccountStatus.CREATED
        ));
    }

    @EventSourcingHandler
    public void on(AccountCreatedEvent event) {
        log.info("=========== AccountCreatedEvent occurs ======================");
        this.accountId = event.getId();
        this.balance = event.getInitialBalance();
        this.status = event.getStatus();
    }
}
