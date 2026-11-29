; jpackage org.allbinary.business.user.commerce.inventory.item.special
; jclass SpecialItemData extends Object
Global SpecialItemData__sinit% = 0
Global SpecialItemData__sv_START_TIME% = 0
Function SpecialItemData__sget_START_TIME%()
    SpecialItemData__clinit()
    Return SpecialItemData__sv_START_TIME
    Return 0
End Function
Function SpecialItemData__sset_START_TIME%(v%)
    SpecialItemData__clinit()
    SpecialItemData__sv_START_TIME = v
    Return v
    Return 0
End Function
Global SpecialItemData__sv_END_TIME% = 0
Function SpecialItemData__sget_END_TIME%()
    SpecialItemData__clinit()
    Return SpecialItemData__sv_END_TIME
    Return 0
End Function
Function SpecialItemData__sset_END_TIME%(v%)
    SpecialItemData__clinit()
    SpecialItemData__sv_END_TIME = v
    Return v
    Return 0
End Function
Function SpecialItemData__clinit%()
    If (SpecialItemData__sinit <> 0) Then
        Return 0
    EndIf
    SpecialItemData__sinit = 1
    Object__clinit()
    SpecialItemData__sv_START_TIME = jr_str(jls_5bb67b6bef4dc664)
    SpecialItemData__sv_END_TIME = jr_str(jls_098efd558a2ae123)
    Return 0
    Return 0
End Function
Function SpecialItemData__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialItemData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SpecialItemData__initFields(this)
    Return 0
End Function
Function SpecialItemData__new_0%()
    Local this%
    SpecialItemData__clinit()
    this = jnew(jcid_SpecialItemData, jsize_SpecialItemData)
    SpecialItemData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_098efd558a2ae123 "SPECIALITEM_END_TIME"
; jstr jls_5bb67b6bef4dc664 "SPECIALITEM_START_TIME"

