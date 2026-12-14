; jpackage org.allbinary.logic.io
; jclass AbFileInputStream extends FileInputStream
Global AbFileInputStream__sinit% = 0
Function AbFileInputStream__clinit%()
    If (AbFileInputStream__sinit <> 0) Then
        Return 0
    EndIf
    AbFileInputStream__sinit = 1
    FileInputStream__clinit()
    Return 0
    Return 0
End Function
Function AbFileInputStream__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbFileInputStream__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    FileInputStream__init_1(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbFileInputStream__initFields(this)
    Return 0
    Return 0
End Function
Function AbFileInputStream__new_1%(p_name%)
    Local this%
    AbFileInputStream__clinit()
    this = jnew(jcid_AbFileInputStream, jsize_AbFileInputStream)
    AbFileInputStream__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbFileInputStream__s_createFromAbFile_1__pO%(p_file%)
    Local l_file%
    AbFileInputStream__clinit()
    l_file = p_file
    Return AbFileInputStream__new_1(jm_getPath_0(AbFileNativeUtil__s_get_1__hO__xAbFile(l_file)))
    Return 0
    Return 0
End Function
Function AbFileInputStream__s_createFromFile_1__pO%(p_file%)
    Local l_file%
    AbFileInputStream__clinit()
    l_file = p_file
    Return AbFileInputStream__new_1(jm_getPath_0(l_file))
    Return 0
    Return 0
End Function

