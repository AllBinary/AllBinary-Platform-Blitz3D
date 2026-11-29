; jpackage org.allbinary.logic.io.file
; jclass FilePathUtil extends Object
Global FilePathUtil__sinit% = 0
Function FilePathUtil__clinit%()
    If (FilePathUtil__sinit <> 0) Then
        Return 0
    EndIf
    FilePathUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function FilePathUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function FilePathUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FilePathUtil__initFields(this)
    Return 0
    Return 0
End Function
Function FilePathUtil__new_0%()
    Local this%
    FilePathUtil__clinit()
    this = jnew(jcid_FilePathUtil, jsize_FilePathUtil)
    FilePathUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FilePathUtil__s_adjust_1__pS%(p_path%)
    Local l_path%, l_abPathData%, l_stringValidationUtil%, l_filePathData%
    FilePathUtil__clinit()
    l_path = p_path
    l_abPathData = AbPathData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_filePathData = FilePathData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_path) <> 0) Then
        Return jgetf_PATH_START(l_filePathData)
    EndIf
    l_path = String__m_replaceChar_2(l_path, jgetf_SEPARATORCHAR(l_abPathData), jgetf_SEPARATORCHAR(l_filePathData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_path
    Return 0
    Return 0
End Function

