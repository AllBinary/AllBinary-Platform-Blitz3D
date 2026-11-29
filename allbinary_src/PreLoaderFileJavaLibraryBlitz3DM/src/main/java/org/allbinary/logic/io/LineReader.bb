; jpackage org.allbinary.logic.io
; jclass LineReader extends Object
; jfield LineReader logUtil commonStrings fileName string index idFile idData
Global LineReader__sinit% = 0
Function LineReader__clinit%()
    If (LineReader__sinit <> 0) Then
        Return 0
    EndIf
    LineReader__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LineReader__initFields%(this%)
    LineReader__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LineReader__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LineReader__uset_index(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LineReader__init_1%(this%, p_fileName%)
    Local l_fileName%, l_bytes%, jt_0%, l_e%
    l_fileName = p_fileName
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LineReader__initFields(this)
    Repeat
        l_bytes = jr_newArray(100000)
        If (jexc <> 0) Then
            Exit
        EndIf
        LineReader__uset_fileName(this, l_fileName)
        LineReader__uset_idFile(this, AbFileInputStream__new_1(l_fileName))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_read_1__hA(LineReader__uget_idFile(this), l_bytes)
        If (jexc <> 0) Then
            Exit
        EndIf
        LineReader__uset_string(this, jr_newString1(l_bytes))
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
        jm_put_4__hSOSU(LineReader__uget_logUtil(this), jr_concat(jr_str(jls_0fe046c9854bf1cf), l_fileName), this, jr_str(jls_ee9a7b219f901012), l_e)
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
Function LineReader__new_1%(p_fileName%)
    Local this%
    LineReader__clinit()
    this = jnew(jcid_LineReader, jsize_LineReader)
    LineReader__init_1(this, p_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LineReader__m_hasNext_0%(this%)
    Local l_nextIndex%, jt_0%, l_e%
    Repeat
        l_nextIndex = jm_indexOf_2__hSI(LineReader__uget_string(this), jgetf_NEW_LINE(CommonSeps__s_getInstance_0()), LineReader__uget_index(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_nextIndex = ($FFFFFFFF)) Then
            Return 0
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
        jm_put_4__hSOSU(LineReader__uget_logUtil(this), jgetf_EXCEPTION(LineReader__uget_commonStrings(this)), this, jr_str(jls_d9ca95405a230170), l_e)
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
Function LineReader__m_next_0%(this%)
    Local l_nextIndex%, l_temp%, jt_0%, l_e%
    Repeat
        l_nextIndex = jm_indexOf_2__hSI(LineReader__uget_string(this), jgetf_NEW_LINE(CommonSeps__s_getInstance_0()), LineReader__uget_index(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_nextIndex = ($FFFFFFFF)) Then
            jthrow(Exception__new_1(jr_str(jls_b45d5d9b1b807efe)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_temp = jm_substring_2__hII(LineReader__uget_string(this), LineReader__uget_index(this), l_nextIndex)
        If (jexc <> 0) Then
            Exit
        EndIf
        LineReader__uset_index(this, (l_nextIndex + 1))
        Return l_temp
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(LineReader__uget_logUtil(this), jgetf_EXCEPTION(LineReader__uget_commonStrings(this)), this, jr_str(jls_d0cab90d8d20d57e), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(l_e)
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
; jstr jls_0fe046c9854bf1cf "File: "
; jstr jls_b45d5d9b1b807efe "next() should have been called first"
; jstr jls_d0cab90d8d20d57e "next"
; jstr jls_d9ca95405a230170 "hasNext"
; jstr jls_ee9a7b219f901012 "LineReader"

