package org.csu.jpetstore.controller.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.csu.jpetstore.common.ApiResponse;
import org.csu.jpetstore.common.ResourceNotFoundException;
import org.csu.jpetstore.domain.Account;
import org.csu.jpetstore.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@Tag(name = "Account", description = "User account management APIs")
public class AccountApiController {
    @Autowired
    private AccountService accountService;

    @GetMapping
    @Operation(summary = "List/search accounts")
    public ApiResponse<List<Account>> listAccounts(Account filter) {
        if (filter == null) {
            filter = new Account();
        }
        return ApiResponse.ok(accountService.query(filter));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get an account by user ID")
    public ApiResponse<Account> getAccount(@PathVariable String id) {
        Account account = accountService.getById(id);
        if (account == null) {
            throw new ResourceNotFoundException("Account", id);
        }
        return ApiResponse.ok(account);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new account")
    public ApiResponse<Account> createAccount(@RequestBody Account account) {
        accountService.insert(account);
        return ApiResponse.ok(account);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing account")
    public ApiResponse<Account> updateAccount(@PathVariable String id, @RequestBody Account account) {
        Account existing = accountService.getById(id);
        if (existing == null) {
            throw new ResourceNotFoundException("Account", id);
        }
        account.setUserid(id);
        accountService.update(account);
        return ApiResponse.ok(account);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an account")
    public ApiResponse<Void> deleteAccount(@PathVariable String id) {
        Account existing = accountService.getById(id);
        if (existing == null) {
            throw new ResourceNotFoundException("Account", id);
        }
        accountService.delete(id);
        return ApiResponse.ok();
    }

    @PutMapping("/{id}/password-reset")
    @Operation(summary = "Reset account password")
    public ApiResponse<String> resetPassword(@PathVariable String id) {
        accountService.resetPassword(id, "123456");
        return ApiResponse.ok("Password reset successfully");
    }
}
