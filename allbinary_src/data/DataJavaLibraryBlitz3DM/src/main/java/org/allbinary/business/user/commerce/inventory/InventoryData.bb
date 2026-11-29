; jpackage org.allbinary.business.user.commerce.inventory
; jclass InventoryData extends Object
Global InventoryData__sinit% = 0
Global InventoryData__sv_INVENTORY% = 0
Function InventoryData__sget_INVENTORY%()
    InventoryData__clinit()
    Return InventoryData__sv_INVENTORY
    Return 0
End Function
Function InventoryData__sset_INVENTORY%(v%)
    InventoryData__clinit()
    InventoryData__sv_INVENTORY = v
    Return v
    Return 0
End Function
Function InventoryData__clinit%()
    If (InventoryData__sinit <> 0) Then
        Return 0
    EndIf
    InventoryData__sinit = 1
    Object__clinit()
    InventoryData__sv_INVENTORY = jr_str(jls_23c6d3d8dee11d72)
    Return 0
    Return 0
End Function
Function InventoryData__initFields%(this%)
    Return 0
    Return 0
End Function
Function InventoryData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InventoryData__initFields(this)
    Return 0
End Function
Function InventoryData__new_0%()
    Local this%
    InventoryData__clinit()
    this = jnew(jcid_InventoryData, jsize_InventoryData)
    InventoryData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_23c6d3d8dee11d72 "INVENTORY"

