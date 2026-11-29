; jpackage org.allbinary.graphics.form
; jclass CustomDisplayable extends Object
Global CustomDisplayable__sinit% = 0
Function CustomDisplayable__clinit%()
    If (CustomDisplayable__sinit <> 0) Then
        Return 0
    EndIf
    CustomDisplayable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CustomDisplayable__initFields%(this%)
    Return 0
    Return 0
End Function
Function CustomDisplayable__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CustomDisplayable__initFields(this)
    Return 0
End Function
Function CustomDisplayable__new_0%()
    Local this%
    CustomDisplayable__clinit()
    this = jnew(jcid_CustomDisplayable, jsize_CustomDisplayable)
    CustomDisplayable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomDisplayable__m_setTitle_1__pS%(this%, p_title%)
    Local l_title%
    l_title = p_title
    Return 0
    Return 0
End Function

