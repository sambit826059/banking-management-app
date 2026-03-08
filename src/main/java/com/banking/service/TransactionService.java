package com.banking.service;

import com.banking.dto.TransactionRequest;
import com.banking.entity.Account;
import com.banking.entity.Transaction;
import com.banking.exception.AccountNotFoundException;
import com.banking.exception.InsufficientBalanceException;
import com.banking.repository.AccountRepository;
import com.banking.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final AccountService accountService;

    @Autowired
    public TransactionService(TransactionRepository transactionRepository,
                              AccountRepository accountRepository,
                              AccountService accountService) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
        this.accountService = accountService;
    }

    public Transaction deposit(Long accountId, TransactionRequest request) {
        Account account = accountService.getAccountById(accountId);

        BigDecimal newBalance = account.getBalance().add(request.getAmount());
        account.setBalance(newBalance);
        accountRepository.save(account);

        Transaction transaction = new Transaction(
                account,
                Transaction.TransactionType.DEPOSIT,
                request.getAmount(),
                request.getDescription() != null ? request.getDescription() : "Deposit"
        );

        return transactionRepository.save(transaction);
    }

    public Transaction withdraw(Long accountId, TransactionRequest request) {
        Account account = accountService.getAccountById(accountId);

        if (account.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException(
                    "Insufficient balance. Current balance: " + account.getBalance() + 
                    ", Requested amount: " + request.getAmount()
            );
        }

        BigDecimal newBalance = account.getBalance().subtract(request.getAmount());
        account.setBalance(newBalance);
        accountRepository.save(account);

        Transaction transaction = new Transaction(
                account,
                Transaction.TransactionType.WITHDRAWAL,
                request.getAmount(),
                request.getDescription() != null ? request.getDescription() : "Withdrawal"
        );

        return transactionRepository.save(transaction);
    }

    @Transactional(readOnly = true)
    public List<Transaction> getTransactionHistory(Long accountId) {
        Account account = accountService.getAccountById(accountId);
        return transactionRepository.findByAccountOrderByTransactionDateDesc(account);
    }

    @Transactional(readOnly = true)
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
}

