package com.orbitgard.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

@Schema(description = "Result of an internal transfer attempt. A blocked child-limit attempt writes only the sender's BLOCKED debit record and does not move funds.")
public record InternalTransferResponse(

        @Schema(description = "ID of the debit transaction recorded on the sender's wallet.")
        UUID debitTransactionId,

        @Schema(description = "Reference of the debit transaction, quotable by the sender.", example = "TXN-8F3A2B1C")
        String debitReference,

        @Schema(description = "ID of the credit transaction recorded on the receiver's wallet; null when the attempt was blocked by a child spending limit.")
        UUID creditTransactionId,

        @Schema(description = "Reference of the credit transaction, quotable by the receiver; null when blocked.", example = "TXN-4D9E7A02")
        String creditReference,

        @Schema(description = "Attempt status. BLOCKED means a child spending limit was exceeded and no funds moved.", example = "COMPLETED", allowableValues = {"COMPLETED", "PENDING", "BLOCKED"})
        String debitStatus

) {}
