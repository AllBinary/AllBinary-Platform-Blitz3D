; jpackage org.eclipse.swt.graphics
; jclass Resource extends Object
Global Resource__sinit% = 0
Function Resource__clinit%()
    If (Resource__sinit <> 0) Then
        Return 0
    EndIf
    Resource__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Resource__initFields%(this%)
    Return 0
    Return 0
End Function
Function Resource__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Resource__initFields(this)
    Return 0
End Function
Function Resource__new_0%()
    Local this%
    Resource__clinit()
    this = jnew(jcid_Resource, jsize_Resource)
    Resource__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Resource__m_dispose_0%(this%)
    Return 0
    Return 0
End Function
Function Resource__m_isDisposed_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

