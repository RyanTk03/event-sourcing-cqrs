package tech.tokorayane.evensourcingcqrs.commands.DTOs;

public record AddNewAccountRequestDTO(double initialBalance, String currency) {
}
