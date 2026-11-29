; jpackage org.allbinary.logic.java.character
; jclass CharArrayFactory extends Object
; jfield CharArrayFactory zeroCharArray
Global CharArrayFactory__sinit% = 0
Global CharArrayFactory__sv_instance% = 0
Function CharArrayFactory__sget_instance%()
    CharArrayFactory__clinit()
    Return CharArrayFactory__sv_instance
    Return 0
End Function
Function CharArrayFactory__sset_instance%(v%)
    CharArrayFactory__clinit()
    CharArrayFactory__sv_instance = v
    Return v
    Return 0
End Function
Function CharArrayFactory__clinit%()
    If (CharArrayFactory__sinit <> 0) Then
        Return 0
    EndIf
    CharArrayFactory__sinit = 1
    Object__clinit()
    CharArrayFactory__sv_instance = CharArrayFactory__new_0()
    Return 0
    Return 0
End Function
Function CharArrayFactory__initFields%(this%)
    CharArrayFactory__uset_zeroCharArray(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CharArrayFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CharArrayFactory__initFields(this)
    Return 0
End Function
Function CharArrayFactory__new_0%()
    Local this%
    CharArrayFactory__clinit()
    this = jnew(jcid_CharArrayFactory, jsize_CharArrayFactory)
    CharArrayFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CharArrayFactory__s_getInstance_0%()
    CharArrayFactory__clinit()
    Return CharArrayFactory__sget_instance()
    Return 0
    Return 0
End Function
Function CharArrayFactory__m_getZeroCharArray_0%(this%)
    Return CharArrayFactory__uget_zeroCharArray(this)
    Return 0
    Return 0
End Function

