; jpackage org.allbinary.logic
; jclass NullUtil extends Object
; jfield NullUtil NULL_OBJECT NULL_CLASS NULL_OBJECT_ARRAY NULL_CHAR_ARRAY NULL_BYTE_ARRAY NULL_SHORT_ARRAY_ARRAY NULL_INT_ARRAY NULL_INT_ARRAY_ARRAY NULL_INT_ARRAY_ARRAY_ARRAY NULL_FLOAT_ARRAY
Global NullUtil__sinit% = 0
Global NullUtil__sv_instance% = 0
Function NullUtil__sget_instance%()
    NullUtil__clinit()
    Return NullUtil__sv_instance
    Return 0
End Function
Function NullUtil__sset_instance%(v%)
    NullUtil__clinit()
    NullUtil__sv_instance = v
    Return v
    Return 0
End Function
Function NullUtil__clinit%()
    If (NullUtil__sinit <> 0) Then
        Return 0
    EndIf
    NullUtil__sinit = 1
    Object__clinit()
    NullUtil__sv_instance = NullUtil__new_0()
    Return 0
    Return 0
End Function
Function NullUtil__initFields%(this%)
    NullUtil__uset_NULL_OBJECT(this, Object__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullUtil__uset_NULL_CLASS(this, jr_classOfObject(NullUtil__uget_NULL_OBJECT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullUtil__uset_NULL_OBJECT_ARRAY(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullUtil__uset_NULL_CHAR_ARRAY(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullUtil__uset_NULL_BYTE_ARRAY(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullUtil__uset_NULL_SHORT_ARRAY_ARRAY(this, jr_newArray2(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullUtil__uset_NULL_INT_ARRAY(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullUtil__uset_NULL_INT_ARRAY_ARRAY(this, jr_newArray2(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullUtil__uset_NULL_INT_ARRAY_ARRAY_ARRAY(this, jr_newArray3(0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullUtil__uset_NULL_FLOAT_ARRAY(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullUtil__initFields(this)
    Return 0
End Function
Function NullUtil__new_0%()
    Local this%
    NullUtil__clinit()
    this = jnew(jcid_NullUtil, jsize_NullUtil)
    NullUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullUtil__s_getInstance_0%()
    NullUtil__clinit()
    Return NullUtil__sget_instance()
    Return 0
    Return 0
End Function

