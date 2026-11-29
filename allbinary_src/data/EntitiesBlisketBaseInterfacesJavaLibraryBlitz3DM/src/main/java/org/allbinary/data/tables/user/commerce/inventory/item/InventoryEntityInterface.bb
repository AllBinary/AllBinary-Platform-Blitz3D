; jpackage org.allbinary.data.tables.user.commerce.inventory.item
; jinterface InventoryEntityInterface extends BasicDataTableInterface
; jabstract InventoryEntityInterface getItem_1
; jabstract InventoryEntityInterface getItems_1
; jabstract InventoryEntityInterface getWeight_1
; jabstract InventoryEntityInterface deleteWhere_2
; jabstract InventoryEntityInterface insert_1
; jabstract InventoryEntityInterface update_1
Global InventoryEntityInterface__sinit% = 0
Function InventoryEntityInterface__clinit%()
    If (InventoryEntityInterface__sinit <> 0) Then
        Return 0
    EndIf
    InventoryEntityInterface__sinit = 1
    Return 0
    Return 0
End Function

