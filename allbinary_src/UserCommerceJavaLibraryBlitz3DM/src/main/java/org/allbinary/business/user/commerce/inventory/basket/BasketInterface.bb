; jpackage org.allbinary.business.user.commerce.inventory.basket
; jinterface BasketInterface
; jabstract BasketInterface addItem_2
; jabstract BasketInterface removeItem_1
; jabstract BasketInterface adjustItem_2
; jabstract BasketInterface getTotalWeight_0
; jabstract BasketInterface getNumberOfItems_0
; jabstract BasketInterface getIds_0
; jabstract BasketInterface getItems_0
; jabstract BasketInterface getNumberOf_1
; jabstract BasketInterface getSubTotal_0
Global BasketInterface__sinit% = 0
Function BasketInterface__clinit%()
    If (BasketInterface__sinit <> 0) Then
        Return 0
    EndIf
    BasketInterface__sinit = 1
    Return 0
    Return 0
End Function

