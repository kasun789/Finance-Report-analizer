package com.fa.financialReportAnalizer.dao;

import com.fa.financialReportAnalizer.model.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserAccountDao extends JpaRepository<UserAccount, Integer> {
}
