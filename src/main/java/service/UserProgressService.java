package service;

import repository.UserProgressRepository;

public class UserProgressService {

    private final UserProgressRepository repository;

    public UserProgressService() {
        repository = new UserProgressRepository();
    }

    public boolean addProblem(int userId, int problemId) {
        return repository.addProblem(userId, problemId);
    }
    public void showMyProblems(int userId){

        repository.showMyProblems(userId);

    }
    public boolean markSolved(int userId, String problemNo) {

        return repository.markSolved(userId, problemNo);

    }
    public void showStatistics(int userId){

        repository.showStatistics(userId);

    }
    public String checkProblemStatus(int userId, int problemId) {

        return repository.checkProblemStatus(userId, problemId);

    }

}