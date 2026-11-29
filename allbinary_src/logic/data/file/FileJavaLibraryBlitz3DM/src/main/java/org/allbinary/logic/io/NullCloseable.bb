; jpackage org.allbinary.logic.io
; jclass NullCloseable extends Object implements Closeable
Global NullCloseable__sinit% = 0
Global NullCloseable__sv_NULL_CLOSEABLE% = 0
Function NullCloseable__sget_NULL_CLOSEABLE%()
    NullCloseable__clinit()
    Return NullCloseable__sv_NULL_CLOSEABLE
    Return 0
End Function
Function NullCloseable__sset_NULL_CLOSEABLE%(v%)
    NullCloseable__clinit()
    NullCloseable__sv_NULL_CLOSEABLE = v
    Return v
    Return 0
End Function
Function NullCloseable__clinit%()
    If (NullCloseable__sinit <> 0) Then
        Return 0
    EndIf
    NullCloseable__sinit = 1
    Object__clinit()
    NullCloseable__sv_NULL_CLOSEABLE = NullCloseable__new_0()
    Return 0
    Return 0
End Function
Function NullCloseable__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullCloseable__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullCloseable__initFields(this)
    Return 0
End Function
Function NullCloseable__new_0%()
    Local this%
    NullCloseable__clinit()
    this = jnew(jcid_NullCloseable, jsize_NullCloseable)
    NullCloseable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullCloseable__m_close_0%(this%)
    Return 0
    Return 0
End Function

