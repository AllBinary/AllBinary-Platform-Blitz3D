; jpackage org.allbinary.logic.io
; jclass AbFileLocalInputStream extends AbFileInputStream
Global AbFileLocalInputStream__sinit% = 0
Function AbFileLocalInputStream__clinit%()
    If (AbFileLocalInputStream__sinit <> 0) Then
        Return 0
    EndIf
    AbFileLocalInputStream__sinit = 1
    AbFileInputStream__clinit()
    Return 0
    Return 0
End Function
Function AbFileLocalInputStream__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbFileLocalInputStream__init_1%(this%, p_file%)
    Local l_file%
    l_file = p_file
    AbFileInputStream__init_1(this, jm_getPath_0(AbFileNativeUtil__s_get_1__hO__xAbFile(l_file)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbFileLocalInputStream__initFields(this)
    Return 0
    Return 0
End Function
Function AbFileLocalInputStream__new_1%(p_file%)
    Local this%
    AbFileLocalInputStream__clinit()
    this = jnew(jcid_AbFileLocalInputStream, jsize_AbFileLocalInputStream)
    AbFileLocalInputStream__init_1(this, p_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

