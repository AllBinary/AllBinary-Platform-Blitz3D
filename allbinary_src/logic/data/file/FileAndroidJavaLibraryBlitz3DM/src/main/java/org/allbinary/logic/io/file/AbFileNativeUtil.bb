; jpackage org.allbinary.logic.io.file
; jclass AbFileNativeUtil extends Object
Global AbFileNativeUtil__sinit% = 0
Function AbFileNativeUtil__clinit%()
    If (AbFileNativeUtil__sinit <> 0) Then
        Return 0
    EndIf
    AbFileNativeUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AbFileNativeUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbFileNativeUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AbFileNativeUtil__initFields(this)
    Return 0
End Function
Function AbFileNativeUtil__new_0%()
    Local this%
    AbFileNativeUtil__clinit()
    this = jnew(jcid_AbFileNativeUtil, jsize_AbFileNativeUtil)
    AbFileNativeUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbFileNativeUtil__s_get_1__pO%(p_file%)
    Local l_file%
    AbFileNativeUtil__clinit()
    l_file = p_file
    Return jm_getFile_0(l_file)
    Return 0
    Return 0
End Function

