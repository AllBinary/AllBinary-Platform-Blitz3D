; jpackage org.allbinary.logic.communication.log
; jclass ExceptionFactory extends Object
Global ExceptionFactory__sinit% = 0
Function ExceptionFactory__clinit%()
    If (ExceptionFactory__sinit <> 0) Then
        Return 0
    EndIf
    ExceptionFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ExceptionFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ExceptionFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ExceptionFactory__initFields(this)
    Return 0
End Function
Function ExceptionFactory__new_0%()
    Local this%
    ExceptionFactory__clinit()
    this = jnew(jcid_ExceptionFactory, jsize_ExceptionFactory)
    ExceptionFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ExceptionFactory__s_createThrowable_1__pS%(p_message%)
    Local l_message%
    ExceptionFactory__clinit()
    l_message = p_message
    Return Throwable__new_1(l_message)
    Return 0
    Return 0
End Function

