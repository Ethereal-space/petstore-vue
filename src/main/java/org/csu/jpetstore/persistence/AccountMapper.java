package org.csu.jpetstore.persistence;

import org.apache.ibatis.annotations.Param;
import org.csu.jpetstore.domain.Account;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountMapper {
    void insert(Account account);
    void delete(String userid);
    void update(Account account);
    List<Account> query(Account account);
    Account getById(String userid);
    void resetPassword(@Param("userid") String userid, @Param("password") String password);
}
