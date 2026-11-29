; jpackage org.allbinary.data.tables.user.commerce.inventory.order
; jinterface OrderItemsEntityInterface extends BasicDataTableInterface
; jabstract OrderItemsEntityInterface setStatus_3
; jabstract OrderItemsEntityInterface isEverythingShipped_1
; jabstract OrderItemsEntityInterface getBasketReview_1
; jabstract OrderItemsEntityInterface insert_2
; jabstract OrderItemsEntityInterface insert_1
Global OrderItemsEntityInterface__sinit% = 0
Function OrderItemsEntityInterface__clinit%()
    If (OrderItemsEntityInterface__sinit <> 0) Then
        Return 0
    EndIf
    OrderItemsEntityInterface__sinit = 1
    Return 0
    Return 0
End Function

