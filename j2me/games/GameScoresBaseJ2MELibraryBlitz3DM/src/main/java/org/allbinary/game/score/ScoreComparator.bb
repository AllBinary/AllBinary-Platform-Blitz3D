; jpackage org.allbinary.game.score
; jclass ScoreComparator extends Object implements RecordComparator
; jfield ScoreComparator logUtil isHighestBest
Global ScoreComparator__sinit% = 0
Function ScoreComparator__clinit%()
    If (ScoreComparator__sinit <> 0) Then
        Return 0
    EndIf
    ScoreComparator__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ScoreComparator__initFields%(this%)
    ScoreComparator__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScoreComparator__init_1%(this%, p_isHighestBest%)
    Local l_isHighestBest%
    l_isHighestBest = p_isHighestBest
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScoreComparator__initFields(this)
    ScoreComparator__uset_isHighestBest(this, l_isHighestBest)
    Return 0
    Return 0
End Function
Function ScoreComparator__new_1%(p_isHighestBest%)
    Local this%
    ScoreComparator__clinit()
    this = jnew(jcid_ScoreComparator, jsize_ScoreComparator)
    ScoreComparator__init_1(this, p_isHighestBest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScoreComparator__m_getBestScore_0%(this%)
    Local jt_0%
    If (ScoreComparator__uget_isHighestBest(this) <> 0) Then
        jt_0 = Long__sget_MAX_VALUE()
    Else
        jt_0 = 0
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function
Function ScoreComparator__m_compare_2__pAA%(this%, p_recordOne%, p_recordTwo%)
    Local l_recordOne%, l_recordTwo%, l_byteArrayInputStreamOne%, l_inputStreamOne%, l_byteArrayInputStreamTwo%
    Local l_inputStreamTwo%, l_scoreOne%, l_scoreTwo%, jt_0%, l_e%, l_commonStrings%, jt_1%
    Local jt_2%
    l_recordOne = p_recordOne
    l_recordTwo = p_recordTwo
    l_byteArrayInputStreamOne = ByteArrayInputStream__new_1(l_recordOne)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputStreamOne = DataInputStream__new_1(l_byteArrayInputStreamOne)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_byteArrayInputStreamTwo = ByteArrayInputStream__new_1(l_recordTwo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputStreamTwo = DataInputStream__new_1(l_byteArrayInputStreamTwo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_scoreOne = 0
    l_scoreTwo = 0
    Repeat
        jm_readUTF_0(l_inputStreamOne)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_readUTF_0(l_inputStreamTwo)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_scoreOne = jm_readLong_0(l_inputStreamOne)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_scoreTwo = jm_readLong_0(l_inputStreamTwo)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_EOFException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(ScoreComparator__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_1f83af4e41052f8e), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_IOException))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(ScoreComparator__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_1f83af4e41052f8e), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jt_2 = (jexc <> 0)
            If jt_2 Then
                jt_2 = (jr_catch(jcid_Exception))
            EndIf
            If jt_2 Then
                l_e = jexc
                jexc = 0
                l_commonStrings = CommonStrings__s_getInstance_0()
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_put_4__hSOSU(ScoreComparator__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_1f83af4e41052f8e), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (ScoreComparator__uget_isHighestBest(this) <> 0) Then
        Return jm_getHighTooLow_2__hLL(this, l_scoreOne, l_scoreTwo)
    Else
        Return jm_getLowTooHigh_2__hLL(this, l_scoreOne, l_scoreTwo)
    EndIf
    Return 0
    Return 0
End Function
Function ScoreComparator__m_getHighTooLow_2__pLL%(this%, p_scoreOne%, p_scoreTwo%)
    Local l_scoreOne%, l_scoreTwo%
    l_scoreOne = p_scoreOne
    l_scoreTwo = p_scoreTwo
    If (l_scoreOne > l_scoreTwo) Then
        Return RecordComparator__sget_PRECEDES()
    ElseIf (l_scoreOne < l_scoreTwo) Then
        Return RecordComparator__sget_FOLLOWS()
    Else
        Return RecordComparator__sget_EQUIVALENT()
    EndIf
    Return 0
    Return 0
End Function
Function ScoreComparator__m_getLowTooHigh_2__pLL%(this%, p_scoreOne%, p_scoreTwo%)
    Local l_scoreOne%, l_scoreTwo%
    l_scoreOne = p_scoreOne
    l_scoreTwo = p_scoreTwo
    If (l_scoreOne < l_scoreTwo) Then
        Return RecordComparator__sget_PRECEDES()
    ElseIf (l_scoreOne > l_scoreTwo) Then
        Return RecordComparator__sget_FOLLOWS()
    Else
        Return RecordComparator__sget_EQUIVALENT()
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1f83af4e41052f8e "compare"

