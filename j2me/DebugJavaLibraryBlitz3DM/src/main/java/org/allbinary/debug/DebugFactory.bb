; jpackage org.allbinary.debug
; jclass DebugFactory extends Object
Global DebugFactory__sinit% = 0
Function DebugFactory__clinit%()
    If (DebugFactory__sinit <> 0) Then
        Return 0
    EndIf
    DebugFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DebugFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function DebugFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DebugFactory__initFields(this)
    Return 0
End Function
Function DebugFactory__new_0%()
    Local this%
    DebugFactory__clinit()
    this = jnew(jcid_DebugFactory, jsize_DebugFactory)
    DebugFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DebugFactory__s_getInstance_0%()
    DebugFactory__clinit()
    Return NoDebug__s_getInstance_0()
    Return 0
    Return 0
End Function

