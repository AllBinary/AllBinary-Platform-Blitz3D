; jpackage org.allbinary.logic.io.file
; jclass FileFactory extends Object
; jfield FileFactory context
Global FileFactory__sinit% = 0
Global FileFactory__sv_SINGLETON% = 0
Function FileFactory__sget_SINGLETON%()
    FileFactory__clinit()
    Return FileFactory__sv_SINGLETON
    Return 0
End Function
Function FileFactory__sset_SINGLETON%(v%)
    FileFactory__clinit()
    FileFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function FileFactory__clinit%()
    If (FileFactory__sinit <> 0) Then
        Return 0
    EndIf
    FileFactory__sinit = 1
    Object__clinit()
    FileFactory__sv_SINGLETON = FileFactory__new_1(jm_getContext_0(ResourceUtil__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function FileFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function FileFactory__init_1%(this%, p_context%)
    Local l_context%
    l_context = p_context
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileFactory__initFields(this)
    FileFactory__uset_context(this, l_context)
    Return 0
    Return 0
End Function
Function FileFactory__new_1%(p_context%)
    Local this%
    FileFactory__clinit()
    this = jnew(jcid_FileFactory, jsize_FileFactory)
    FileFactory__init_1(this, p_context)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileFactory__s_getInstance_0%()
    FileFactory__clinit()
    Return FileFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function FileFactory__m_isFile_1__pS%(this%, p_path%)
    Local l_path%, jt_0%, l_e%
    l_path = p_path
    Repeat
        jm_openFileInput_1__hS(FileFactory__uget_context(this), l_path)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return 1
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_FileNotFoundException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileFactory__m_getContext_0%(this%)
    Return FileFactory__uget_context(this)
    Return 0
    Return 0
End Function
Function FileFactory__m_getFile_1__pS%(this%, p_filePath%)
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
    Return AbFile__s_createAbFileWithChild_2__hOS(l_file, l_childFilePath)
    Return 0
    Return 0
End Function

