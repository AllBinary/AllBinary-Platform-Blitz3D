; jpackage org.allbinary.graphics.form.item
; jclass CustomItemUtil extends Object
; jfield CustomItemUtil CUSTOM_ITEM_ARRAY
Global CustomItemUtil__sinit% = 0
Global CustomItemUtil__sv_instance% = 0
Function CustomItemUtil__sget_instance%()
    CustomItemUtil__clinit()
    Return CustomItemUtil__sv_instance
    Return 0
End Function
Function CustomItemUtil__sset_instance%(v%)
    CustomItemUtil__clinit()
    CustomItemUtil__sv_instance = v
    Return v
    Return 0
End Function
Function CustomItemUtil__clinit%()
    If (CustomItemUtil__sinit <> 0) Then
        Return 0
    EndIf
    CustomItemUtil__sinit = 1
    Object__clinit()
    CustomItemUtil__sv_instance = CustomItemUtil__new_0()
    Return 0
    Return 0
End Function
Function CustomItemUtil__initFields%(this%)
    CustomItemUtil__uset_CUSTOM_ITEM_ARRAY(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomItemUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CustomItemUtil__initFields(this)
    Return 0
End Function
Function CustomItemUtil__new_0%()
    Local this%
    CustomItemUtil__clinit()
    this = jnew(jcid_CustomItemUtil, jsize_CustomItemUtil)
    CustomItemUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomItemUtil__s_getInstance_0%()
    CustomItemUtil__clinit()
    Return CustomItemUtil__sget_instance()
    Return 0
    Return 0
End Function

