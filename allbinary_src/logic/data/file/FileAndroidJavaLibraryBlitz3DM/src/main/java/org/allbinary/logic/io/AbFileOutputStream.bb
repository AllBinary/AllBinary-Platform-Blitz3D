; jpackage org.allbinary.logic.io
; jclass AbFileOutputStream extends OutputStream
; jfield AbFileOutputStream fileOutputStream
Global AbFileOutputStream__sinit% = 0
Function AbFileOutputStream__clinit%()
    If (AbFileOutputStream__sinit <> 0) Then
        Return 0
    EndIf
    AbFileOutputStream__sinit = 1
    OutputStream__clinit()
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
    Return AbFileOutputStream__new_1(FileOutputStream__new_1(AbFileNativeUtil__s_get_1__hO(l_file)))
    Return 0
    Return 0
End Function
Function AbFileOutputStream__s_createFromAbFileAppend_2__pOZ%(p_file%, p_append%)
    Local l_file%, l_append%
    AbFileOutputStream__clinit()
    l_file = p_file
    l_append = p_append
    Return AbFileOutputStream__new_1(FileOutputStream__new_1(jm_getPath_0(l_file)))
    Return 0
    Return 0
End Function
Function AbFileOutputStream__s_createFromFilePath_1__pS%(p_name%)
    Local l_name%
    AbFileOutputStream__clinit()
    l_name = p_name
    Return AbFileOutputStream__new_1(FileOutputStream__new_1(l_name))
    Return 0
    Return 0
End Function
Function AbFileOutputStream__s_createFromFilePathAppend_2__pSZ%(p_name%, p_append%)
    Local l_name%, l_append%
    AbFileOutputStream__clinit()
    l_name = p_name
    l_append = p_append
    Return AbFileOutputStream__new_1(FileOutputStream__new_1(l_name))
    Return 0
    Return 0
End Function
Function AbFileOutputStream__init_1%(this%, p_fileOutputStream%)
    Local l_fileOutputStream%
    l_fileOutputStream = p_fileOutputStream
    OutputStream__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbFileOutputStream__initFields(this)
    AbFileOutputStream__uset_fileOutputStream(this, l_fileOutputStream)
    Return 0
    Return 0
End Function
Function AbFileOutputStream__new_1%(p_fileOutputStream%)
    Local this%
    AbFileOutputStream__clinit()
    this = jnew(jcid_AbFileOutputStream, jsize_AbFileOutputStream)
    AbFileOutputStream__init_1(this, p_fileOutputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbFileOutputStream__m_close_0%(this%)
    jm_close_0(AbFileOutputStream__uget_fileOutputStream(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFileOutputStream__m_getChannel_0%(this%)
    Return jm_getChannel_0(AbFileOutputStream__uget_fileOutputStream(this))
    Return 0
    Return 0
End Function
Function AbFileOutputStream__m_write_1__pA%(this%, p_buffer%)
    Local l_buffer%
    l_buffer = p_buffer
    jm_write_1__hA(AbFileOutputStream__uget_fileOutputStream(this), l_buffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFileOutputStream__m_write_3__pAII%(this%, p_buffer%, p_offset%, p_count%)
    Local l_buffer%, l_offset%, l_count%
    l_buffer = p_buffer
    l_offset = p_offset
    l_count = p_count
    jm_write_3__hAII(AbFileOutputStream__uget_fileOutputStream(this), l_buffer, l_offset, l_count)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFileOutputStream__m_write_1__pI%(this%, p_b%)
    Local l_b%
    l_b = p_b
    jm_write_1__hI(AbFileOutputStream__uget_fileOutputStream(this), l_b)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

