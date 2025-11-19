package com.pablo_arjona.expense_tracker.service;

import com.pablo_arjona.expense_tracker.dto.ExpenseDTO;
import com.pablo_arjona.expense_tracker.entity.Expense;
import com.pablo_arjona.expense_tracker.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository repository;

    public List<Expense> getAll() {
        return repository.findAll();
    }

    public Expense save(ExpenseDTO dto) {
        Expense expense = new Expense();
        expense.setDescription(dto.getDescription());
        expense.setAmount(dto.getAmount());
        expense.setDate(LocalDate.now()); // Asignamos la fecha de hoy automáticamente
        return repository.save(expense);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}