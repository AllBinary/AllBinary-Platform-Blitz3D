; jpackage org.allbinary.logic.io
; jclass BufferedWriterUtil extends Object
; jfield BufferedWriterUtil logUtil commonStrings commonLabels REMOVING_OLD
Global BufferedWriterUtil__sinit% = 0
Global BufferedWriterUtil__sv_instance% = 0
Function BufferedWriterUtil__sget_instance%()
    BufferedWriterUtil__clinit()
    Return BufferedWriterUtil__sv_instance
    Return 0
End Function
Function BufferedWriterUtil__sset_instance%(v%)
    BufferedWriterUtil__clinit()
    BufferedWriterUtil__sv_instance = v
    Return v
    Return 0
End Function
Function BufferedWriterUtil__clinit%()
    If (BufferedWriterUtil__sinit <> 0) Then
        Return 0
    EndIf
    BufferedWriterUtil__sinit = 1
    Object__clinit()
    BufferedWriterUtil__sv_instance = BufferedWriterUtil__new_0()
    Return 0
    Return 0
End Function
Function BufferedWriterUtil__initFields%(this%)
    BufferedWriterUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BufferedWriterUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BufferedWriterUtil__uset_commonLabels(this, CommonLabels__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BufferedWriterUtil__uset_REMOVING_OLD(this, jr_str(jls_1c709e2e68b49a08))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BufferedWriterUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BufferedWriterUtil__initFields(this)
    Return 0
End Function
Function BufferedWriterUtil__new_0%()
    Local this%
    BufferedWriterUtil__clinit()
    this = jnew(jcid_BufferedWriterUtil, jsize_BufferedWriterUtil)
    BufferedWriterUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BufferedWriterUtil__s_getInstance_0%()
    BufferedWriterUtil__clinit()
    Return BufferedWriterUtil__sget_instance()
    Return 0
    Return 0
End Function
Function BufferedWriterUtil__m_overwrite_2__pSS%(this%, p_path%, p_data%)
    Local l_path%, l_data%, l_abFile%, l_name%, l_abFileDirectory%, l_stringBuilder%, l_result%
    l_path = p_path
    l_data = p_data
    l_abFile = AbFile__s_createAbFile_1__hS(l_path)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_exists_0(l_abFile) <> 0) Then
        jm_putF_3__hSOS(BufferedWriterUtil__uget_logUtil(this), jr_concat(BufferedWriterUtil__uget_REMOVING_OLD(this), l_path), this, jgetf_CREATE(BufferedWriterUtil__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_delete_0(l_abFile)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_name = jm_removeNameFromPath_1__hS(AbPathData__s_getInstance_0(), l_path)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_abFileDirectory = AbFile__s_createAbFile_1__hS(l_name)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_exists_0(l_abFileDirectory) <> 0) Then
        Else
            l_stringBuilder = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(BufferedWriterUtil__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringBuilder, jgetf_CREATE(BufferedWriterUtil__uget_commonStrings(this))), jgetf_COLON_SEP(BufferedWriterUtil__uget_commonLabels(this))), l_name)), this, jgetf_CREATE(BufferedWriterUtil__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_result = jm_mkdirs_0(l_abFileDirectory)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_delete_2__hII(l_stringBuilder, 0, jm_length_0(l_stringBuilder))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(BufferedWriterUtil__uget_logUtil(this), jm_toString_0(jm_appendboolean_1__hZ(jm_append_1__hS(l_stringBuilder, jgetf_RESULT_(BufferedWriterUtil__uget_commonLabels(this))), l_result)), this, jgetf_CREATE(BufferedWriterUtil__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    jm_write_2__hOS__xAbFile_String(this, l_abFile, l_data)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BufferedWriterUtil__m_overwrite_2__pOS%(this%, p_abFile%, p_data%)
    Local l_abFile%, l_data%, l_name%, l_abFileDirectory%, l_stringBuilder%, l_result%
    l_abFile = p_abFile
    l_data = p_data
    If (jm_exists_0(l_abFile) <> 0) Then
        jm_putF_3__hSOS(BufferedWriterUtil__uget_logUtil(this), jr_concat(BufferedWriterUtil__uget_REMOVING_OLD(this), jm_getPath_0(l_abFile)), this, jgetf_CREATE(BufferedWriterUtil__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_delete_0(l_abFile)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_name = jm_removeNameFromPath_1__hS(AbPathData__s_getInstance_0(), jm_getAbsolutePath_0(l_abFile))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_abFileDirectory = AbFile__s_createAbFile_1__hS(l_name)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_exists_0(l_abFileDirectory) <> 0) Then
        Else
            l_stringBuilder = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(BufferedWriterUtil__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringBuilder, jgetf_CREATE(BufferedWriterUtil__uget_commonStrings(this))), jgetf_COLON_SEP(BufferedWriterUtil__uget_commonLabels(this))), l_name)), this, jgetf_CREATE(BufferedWriterUtil__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_result = jm_mkdirs_0(l_abFileDirectory)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_delete_2__hII(l_stringBuilder, 0, jm_length_0(l_stringBuilder))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(BufferedWriterUtil__uget_logUtil(this), jm_toString_0(jm_appendboolean_1__hZ(jm_append_1__hS(l_stringBuilder, jgetf_RESULT_(BufferedWriterUtil__uget_commonLabels(this))), l_result)), this, jgetf_CREATE(BufferedWriterUtil__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    jm_write_2__hOS__xAbFile_String(this, l_abFile, l_data)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BufferedWriterUtil__m_write_2__pOS%(this%, p_abFile%, p_data%)
    Local l_abFile%, l_data%, l_fileOut%
    l_abFile = p_abFile
    l_data = p_data
    l_fileOut = BufferedWriter__new_1(FileWriter__new_1(AbFileNativeUtil__s_get_1__hO__xAbFile(l_abFile)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_3__hSII(l_fileOut, l_data, 0, jm_length_0(l_data))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_newLine_0(l_fileOut)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_flush_0(l_fileOut)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1c709e2e68b49a08 "Remove old for overwriting: "

