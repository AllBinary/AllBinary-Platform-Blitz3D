; jpackage org.allbinary.logic.io
; jclass FileStreamFactory extends Object
; jfield FileStreamFactory context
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
        FileStreamFactory__sset_SINGLETON(FileStreamFactory__new_1(jm_getContext_0(ResourceUtil__s_getInstance_0())))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return FileStreamFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function FileStreamFactory__init_1%(this%, p_context%)
    Local l_context%
    l_context = p_context
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileStreamFactory__initFields(this)
    FileStreamFactory__uset_context(this, l_context)
    Return 0
    Return 0
End Function
Function FileStreamFactory__new_1%(p_context%)
    Local this%
    FileStreamFactory__clinit()
    this = jnew(jcid_FileStreamFactory, jsize_FileStreamFactory)
    FileStreamFactory__init_1(this, p_context)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileStreamFactory__m_getFileInputStreamInstance_2__pSS%(this%, p_path%, p_fileName%)
    Local l_path%, l_fileName%
    l_path = p_path
    l_fileName = p_fileName
    Return AbFileInputStream__new_1(jm_openFileInput_1__hS(jm_getContext_0(this), l_fileName))
    Return 0
    Return 0
End Function
Function FileStreamFactory__m_getFileOutputStreamInstance_2__pSS%(this%, p_path%, p_fileName%)
    Local l_path%, l_fileName%, l_context%
    l_path = p_path
    l_fileName = p_fileName
    l_context = jm_getContext_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_deleteFile_1__hS(l_context, l_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AbFileOutputStream__new_1(jm_openFileOutput_2__hSI(l_context, l_fileName, 0))
    Return 0
    Return 0
End Function
Function FileStreamFactory__m_delete_2__pSS%(this%, p_path%, p_fileName%)
    Local l_path%, l_fileName%
    l_path = p_path
    l_fileName = p_fileName
    jm_deleteFile_1__hS(jm_getContext_0(this), l_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileStreamFactory__m_getContext_0%(this%)
    Return FileStreamFactory__uget_context(this)
    Return 0
    Return 0
End Function

