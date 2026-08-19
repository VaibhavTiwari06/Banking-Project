package com.banking.application.mapper;

import com.banking.application.dto.AccountDto;
import com.banking.application.dto.AuditLogDto;
import com.banking.application.dto.BeneficiaryDto;
import com.banking.application.dto.NotificationDto;
import com.banking.application.dto.ProfileUpdateRequestDto;
import com.banking.application.dto.RefreshTokenDto;
import com.banking.application.dto.RoleDto;
import com.banking.application.dto.TransactionDto;
import com.banking.application.dto.UserDto;
import com.banking.application.entity.Account;
import com.banking.application.entity.AuditLog;
import com.banking.application.entity.Beneficiary;
import com.banking.application.entity.Notification;
import com.banking.application.entity.ProfileUpdateRequest;
import com.banking.application.entity.RefreshToken;
import com.banking.application.entity.Role;
import com.banking.application.entity.Transaction;
import com.banking.application.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface AppMapper {

    RoleDto toRoleDto(Role role);

    UserDto toUserDto(User user);

    @Mapping(target = "userId", source = "user.id")
    AccountDto toAccountDto(Account account);

    @Mapping(target = "senderAccountId", source = "senderAccount.id")
    @Mapping(target = "receiverAccountId", source = "receiverAccount.id")
    TransactionDto toTransactionDto(Transaction transaction);

    @Mapping(target = "ownerAccountId", source = "ownerAccount.id")
    BeneficiaryDto toBeneficiaryDto(Beneficiary beneficiary);

    @Mapping(target = "recipientUserId", source = "recipientUser.id")
    NotificationDto toNotificationDto(Notification notification);

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "reviewedById", source = "reviewedBy.id")
    ProfileUpdateRequestDto toProfileUpdateRequestDto(ProfileUpdateRequest request);

    @Mapping(target = "actorUserId", source = "actorUser.id")
    AuditLogDto toAuditLogDto(AuditLog auditLog);

    @Mapping(target = "userId", source = "user.id")
    RefreshTokenDto toRefreshTokenDto(RefreshToken refreshToken);
}
