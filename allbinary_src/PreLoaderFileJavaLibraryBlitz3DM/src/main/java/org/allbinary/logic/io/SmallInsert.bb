; jpackage org.allbinary.logic.io
; jclass SmallInsert extends Object
; jfield SmallInsert logUtil commonStrings fileName string
Global SmallInsert__sinit% = 0
Function SmallInsert__clinit%()
    If (SmallInsert__sinit <> 0) Then
        Return 0
    EndIf
    SmallInsert__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SmallInsert__initFields%(this%)
    SmallInsert__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallInsert__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SmallInsert__init_1%(this%, p_fileName%)
    Local l_fileName%
    l_fileName = p_fileName
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallInsert__initFields(this)
    SmallInsert__uset_fileName(this, l_fileName)
    SmallInsert__uset_string(this, jm_readAsString_1__hS(AbFileSystem__s_getInstance_0(), l_fileName))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SmallInsert__new_1%(p_fileName%)
    Local this%
    SmallInsert__clinit()
    this = jnew(jcid_SmallInsert, jsize_SmallInsert)
    SmallInsert__init_1(this, p_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SmallInsert__m_atBeginning_1__pS%(this%, p_text%)
    Local l_text%, l_idFile%, l_idOutData%, jt_0%, l_e%
    l_text = p_text
    Repeat
        l_idFile = FileOutputStream__new_1(SmallInsert__uget_fileName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_idOutData = DataOutputStream__new_1(l_idFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_writeBytes_1__hS(l_idOutData, jr_concat(l_text, SmallInsert__uget_string(this)))
        If (jexc <> 0) Then
            Exit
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_IDLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(SmallInsert__uget_logUtil(this), jgetf_EXCEPTION(SmallInsert__uget_commonStrings(this)), this, jr_str(jls_f97fa8717b1db64a), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SmallInsert__m_after_2__pSS%(this%, p_text%, p_after%)
    Local l_text%, l_after%, l_index%, l_start%, l_end%, l_idFile%, l_idOutData%, jt_0%, l_e%
    l_text = p_text
    l_after = p_after
    Repeat
        l_index = jm_indexOf_1__hS(SmallInsert__uget_string(this), l_after)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index < 0) Then
            jr_println(jr_concat(jr_concat(jr_concat(jr_str(jls_45affb32410a0f8a), l_after), jr_str(jls_eda058a0ea939697)), SmallInsert__uget_string(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
        l_index = (l_index + jm_length_0(l_after))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_start = jm_substring_2__hII(SmallInsert__uget_string(this), 0, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_end = jm_substring_2__hII(SmallInsert__uget_string(this), (l_index + 1), jm_length_0(SmallInsert__uget_string(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_idFile = FileOutputStream__new_1(SmallInsert__uget_fileName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_idOutData = DataOutputStream__new_1(l_idFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_writeBytes_1__hS(l_idOutData, jr_concat(jr_concat(l_start, l_text), l_end))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_close_0(l_idOutData)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_close_0(l_idFile)
        If (jexc <> 0) Then
            Exit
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_IDLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(SmallInsert__uget_logUtil(this), jgetf_EXCEPTION(SmallInsert__uget_commonStrings(this)), this, jr_str(jls_632a2406bbcbcd55), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SmallInsert__m_atEnd_1__pS%(this%, p_text%)
    Local l_text%, l_idFile%, l_idOutData%, jt_0%, l_e%
    l_text = p_text
    Repeat
        l_idFile = FileOutputStream__new_1(SmallInsert__uget_fileName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_idOutData = DataOutputStream__new_1(l_idFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_writeBytes_1__hS(l_idOutData, jr_concat(SmallInsert__uget_string(this), l_text))
        If (jexc <> 0) Then
            Exit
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_IDLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(SmallInsert__uget_logUtil(this), jgetf_EXCEPTION(SmallInsert__uget_commonStrings(this)), this, jr_str(jls_21d8e29e7412e022), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_21d8e29e7412e022 "insertAtEnd"
; jstr jls_45affb32410a0f8a "No such start: "
; jstr jls_632a2406bbcbcd55 "after"
; jstr jls_eda058a0ea939697 " in: "
; jstr jls_f97fa8717b1db64a "insertAtBeginning"

