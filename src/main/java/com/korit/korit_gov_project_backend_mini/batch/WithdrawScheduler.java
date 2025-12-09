package com.korit.korit_gov_project_backend_mini.batch;

import com.korit.korit_gov_project_backend_mini.entity.User;
import com.korit.korit_gov_project_backend_mini.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class WithdrawScheduler {
    private final UserRepository userRepository;

    @Scheduled(cron = "0 0 3 * * ?")
    public void deleteExpiredUser() {
        System.out.println("스케줄러 작동");
        userRepository.deleteUser();
    }
}
