; jpackage org.allbinary.logic.io.file
; jclass FileFactory extends Object
Global FileFactory__sinit% = 0
Global FileFactory__sv_instance% = 0
Function FileFactory__sget_instance%()
    FileFactory__clinit()
    Return FileFactory__sv_instance
    Return 0
End Function
Function FileFactory__sset_instance%(v%)
    FileFactory__clinit()
    FileFactory__sv_instance = v
    Return v
    Return 0
End Function
Function FileFactory__clinit%()
    If (FileFactory__sinit <> 0) Then
        Return 0
    EndIf
    FileFactory__sinit = 1
    Object__clinit()
    FileFactory__sv_instance = FileFactory__new_0()
    Return 0
    Return 0
End Function
Function FileFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function FileFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return FileFactory__initFields(this)
    Return 0
End Function
Function FileFactory__new_0%()
    Local this%
    FileFactory__clinit()
    this = jnew(jcid_FileFactory, jsize_FileFactory)
    FileFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileFactory__s_getInstance_0%()
    FileFactory__clinit()
    Return FileFactory__sget_instance()
    Return 0
    Return 0
End Function
Function FileFactory__m_getInstance_1__pS%(this%, p_filePath%)
    Local l_filePath%
    l_filePath = p_filePath
    Return AbFile__s_createAbFileFromRawPath_1__hS(l_filePath)
    Return 0
    Return 0
End Function
Function FileFactory__m_getInstance_2__pOS%(this%, p_file%, p_childFilePath%)
    Local l_file%, l_childFilePath%
    l_file = p_file
    l_childFilePath = p_childFilePath
    Return AbFile__s_createAbFileWithChild_2__hOS__xAbFile_String(l_file, l_childFilePath)
    Return 0
    Return 0
End Function
Function FileFactory__m_isFile_1__pS%(this%, p_path%)
    Local l_path%, l_file%
    l_path = p_path
    l_file = AbFile__s_createAbFile_1__hS(l_path)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_exists_0(l_file) <> 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function

