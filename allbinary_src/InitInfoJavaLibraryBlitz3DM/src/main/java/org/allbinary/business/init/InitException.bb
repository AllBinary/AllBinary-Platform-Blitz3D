; jpackage org.allbinary.business.init
; jclass InitException extends Exception
Global InitException__sinit% = 0
Function InitException__clinit%()
    If (InitException__sinit <> 0) Then
        Return 0
    EndIf
    InitException__sinit = 1
    Exception__clinit()
    Return 0
    Return 0
End Function
Function InitException__initFields%(this%)
    Return 0
    Return 0
End Function
Function InitException__init_0%(this%)
    Exception__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitException__initFields(this)
    Return 0
    Return 0
End Function
Function InitException__new_0%()
    Local this%
    InitException__clinit()
    this = jnew(jcid_InitException, jsize_InitException)
    InitException__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InitException__init_1%(this%, p_msg%)
    Local l_msg%
    l_msg = p_msg
    Exception__init_1(this, l_msg)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitException__initFields(this)
    Return 0
    Return 0
End Function
Function InitException__new_1%(p_msg%)
    Local this%
    InitException__clinit()
    this = jnew(jcid_InitException, jsize_InitException)
    InitException__init_1(this, p_msg)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

