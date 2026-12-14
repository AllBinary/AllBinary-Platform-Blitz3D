; jpackage org.allbinary.time
; jclass StupidTimer extends Object
; jfield StupidTimer logUtil commonStrings nullUtil threadObjectUtil
Global StupidTimer__sinit% = 0
Function StupidTimer__clinit%()
    If (StupidTimer__sinit <> 0) Then
        Return 0
    EndIf
    StupidTimer__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StupidTimer__initFields%(this%)
    StupidTimer__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StupidTimer__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StupidTimer__uset_nullUtil(this, NullUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StupidTimer__uset_threadObjectUtil(this, ThreadObjectUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StupidTimer__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return StupidTimer__initFields(this)
    Return 0
End Function
Function StupidTimer__new_0%()
    Local this%
    StupidTimer__clinit()
    this = jnew(jcid_StupidTimer, jsize_StupidTimer)
    StupidTimer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StupidTimer__m_visitBool_1__pO%(this%, p_visitorInterface%)
    Local l_visitorInterface%, l_result%, l_result2%
    l_visitorInterface = p_visitorInterface
    l_result = jm_visit_1__hU(l_visitorInterface, jgetf_NULL_OBJECT(StupidTimer__uget_nullUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result2 = jm_booleanValue_0(l_result)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_result2
    Return 0
    Return 0
End Function
Function StupidTimer__m_visit_2__pOO%(this%, p_visitorInterface%, p_timeDelayHelper%)
    Local l_visitorInterface%, l_timeDelayHelper%, l_tookTooLong%, l_WAITING_FOR%, l_index%
    l_visitorInterface = p_visitorInterface
    l_timeDelayHelper = p_timeDelayHelper
    l_tookTooLong = 0
    l_WAITING_FOR = jr_str(jls_bea38e181c1253c6)
    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), l_WAITING_FOR), jm_toString_1__hO__xVisitor(StringUtil__s_getInstance_0(), l_visitorInterface))), this, jgetf_VISIT(StupidTimer__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    While (jm_visitBool_1__hO__xVisitor(this, l_visitorInterface) <> 0)
        If (jirem(l_index, 10) = 0) Then
            PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), l_WAITING_FOR), l_index)), this, jgetf_VISIT(StupidTimer__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_index = (l_index + 1)
        jm_waitObjectFor_2__hOI(StupidTimer__uget_threadObjectUtil(this), this, 1800)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isTimeTNT_0(l_timeDelayHelper) <> 0) Then
            l_tookTooLong = 1
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_tookTooLong <> 0) Then
        jm_put_4__hSOSO(StupidTimer__uget_logUtil(this), jgetf_EXCEPTION(StupidTimer__uget_commonStrings(this)), this, jgetf_VISIT(StupidTimer__uget_commonStrings(this)), Exception__new_1(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_0907142e20a92179)), jm_toString_1__hO__xVisitor(StringUtil__s_getInstance_0(), l_visitorInterface)))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        PreLogUtil__s_put_3__hSOS(jm_toString_0(l_timeDelayHelper), this, jgetf_VISIT(StupidTimer__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function StupidTimer__m_stopWaiting_0%(this%)
    jm_notifyObject_1__hO(StupidTimer__uget_threadObjectUtil(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0907142e20a92179 "Took Too Long: "
; jstr jls_bea38e181c1253c6 "Waiting for: "

