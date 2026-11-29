; jpackage views.admin.inventory.listings
; jinterface InventoryViewSearchInterface
; jabstract InventoryViewSearchInterface searchSingleStaticPage_0
; jabstract InventoryViewSearchInterface searchSingleDynamicPage_0
; jabstract InventoryViewSearchInterface search_0
; jabstract InventoryViewSearchInterface getProduct_1
Global InventoryViewSearchInterface__sinit% = 0
Function InventoryViewSearchInterface__clinit%()
    If (InventoryViewSearchInterface__sinit <> 0) Then
        Return 0
    EndIf
    InventoryViewSearchInterface__sinit = 1
    Return 0
    Return 0
End Function

