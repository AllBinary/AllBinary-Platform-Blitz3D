; jpackage org.allbinary.logic.io
; jclass FileStreamFactory extends Object
Global FileStreamFactory__sinit% = 0
Global FileStreamFactory__sv_SINGLETON% = 0
Function FileStreamFactory__sget_SINGLETON%()
    FileStreamFactory__clinit()
    Return FileStreamFactory__sv_SINGLETON
    Return 0
End Function
Function FileStreamFactory__sset_SINGLETON%(v%)
    FileStreamFactory__clinit()
    FileStreamFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function FileStreamFactory__clinit%()
    If (FileStreamFactory__sinit <> 0) Then
        Return 0
    EndIf
    FileStreamFactory__sinit = 1
    Object__clinit()
    FileStreamFactory__sv_SINGLETON = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function FileStreamFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function FileStreamFactory__s_getInstance_0%()
    FileStreamFactory__clinit()
    If (FileStreamFactory__sget_SINGLETON() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        FileStreamFactory__sset_SINGLETON(FileStreamFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return FileStreamFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function FileStreamFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileStreamFactory__initFields(this)
    Return 0
    Return 0
End Function
Function FileStreamFactory__new_0%()
    Local this%
    FileStreamFactory__clinit()
    this = jnew(jcid_FileStreamFactory, jsize_FileStreamFactory)
    FileStreamFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileStreamFactory__m_getFileInputStreamInstance_2__pSS%(this%, p_path%, p_fileName%)
    Local l_path%, l_fileName%, l_FILEABPATH%, l_file%
    l_path = p_path
    l_fileName = p_fileName
    l_FILEABPATH = AbPath__new_2(l_path, l_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_file = AbFile__s_createAbFileFromAbPath_1__hO__xAbPath(l_FILEABPATH)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AbFileInputStream__s_createFromAbFile_1__hO__xAbFile(l_file)
    Return 0
    Return 0
End Function
Function FileStreamFactory__m_getFileOutputStreamInstance_2__pSS%(this%, p_path%, p_fileName%)
    Local l_path%, l_fileName%, l_FILEABPATH%, l_file%
    l_path = p_path
    l_fileName = p_fileName
    l_FILEABPATH = AbPath__new_2(l_path, l_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_file = AbFile__s_createAbFileFromAbPath_1__hO__xAbPath(l_FILEABPATH)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_exists_0(l_file) <> 0) Then
        jm_delete_0(l_file)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_createNewFile_0(l_file)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return AbFileOutputStream__s_createFromAbFile_1__hO__xAbFile(l_file)
    Return 0
    Return 0
End Function
Function FileStreamFactory__m_delete_2__pSS%(this%, p_path%, p_fileName%)
    Local l_path%, l_fileName%, l_FILEABPATH%, l_file%
    l_path = p_path
    l_fileName = p_fileName
    l_FILEABPATH = AbPath__new_2(l_path, l_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_file = AbFile__s_createAbFileFromAbPath_1__hO__xAbPath(l_FILEABPATH)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_0(l_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

