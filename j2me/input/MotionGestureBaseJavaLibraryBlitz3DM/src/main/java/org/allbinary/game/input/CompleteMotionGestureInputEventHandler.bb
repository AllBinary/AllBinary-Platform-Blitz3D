; jpackage org.allbinary.game.input
; jclass CompleteMotionGestureInputEventHandler extends BasicEventHandler
; jfield CompleteMotionGestureInputEventHandler list
Global CompleteMotionGestureInputEventHandler__sinit% = 0
Global CompleteMotionGestureInputEventHandler__sv_SINGLETON% = 0
Function CompleteMotionGestureInputEventHandler__sget_SINGLETON%()
    CompleteMotionGestureInputEventHandler__clinit()
    Return CompleteMotionGestureInputEventHandler__sv_SINGLETON
    Return 0
End Function
Function CompleteMotionGestureInputEventHandler__sset_SINGLETON%(v%)
    CompleteMotionGestureInputEventHandler__clinit()
    CompleteMotionGestureInputEventHandler__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function CompleteMotionGestureInputEventHandler__clinit%()
    If (CompleteMotionGestureInputEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    CompleteMotionGestureInputEventHandler__sinit = 1
    BasicEventHandler__clinit()
    CompleteMotionGestureInputEventHandler__sv_SINGLETON = CompleteMotionGestureInputEventHandler__new_0()
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputEventHandler__initFields%(this%)
    CompleteMotionGestureInputEventHandler__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputEventHandler__s_getInstance_0%()
    CompleteMotionGestureInputEventHandler__clinit()
    Return CompleteMotionGestureInputEventHandler__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompleteMotionGestureInputEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputEventHandler__new_0%()
    Local this%
    CompleteMotionGestureInputEventHandler__clinit()
    this = jnew(jcid_CompleteMotionGestureInputEventHandler, jsize_CompleteMotionGestureInputEventHandler)
    CompleteMotionGestureInputEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CompleteMotionGestureInputEventHandler__m_addListener_1__pO%(this%, p_completeMotionGestureInputEventListener%)
    Local l_completeMotionGestureInputEventListener%
    l_completeMotionGestureInputEventListener = p_completeMotionGestureInputEventListener
    If (jm_contains_1__hO__xCompleteMotionGestureInputEventListener(CompleteMotionGestureInputEventHandler__uget_list(this), l_completeMotionGestureInputEventListener) = 0) Then
        jm_add_1__hO__xCompleteMotionGestureInputEventListener(CompleteMotionGestureInputEventHandler__uget_list(this), l_completeMotionGestureInputEventListener)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputEventHandler__m_removeAllListeners_0%(this%)
    jm_clear_0(CompleteMotionGestureInputEventHandler__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicEventHandler__m_removeAllListeners_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputEventHandler__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xEventListenerInterface(CompleteMotionGestureInputEventHandler__uget_list(this), l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicEventHandler__m_removeListener_1__hO__xEventListenerInterface(this, l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputEventHandler__m_fireEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%, l_index%, jfirst_N67801%, l_completeMotionGestureInputEventListener%
    Local jt_0%, l_e%
    l_eventObject = p_eventObject
    l_index = jm_size_0(CompleteMotionGestureInputEventHandler__uget_list(this))
    jfirst_N67801 = 1
    Repeat
        jfirst_N67801 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        Repeat
            l_completeMotionGestureInputEventListener = jr_aget(jgetf_objectArray(CompleteMotionGestureInputEventHandler__uget_list(this)), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onCompleteMotionGestureInputEvent_1__hO__xCompleteMotionGestureInputEvent(l_completeMotionGestureInputEventListener, l_eventObject)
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
            jm_put_4__hSOSU(CompleteMotionGestureInputEventHandler__uget_logUtil(this), jgetf_EXCEPTION(CompleteMotionGestureInputEventHandler__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicEventHandler__m_fireEvent_1__hO__xAllBinaryEventObject(this, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_completeMotionGestureInputEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_completeMotionGestureInputEventListenerInterface = l_eventListenerInterface
    jm_onCompleteMotionGestureInputEvent_1__hO__xCompleteMotionGestureInputEvent(l_completeMotionGestureInputEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

