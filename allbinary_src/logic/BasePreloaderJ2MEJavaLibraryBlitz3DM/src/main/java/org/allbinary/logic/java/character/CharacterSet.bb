; jpackage org.allbinary.logic.java.character
; jclass CharacterSet extends Object
Global CharacterSet__sinit% = 0
Function CharacterSet__clinit%()
    If (CharacterSet__sinit <> 0) Then
        Return 0
    EndIf
    CharacterSet__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CharacterSet__initFields%(this%)
    Return 0
    Return 0
End Function
Function CharacterSet__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CharacterSet__initFields(this)
    Return 0
    Return 0
End Function
Function CharacterSet__new_0%()
    Local this%
    CharacterSet__clinit()
    this = jnew(jcid_CharacterSet, jsize_CharacterSet)
    CharacterSet__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CharacterSet__m_toString_0%(this%)
    Return jr_str(jls_5706431e863ca0ba)
    Return 0
    Return 0
End Function
; jstr jls_5706431e863ca0ba "Default Character Set: Empty Implementation"

