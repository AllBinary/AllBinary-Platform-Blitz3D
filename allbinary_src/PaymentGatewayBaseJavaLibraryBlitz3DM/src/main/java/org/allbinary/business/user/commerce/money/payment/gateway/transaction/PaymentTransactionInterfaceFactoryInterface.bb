; jpackage org.allbinary.business.user.commerce.money.payment.gateway.transaction
; jinterface PaymentTransactionInterfaceFactoryInterface
; jabstract PaymentTransactionInterfaceFactoryInterface getInstance_1
; jabstract PaymentTransactionInterfaceFactoryInterface getSaleTransaction_1
; jabstract PaymentTransactionInterfaceFactoryInterface getCreditTransaction_1
; jabstract PaymentTransactionInterfaceFactoryInterface getAuthorizationTransaction_1
; jabstract PaymentTransactionInterfaceFactoryInterface getCaptureDelayedTransaction_1
; jabstract PaymentTransactionInterfaceFactoryInterface getVoidTransaction_1
; jabstract PaymentTransactionInterfaceFactoryInterface getInquiryTransaction_1
Global PaymentTransactionInterfaceFactoryInterface__sinit% = 0
Function PaymentTransactionInterfaceFactoryInterface__clinit%()
    If (PaymentTransactionInterfaceFactoryInterface__sinit <> 0) Then
        Return 0
    EndIf
    PaymentTransactionInterfaceFactoryInterface__sinit = 1
    Return 0
    Return 0
End Function

