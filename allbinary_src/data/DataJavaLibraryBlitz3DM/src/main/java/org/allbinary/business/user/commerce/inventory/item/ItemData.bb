; jpackage org.allbinary.business.user.commerce.inventory.item
; jclass ItemData extends Object
Global ItemData__sinit% = 0
Global ItemData__sv_ITEM% = 0
Function ItemData__sget_ITEM%()
    ItemData__clinit()
    Return ItemData__sv_ITEM
    Return 0
End Function
Function ItemData__sset_ITEM%(v%)
    ItemData__clinit()
    ItemData__sv_ITEM = v
    Return v
    Return 0
End Function
Function ItemData__clinit%()
    If (ItemData__sinit <> 0) Then
        Return 0
    EndIf
    ItemData__sinit = 1
    Object__clinit()
    ItemData__sv_ITEM = jr_str(jls_2b911c015ed17a42)
    Return 0
    Return 0
End Function
Function ItemData__initFields%(this%)
    Return 0
    Return 0
End Function
Function ItemData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ItemData__initFields(this)
    Return 0
End Function
Function ItemData__new_0%()
    Local this%
    ItemData__clinit()
    this = jnew(jcid_ItemData, jsize_ItemData)
    ItemData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_2b911c015ed17a42 "ITEM"

