; jpackage org.allbinary.data.tables.user.commerce.money.payment
; jinterface PaymentEntityInterface extends BasicDataTableInterface
; jabstract PaymentEntityInterface getLastId_1
; jabstract PaymentEntityInterface setDefault_2
; jabstract PaymentEntityInterface getDefault_1
; jabstract PaymentEntityInterface get_1
; jabstract PaymentEntityInterface add_2
; jabstract PaymentEntityInterface remove_2
; jabstract PaymentEntityInterface insert_1
Global PaymentEntityInterface__sinit% = 0
Function PaymentEntityInterface__clinit%()
    If (PaymentEntityInterface__sinit <> 0) Then
        Return 0
    EndIf
    PaymentEntityInterface__sinit = 1
    Return 0
    Return 0
End Function

