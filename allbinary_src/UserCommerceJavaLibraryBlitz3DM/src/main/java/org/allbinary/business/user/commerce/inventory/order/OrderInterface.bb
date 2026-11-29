; jpackage org.allbinary.business.user.commerce.inventory.order
; jinterface OrderInterface
; jabstract OrderInterface setShippingMethod_1
; jabstract OrderInterface setPaymentMethod_1
; jabstract OrderInterface setSpecial_1
; jabstract OrderInterface setStoreName_1
; jabstract OrderInterface setUserComments_1
; jabstract OrderInterface setUserCancelComments_1
; jabstract OrderInterface setStoreComments_1
; jabstract OrderInterface setStoreCancelComments_1
; jabstract OrderInterface getBasket_0
; jabstract OrderInterface getShippingMethod_0
; jabstract OrderInterface getPaymentMethod_0
; jabstract OrderInterface getSpecial_0
; jabstract OrderInterface getId_0
; jabstract OrderInterface getStoreName_0
; jabstract OrderInterface getUserComments_0
; jabstract OrderInterface getUserCancelComments_0
; jabstract OrderInterface getStoreComments_0
; jabstract OrderInterface getStoreCancelComments_0
Global OrderInterface__sinit% = 0
Function OrderInterface__clinit%()
    If (OrderInterface__sinit <> 0) Then
        Return 0
    EndIf
    OrderInterface__sinit = 1
    Return 0
    Return 0
End Function

