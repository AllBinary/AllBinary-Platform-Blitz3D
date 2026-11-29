; jpackage org.allbinary.business.user.commerce.inventory.item.custom
; jclass CustomItemData extends Object
Global CustomItemData__sinit% = 0
Global CustomItemData__sv_PACKAGE% = 0
Function CustomItemData__sget_PACKAGE%()
    CustomItemData__clinit()
    Return CustomItemData__sv_PACKAGE
    Return 0
End Function
Function CustomItemData__sset_PACKAGE%(v%)
    CustomItemData__clinit()
    CustomItemData__sv_PACKAGE = v
    Return v
    Return 0
End Function
Function CustomItemData__clinit%()
    If (CustomItemData__sinit <> 0) Then
        Return 0
    EndIf
    CustomItemData__sinit = 1
    Object__clinit()
    CustomItemData__sv_PACKAGE = jr_str(jls_c95675438d0cd27f)
    Return 0
    Return 0
End Function
Function CustomItemData__initFields%(this%)
    Return 0
    Return 0
End Function
Function CustomItemData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CustomItemData__initFields(this)
    Return 0
End Function
Function CustomItemData__new_0%()
    Local this%
    CustomItemData__clinit()
    this = jnew(jcid_CustomItemData, jsize_CustomItemData)
    CustomItemData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_c95675438d0cd27f "CUSTOMITEM_PACKAGE"

