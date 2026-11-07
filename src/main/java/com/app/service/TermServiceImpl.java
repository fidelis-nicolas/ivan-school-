package com.app.service;

import com.app.dao.TermDAO;
import com.app.entity.Term;

import java.util.List;
import java.util.Objects;

public class TermServiceImpl implements TermService {
    private final TermDAO termDAO;

    public TermServiceImpl(TermDAO termDAO) {
        this.termDAO = Objects.requireNonNull(termDAO);
    }

    @Override
    public void delete(int id) {
        if (getTermByID(id) == null) {
            throw new IllegalArgumentException("Term with id = " + id + " does not exist.");
        }
        termDAO.deleteTerm(id);
    }

    @Override
    public void update(Term term) {
        if (getTermByID(term.getTermId()) == null) {
            throw new IllegalArgumentException("Term with id = " + term.getTermId() + " does not exist.");
        }
        termDAO.updateTerm(term);
    }

    @Override
    public void create(Term term) {
        termDAO.createTerm(term);
    }

    @Override
    public List<Term> getAll() {
        return termDAO.getAll();
    }

    @Override
    public Term getTermByID(int id) {
        return termDAO.getById(id);
    }
}
