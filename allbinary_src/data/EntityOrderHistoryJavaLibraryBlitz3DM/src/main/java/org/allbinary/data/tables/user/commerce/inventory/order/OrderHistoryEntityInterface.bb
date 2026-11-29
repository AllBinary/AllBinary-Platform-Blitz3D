; jpackage org.allbinary.data.tables.user.commerce.inventory.order
; jinterface OrderHistoryEntityInterface extends BasicDataTableInterface
; jabstract OrderHistoryEntityInterface insert_2
; jabstract OrderHistoryEntityInterface setStatus_2
; jabstract OrderHistoryEntityInterface setPaymentMethod_2
; jabstract OrderHistoryEntityInterface getStoreOrders_1
; jabstract OrderHistoryEntityInterface getOrders_1
; jabstract OrderHistoryEntityInterface getOrders_3
; jabstract OrderHistoryEntityInterface getOrder_1
; jabstract OrderHistoryEntityInterface update_2
Global OrderHistoryEntityInterface__sinit% = 0
Function OrderHistoryEntityInterface__clinit%()
    If (OrderHistoryEntityInterface__sinit <> 0) Then
        Return 0
    EndIf
    OrderHistoryEntityInterface__sinit = 1
    Return 0
    Return 0
End Function

