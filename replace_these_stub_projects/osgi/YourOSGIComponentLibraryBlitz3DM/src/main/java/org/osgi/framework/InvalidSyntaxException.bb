; jpackage org.osgi.framework
; jclass InvalidSyntaxException extends Exception
Global InvalidSyntaxException__sinit% = 0
Function InvalidSyntaxException__clinit%()
    If (InvalidSyntaxException__sinit <> 0) Then
        Return 0
    EndIf
    InvalidSyntaxException__sinit = 1
    Exception__clinit()
    Return 0
    Return 0
End Function
Function InvalidSyntaxException__initFields%(this%)
    Return 0
    Return 0
End Function
Function InvalidSyntaxException__init_0%(this%)
    Exception__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InvalidSyntaxException__initFields(this)
    Return 0
End Function
Function InvalidSyntaxException__new_0%()
    Local this%
    InvalidSyntaxException__clinit()
    this = jnew(jcid_InvalidSyntaxException, jsize_InvalidSyntaxException)
    InvalidSyntaxException__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

