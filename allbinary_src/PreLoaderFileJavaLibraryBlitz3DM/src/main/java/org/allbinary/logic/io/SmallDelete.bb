; jpackage org.allbinary.logic.io
; jclass SmallDelete extends Object
; jfield SmallDelete logUtil commonStrings fileName string
Global SmallDelete__sinit% = 0
Function SmallDelete__clinit%()
    If (SmallDelete__sinit <> 0) Then
        Return 0
    EndIf
    SmallDelete__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SmallDelete__initFields%(this%)
    SmallDelete__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallDelete__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SmallDelete__init_1%(this%, p_fileName%)
    Local l_fileName%
    l_fileName = p_fileName
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallDelete__initFields(this)
    SmallDelete__uset_fileName(this, l_fileName)
    SmallDelete__uset_string(this, jm_readAsString_1__hS(AbFileSystem__s_getInstance_0(), l_fileName))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SmallDelete__new_1%(p_fileName%)
    Local this%
    SmallDelete__clinit()
    this = jnew(jcid_SmallDelete, jsize_SmallDelete)
    SmallDelete__init_1(this, p_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SmallDelete__m_deleteAtStart_2__pSS%(this%, p_start%, p_end%)
    Local l_start%, l_end%, l_beginIndex%, l_endIndex%, l_text%, l_idFile%, l_idOutData%, jt_0%
    Local l_e%
    l_start = p_start
    l_end = p_end
    Repeat
        l_beginIndex = 0
        l_endIndex = 0
        l_beginIndex = jm_indexOf_1__hS(SmallDelete__uget_string(this), l_start)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_endIndex = jm_indexOf_1__hS(SmallDelete__uget_string(this), l_end)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (((((l_endIndex > l_beginIndex) And (l_beginIndex >= 0)) And (l_endIndex >= 0)) And (l_beginIndex < 10)) And (l_endIndex < 525)) Then
            l_text = jm_substring_2__hII(SmallDelete__uget_string(this), l_endIndex, jm_length_0(SmallDelete__uget_string(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_idFile = FileOutputStream__new_1(SmallDelete__uget_fileName(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_idOutData = DataOutputStream__new_1(l_idFile)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_writeBytes_1__hS(l_idOutData, l_text)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 1
        EndIf
        Return 0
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
            jm_put_4__hSOSU(SmallDelete__uget_logUtil(this), jgetf_EXCEPTION(SmallDelete__uget_commonStrings(this)), this, jr_str(jls_970eca195c5b624f), l_e)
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
Function SmallDelete__m_deleteBetween_3__pSSS%(this%, p_start%, p_end%, p_newText%)
    Local l_start%, l_end%, l_newText%, l_beginIndex%, l_endIndex%, l_newStart%, l_text%, l_idFile%
    Local l_idOutData%, jt_0%, l_e%
    l_start = p_start
    l_end = p_end
    l_newText = p_newText
    Repeat
        l_beginIndex = 0
        l_endIndex = 0
        l_beginIndex = jm_indexOf_1__hS(SmallDelete__uget_string(this), l_start)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_endIndex = jm_indexOf_1__hS(SmallDelete__uget_string(this), l_end)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (((((l_endIndex > l_beginIndex) And (l_beginIndex >= 0)) And (l_endIndex >= 0)) And (l_beginIndex < 50)) And (l_endIndex < 425)) Then
            l_newStart = jm_substring_2__hII(SmallDelete__uget_string(this), 0, l_beginIndex)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_text = jm_substring_2__hII(SmallDelete__uget_string(this), (l_endIndex + jm_length_0(l_end)), jm_length_0(SmallDelete__uget_string(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_idFile = FileOutputStream__new_1(SmallDelete__uget_fileName(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_idOutData = DataOutputStream__new_1(l_idFile)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_writeBytes_1__hS(l_idOutData, jr_concat(jr_concat(l_newStart, l_newText), l_text))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 1
        EndIf
        Return 0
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
            jm_put_4__hSOSU(SmallDelete__uget_logUtil(this), jgetf_EXCEPTION(SmallDelete__uget_commonStrings(this)), this, jr_str(jls_970eca195c5b624f), l_e)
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
; jstr jls_970eca195c5b624f "deleteAtStart"

