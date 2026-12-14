; jpackage org.allbinary.logic.io.file
; jclass AbFileSystem extends Object
; jfield AbFileSystem logUtil commonStrings
Global AbFileSystem__sinit% = 0
Global AbFileSystem__sv_instance% = 0
Function AbFileSystem__sget_instance%()
    AbFileSystem__clinit()
    Return AbFileSystem__sv_instance
    Return 0
End Function
Function AbFileSystem__sset_instance%(v%)
    AbFileSystem__clinit()
    AbFileSystem__sv_instance = v
    Return v
    Return 0
End Function
Function AbFileSystem__clinit%()
    If (AbFileSystem__sinit <> 0) Then
        Return 0
    EndIf
    AbFileSystem__sinit = 1
    Object__clinit()
    AbFileSystem__sv_instance = AbFileSystem__new_0()
    Return 0
    Return 0
End Function
Function AbFileSystem__initFields%(this%)
    AbFileSystem__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbFileSystem__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFileSystem__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AbFileSystem__initFields(this)
    Return 0
End Function
Function AbFileSystem__new_0%()
    Local this%
    AbFileSystem__clinit()
    this = jnew(jcid_AbFileSystem, jsize_AbFileSystem)
    AbFileSystem__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbFileSystem__s_getInstance_0%()
    AbFileSystem__clinit()
    Return AbFileSystem__sget_instance()
    Return 0
    Return 0
End Function
Function AbFileSystem__m_isDirectoryOrFile_1__pS%(this%, p_path%)
    Local l_path%, l_file%, jt_0%
    l_path = p_path
    l_file = File__new_1(l_path)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isDirectory_0(l_file) <> 0)
    If Not jt_0 Then
        jt_0 = (jm_isFile_0(l_file) <> 0)
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function
Function AbFileSystem__m_isDirectory_1__pS%(this%, p_path%)
    Local l_path%
    l_path = p_path
    Return jm_isDirectory_0(File__new_1(l_path))
    Return 0
    Return 0
End Function
Function AbFileSystem__m_getFilesAsStringArrayForPath_1__pS%(this%, p_currentDirPath%)
    Local l_currentDirPath%, l_file%
    l_currentDirPath = p_currentDirPath
    l_file = File__new_1(l_currentDirPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_exists_0(l_file) <> 0) Then
        Return jm_list_0(l_file)
    Else
        Return jm_getArrayInstance_0(StringUtil__s_getInstance_0())
    EndIf
    Return 0
    Return 0
End Function
Function AbFileSystem__m_readAsString_1__pS%(this%, p_fileName%)
    Local l_fileName%, l_bytes%
    l_fileName = p_fileName
    l_bytes = jr_newArray(1000000)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_readAsString_2__hSA(this, l_fileName, l_bytes)
    Return 0
    Return 0
End Function
Function AbFileSystem__m_readAsString_2__pSA%(this%, p_fileName%, p_bytes%)
    Local l_fileName%, l_bytes%, l_closeable%, l_idFile%, l_size%, jt_0%, l_e%, jsave_N70581%
    l_fileName = p_fileName
    l_bytes = p_bytes
    l_closeable = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_idFile = FileInputStream__new_1(l_fileName)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_closeable = l_idFile
        l_size = jm_read_1__hA(l_idFile, l_bytes)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_size > 0) Then
            Return jr_newString3(l_bytes, 0, l_size)
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(AbFileSystem__uget_logUtil(this), jgetf_EXCEPTION(AbFileSystem__uget_commonStrings(this)), this, jr_str(jls_e5095b54aadbb8ed), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jsave_N70581 = jexc
    jexc = 0
    jm_close_1__hO__xAny(this, l_closeable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N70581
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function AbFileSystem__m_close_1__pO%(this%, p_closeable%)
    Local l_closeable%, l_inputStream%, jt_0%, l_e%
    l_closeable = p_closeable
    Repeat
        If (l_closeable <> 0) Then
            l_inputStream = (l_closeable)
            jm_close_0(l_inputStream)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return 1
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(AbFileSystem__uget_logUtil(this), jgetf_EXCEPTION(AbFileSystem__uget_commonStrings(this)), this, jgetf_CLOSE(AbFileSystem__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFileSystem__s_main_1__pA%(p_args%)
    Local l_args%, l_isDirectory%
    AbFileSystem__clinit()
    l_args = p_args
    l_isDirectory = jm_isDirectory_1__hS(AbFileSystem__s_getInstance_0(), jr_str(jls_8d6095a666c371a0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_println(jr_concat(jr_str(jls_4d542a2f3c058823), jr_strOfBool(l_isDirectory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_4d542a2f3c058823 "isDirectory: "
; jstr jls_8d6095a666c371a0 "c:"
; jstr jls_e5095b54aadbb8ed "readAsString"

