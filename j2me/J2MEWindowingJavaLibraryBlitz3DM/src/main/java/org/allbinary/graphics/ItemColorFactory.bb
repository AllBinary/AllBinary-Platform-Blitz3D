; jpackage org.allbinary.graphics
; jclass ItemColorFactory extends Object
; jfield ItemColorFactory INVERT_PAINT PAINT TEXT_FIELD_NO_FOCUS
Global ItemColorFactory__sinit% = 0
Global ItemColorFactory__sv_instance% = 0
Function ItemColorFactory__sget_instance%()
    ItemColorFactory__clinit()
    Return ItemColorFactory__sv_instance
    Return 0
End Function
Function ItemColorFactory__sset_instance%(v%)
    ItemColorFactory__clinit()
    ItemColorFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ItemColorFactory__clinit%()
    If (ItemColorFactory__sinit <> 0) Then
        Return 0
    EndIf
    ItemColorFactory__sinit = 1
    Object__clinit()
    ItemColorFactory__sv_instance = ItemColorFactory__new_0()
    Return 0
    Return 0
End Function
Function ItemColorFactory__initFields%(this%)
    ItemColorFactory__uset_INVERT_PAINT(this, $FF000000)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ItemColorFactory__uset_PAINT(this, $FFE07718)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ItemColorFactory__uset_TEXT_FIELD_NO_FOCUS(this, 8355711)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ItemColorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ItemColorFactory__initFields(this)
    Return 0
End Function
Function ItemColorFactory__new_0%()
    Local this%
    ItemColorFactory__clinit()
    this = jnew(jcid_ItemColorFactory, jsize_ItemColorFactory)
    ItemColorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ItemColorFactory__s_getInstance_0%()
    ItemColorFactory__clinit()
    Return ItemColorFactory__sget_instance()
    Return 0
    Return 0
End Function

