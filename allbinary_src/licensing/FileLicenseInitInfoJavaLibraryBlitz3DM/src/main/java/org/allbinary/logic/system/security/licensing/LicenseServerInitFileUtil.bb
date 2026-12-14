; jpackage org.allbinary.logic.system.security.licensing
; jclass LicenseServerInitFileUtil extends Object
; jfield LicenseServerInitFileUtil logUtil commonStrings NULL_OUTPUT_STREAM
Global LicenseServerInitFileUtil__sinit% = 0
Function LicenseServerInitFileUtil__clinit%()
    If (LicenseServerInitFileUtil__sinit <> 0) Then
        Return 0
    EndIf
    LicenseServerInitFileUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LicenseServerInitFileUtil__initFields%(this%)
    LicenseServerInitFileUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseServerInitFileUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseServerInitFileUtil__uset_NULL_OUTPUT_STREAM(this, SimpleFileUtil__s_nullOutputStream_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseServerInitFileUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LicenseServerInitFileUtil__initFields(this)
    Return 0
End Function
Function LicenseServerInitFileUtil__new_0%()
    Local this%
    LicenseServerInitFileUtil__clinit()
    this = jnew(jcid_LicenseServerInitFileUtil, jsize_LicenseServerInitFileUtil)
    LicenseServerInitFileUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicenseServerInitFileUtil__m_init_0%(this%)
    Local l_filePath%, jt_0%, l_e%
    Repeat
        l_filePath = jgetf_INITFILENAME(LicenseInitInfoUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setFilePath_1__hS(LicenseInitInfoUtil__s_getInstance_0(), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isFile_1__hS(FileFactory__s_getInstance_0(), l_filePath) <> 0) Then
            jm_putF_3__hSOS(LicenseServerInitFileUtil__uget_logUtil(this), jr_str(jls_87720d4576ccb31f), this, jgetf_INIT(LicenseServerInitFileUtil__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_write_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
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
        jm_put_4__hSOSU(LicenseServerInitFileUtil__uget_logUtil(this), jgetf_EXCEPTION(LicenseServerInitFileUtil__uget_commonStrings(this)), this, jgetf_INIT(LicenseServerInitFileUtil__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseServerInitFileUtil__m_write_0%(this%)
    Local l_fileOutputStream%, l_resourceUtil%, l_filePath%, l_inputStream%, l_fileStreamFactory%
    Local l_b%, l_index%, jt_0%, l_e%, jsave_N72461%
    l_fileOutputStream = LicenseServerInitFileUtil__uget_NULL_OUTPUT_STREAM(this)
    Repeat
        l_resourceUtil = ResourceUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_filePath = jgetf_INITFILENAME(LicenseInitInfoUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_inputStream = jm_getResourceAsStream_1__hS(l_resourceUtil, l_filePath)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(LicenseServerInitFileUtil__uget_logUtil(this), jr_str(jls_d8083ebee38b065a), this, jgetf_INIT(LicenseServerInitFileUtil__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileStreamFactory = FileStreamFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileOutputStream = jm_getFileOutputStreamInstance_2__hSS(l_fileStreamFactory, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), l_filePath)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_b = 0
        l_index = 0
        While (1 <> 0)
            l_b = jm_read_0(l_inputStream)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_b = ($FFFFFFFF)) Then
                Exit
            EndIf
            jm_write_1__hI(l_fileOutputStream, l_b)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = (l_index + 1)
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(LicenseServerInitFileUtil__uget_logUtil(this), jr_concat(jr_str(jls_642e1d302abaa2ff), jr_strOfLong(l_index)), this, jgetf_INIT(LicenseServerInitFileUtil__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_flush_0(l_fileOutputStream)
        If (jexc <> 0) Then
            Exit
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
        jm_put_4__hSOSU(LicenseServerInitFileUtil__uget_logUtil(this), jgetf_EXCEPTION(LicenseServerInitFileUtil__uget_commonStrings(this)), this, jgetf_INIT(LicenseServerInitFileUtil__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jsave_N72461 = jexc
    jexc = 0
    jm_close_1__hO__xOutputStream(StreamUtil__s_getInstance_0(), l_fileOutputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N72461
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_642e1d302abaa2ff "Wrote Bytes: "
; jstr jls_87720d4576ccb31f "Using Existing License File"
; jstr jls_d8083ebee38b065a "Writing Default License File"

