package org.csu.jpetstore.persistence;

import org.apache.ibatis.annotations.Param;
import org.csu.jpetstore.domain.Account;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LogMapper {
    void insertLog(@Param("username")String username, @Param("logInfo") String logInfo);
}
