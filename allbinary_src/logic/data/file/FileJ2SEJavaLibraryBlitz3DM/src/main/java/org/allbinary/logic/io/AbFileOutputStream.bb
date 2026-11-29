; jpackage org.allbinary.logic.io
; jclass AbFileOutputStream extends FileOutputStream
Global AbFileOutputStream__sinit% = 0
Function AbFileOutputStream__clinit%()
    If (AbFileOutputStream__sinit <> 0) Then
        Return 0
    EndIf
    AbFileOutputStream__sinit = 1
    FileOutputStream__clinit()
    Return 0
    Return 0
End Function
Function AbFileOutputStream__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbFileOutputStream__s_createFromAbFile_1__pO%(p_file%)
    Local l_file%
    AbFileOutputStream__clinit()
    l_file = p_file
    Return AbFileOutputStream__new_2(jm_getPath_0(l_file), 0)
    Return 0
    Return 0
End Function
Function AbFileOutputStream__s_createFromAbFileAppend_2__pOZ%(p_file%, p_append%)
    Local l_file%, l_append%
    AbFileOutputStream__clinit()
    l_file = p_file
    l_append = p_append
    Return AbFileOutputStream__new_2(jm_getPath_0(l_file), l_append)
    Return 0
    Return 0
End Function
Function AbFileOutputStream__s_createFromFilePath_1__pS%(p_name%)
    Local l_name%
    AbFileOutputStream__clinit()
    l_name = p_name
    Return AbFileOutputStream__new_2(l_name, 0)
    Return 0
    Return 0
End Function
Function AbFileOutputStream__s_createFromFilePathAppend_2__pSZ%(p_name%, p_append%)
    Local l_name%, l_append%
    AbFileOutputStream__clinit()
    l_name = p_name
    l_append = p_append
    Return AbFileOutputStream__new_2(l_name, l_append)
    Return 0
    Return 0
End Function
Function AbFileOutputStream__init_2%(this%, p_name%, p_append%)
    Local l_name%, l_append%
    l_name = p_name
    l_append = p_append
    FileOutputStream__init_2(this, l_name, l_append)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbFileOutputStream__initFields(this)
    Return 0
    Return 0
End Function
Function AbFileOutputStream__new_2%(p_name%, p_append%)
    Local this%
    AbFileOutputStream__clinit()
    this = jnew(jcid_AbFileOutputStream, jsize_AbFileOutputStream)
    AbFileOutputStream__init_2(this, p_name, p_append)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

