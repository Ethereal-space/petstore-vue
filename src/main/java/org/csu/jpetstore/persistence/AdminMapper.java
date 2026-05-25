package org.csu.jpetstore.persistence;

import org.csu.jpetstore.domain.Account;
import org.csu.jpetstore.domain.Admin;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminMapper {
    void insert(Admin admin);
    Admin getByUsername(String username);
}
