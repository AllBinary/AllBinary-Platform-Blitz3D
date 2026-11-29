; jpackage org.allbinary.business.user.commerce.inventory.item
; jclass ItemInfo extends Object
; jfield ItemInfo type view data creationDate lastModified
Global ItemInfo__sinit% = 0
Function ItemInfo__clinit%()
    If (ItemInfo__sinit <> 0) Then
        Return 0
    EndIf
    ItemInfo__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ItemInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function ItemInfo__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ItemInfo__initFields(this)
    Return 0
    Return 0
End Function
Function ItemInfo__new_0%()
    Local this%
    ItemInfo__clinit()
    this = jnew(jcid_ItemInfo, jsize_ItemInfo)
    ItemInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

