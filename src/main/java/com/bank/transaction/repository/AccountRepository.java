package com.bank.transaction.repository;

import com.bank.transaction.entity.AccountEntity;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository for Account operations.
 *
 * IMPORTANT: Use findByIdWithLock() in transfer operations to prevent
 * race conditions. This method applies a pessimistic write lock on the
 * database row, ensuring thread-safe updates.
 */
@Repository
public interface AccountRepository extends JpaRepository<AccountEntity, String> {

    /**
     * Find an account by ID with pessimistic write lock.
     *
     * Use this method when you need to update the account balance to
     * prevent concurrent modifications. The lock is released when the
     * transaction commits or rolls back.
     *
     * IMPORTANT: This must be called within a @Transactional method.
     *
     * @param accountId The account ID to find
     * @return Optional containing the locked account, or empty if not found
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT a FROM AccountEntity a WHERE a.accountId = :accountId")
    Optional<AccountEntity> findByIdWithLock(@Param("accountId") String accountId);
}
