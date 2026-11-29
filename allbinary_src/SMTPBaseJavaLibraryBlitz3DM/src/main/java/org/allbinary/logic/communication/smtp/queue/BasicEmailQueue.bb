; jpackage org.allbinary.logic.communication.smtp.queue
; jclass BasicEmailQueue extends BasicQueue implements EmailQueueInterface
; jfield BasicEmailQueue logUtil
Global BasicEmailQueue__sinit% = 0
Global BasicEmailQueue__sv_instance% = 0
Function BasicEmailQueue__sget_instance%()
    BasicEmailQueue__clinit()
    Return BasicEmailQueue__sv_instance
    Return 0
End Function
Function BasicEmailQueue__sset_instance%(v%)
    BasicEmailQueue__clinit()
    BasicEmailQueue__sv_instance = v
    Return v
    Return 0
End Function
Global BasicEmailQueue__sv_basicEmailQueue% = 0
Function BasicEmailQueue__sget_basicEmailQueue%()
    BasicEmailQueue__clinit()
    Return BasicEmailQueue__sv_basicEmailQueue
    Return 0
End Function
Function BasicEmailQueue__sset_basicEmailQueue%(v%)
    BasicEmailQueue__clinit()
    BasicEmailQueue__sv_basicEmailQueue = v
    Return v
    Return 0
End Function
Function BasicEmailQueue__clinit%()
    If (BasicEmailQueue__sinit <> 0) Then
        Return 0
    EndIf
    BasicEmailQueue__sinit = 1
    BasicQueue__clinit()
    BasicEmailQueue__sv_instance = BasicEmailQueue__new_0()
    Return 0
    Return 0
End Function
Function BasicEmailQueue__initFields%(this%)
    BasicEmailQueue__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicEmailQueue__init_0%(this%)
    BasicQueue__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicEmailQueue__initFields(this)
    Return 0
    Return 0
End Function
Function BasicEmailQueue__new_0%()
    Local this%
    BasicEmailQueue__clinit()
    this = jnew(jcid_BasicEmailQueue, jsize_BasicEmailQueue)
    BasicEmailQueue__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicEmailQueue__s_getInstance_0%()
    BasicEmailQueue__clinit()
    If (BasicEmailQueue__sget_basicEmailQueue() = 0) Then
        BasicEmailQueue__sset_basicEmailQueue(BasicEmailQueue__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return BasicEmailQueue__sget_basicEmailQueue()
    Return 0
    Return 0
End Function
Function BasicEmailQueue__m_offer_1__pO%(this%, p_emailInterface%)
    Local l_emailInterface%
    l_emailInterface = p_emailInterface
    jm_offer_1__hO(this, l_emailInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_post_1__hO(this, l_emailInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function BasicEmailQueue__m_remove_1__pO%(this%, p_emailInterface%)
    Local l_emailInterface%
    l_emailInterface = p_emailInterface
    jm_remove_1__hO(this, l_emailInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicEmailQueue__m_remove_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function BasicEmailQueue__m_post_1__pO%(this%, p_emailInterface%)
    Local l_emailInterface%
    l_emailInterface = p_emailInterface
    If (jm_send_1__hO(this, l_emailInterface) <> 0) Then
        jm_remove_1__hO(this, l_emailInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_processAllUnsent_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BasicEmailQueue__m_processAllUnsent_0%(this%)
    Local l_size%, l_index%, jfirst_N69105%, l_emailInterface%
    l_size = jm_size_0(BasicEmailQueue__uget_queueVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69105 = 1
    Repeat
        If (Not jfirst_N69105) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69105 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_emailInterface = jm_get_1__hI(BasicEmailQueue__uget_queueVector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_send_1__hO(this, l_emailInterface) <> 0) Then
            jm_remove_1__hO(this, l_emailInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_processAllUnsent_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicEmailQueue__m_send_1__pO%(this%, p_emailInterface%)
    Local l_emailInterface%, jt_0%, l_e%
    l_emailInterface = p_emailInterface
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(BasicEmailQueue__uget_logUtil(this), jr_concat(jr_str(jls_7ea612fa827a73e5), jm_log_0(l_emailInterface)), this, jr_str(jls_2541d938b0a58946))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Transport__s_send_1__hU(jm_getMimeMessage_0(l_emailInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(BasicEmailQueue__uget_logUtil(this), jr_concat(jr_str(jls_ffb923c89a5adc03), jm_getDebugInfo_0(l_emailInterface)), this, jr_str(jls_2541d938b0a58946))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(BasicEmailQueue__uget_logUtil(this), jr_concat(jr_str(jls_c97e6c530b235714), jm_getDebugInfo_0(l_emailInterface)), this, jr_str(jls_2541d938b0a58946), l_e)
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
; jstr jls_2541d938b0a58946 "send"
; jstr jls_7ea612fa827a73e5 "Sending: "
; jstr jls_c97e6c530b235714 "Failed Email Send Debug: "
; jstr jls_ffb923c89a5adc03 "Email Send Debug: "

