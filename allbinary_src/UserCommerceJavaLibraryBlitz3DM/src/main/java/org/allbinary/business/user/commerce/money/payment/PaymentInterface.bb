; jpackage org.allbinary.business.user.commerce.money.payment
; jinterface PaymentInterface
; jabstract PaymentInterface setName_1
; jabstract PaymentInterface setType_1
; jabstract PaymentInterface setExpiration_1
; jabstract PaymentInterface setNumber_1
; jabstract PaymentInterface getId_0
; jabstract PaymentInterface getName_0
; jabstract PaymentInterface getType_0
; jabstract PaymentInterface getExpiration_0
; jabstract PaymentInterface getEncryption_0
; jabstract PaymentInterface getNumber_0
; jabstract PaymentInterface getLastFour_0
; jabstract PaymentInterface isDefault_0
Global PaymentInterface__sinit% = 0
Function PaymentInterface__clinit%()
    If (PaymentInterface__sinit <> 0) Then
        Return 0
    EndIf
    PaymentInterface__sinit = 1
    Return 0
    Return 0
End Function

