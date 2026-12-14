; jpackage org.allbinary.input.motion.button
; jclass TouchButtonsPaintableComposite extends ProcessPaintable implements CompleteMotionGestureInputEventListenerInterface
; jfield TouchButtonsPaintableComposite logUtil commonStrings inputMappingInterface touchButtonsPaintable timeHelper released METHOD_NAME RELEASE FAST_REPEAT IGNORE
Global TouchButtonsPaintableComposite__sinit% = 0
Function TouchButtonsPaintableComposite__clinit%()
    If (TouchButtonsPaintableComposite__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonsPaintableComposite__sinit = 1
    ProcessPaintable__clinit()
    Return 0
    Return 0
End Function
Function TouchButtonsPaintableComposite__initFields%(this%)
    TouchButtonsPaintableComposite__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonsPaintableComposite__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonsPaintableComposite__uset_timeHelper(this, TimeDelayHelper__new_1(250))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonsPaintableComposite__uset_released(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonsPaintableComposite__uset_METHOD_NAME(this, jr_str(jls_ba8e25c73b574916))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonsPaintableComposite__uset_RELEASE(this, jr_str(jls_6b8d8c50b92b7e95))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonsPaintableComposite__uset_FAST_REPEAT(this, jr_str(jls_f1b1c70ddbc3bc7e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonsPaintableComposite__uset_IGNORE(this, jr_str(jls_c9454b6a2a96d76f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonsPaintableComposite__init_2%(this%, p_inputMappingInterface%, p_basicColor%)
    Local l_inputMappingInterface%, l_basicColor%
    l_inputMappingInterface = p_inputMappingInterface
    l_basicColor = p_basicColor
    ProcessPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonsPaintableComposite__initFields(this)
    TouchButtonsPaintableComposite__uset_inputMappingInterface(this, l_inputMappingInterface)
    jm_addListenerInterface_1__hO(CompleteMotionGestureInputEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonsPaintableComposite__uset_touchButtonsPaintable(this, TouchButtonsMappingPaintable__new_1(l_basicColor))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonsPaintableComposite__new_2%(p_inputMappingInterface%, p_basicColor%)
    Local this%
    TouchButtonsPaintableComposite__clinit()
    this = jnew(jcid_TouchButtonsPaintableComposite, jsize_TouchButtonsPaintableComposite)
    TouchButtonsPaintableComposite__init_2(this, p_inputMappingInterface, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchButtonsPaintableComposite__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonsPaintableComposite__m_onCompleteMotionGestureInputEvent_1__pO%(this%, p_completeMotionGestureInputEvent%)
    Local l_completeMotionGestureInputEvent%, l_touchMotionGestureFactory%, l_gameKeyCompleteMotionGestureInputEvent%
    Local l_gameKey%, l_motionGestureInput%, jt_0%, jt_1%, l_e%
    l_completeMotionGestureInputEvent = p_completeMotionGestureInputEvent
    Repeat
        jm_putF_3__hSOS(TouchButtonsPaintableComposite__uget_logUtil(this), jgetf_START(TouchButtonsPaintableComposite__uget_commonStrings(this)), this, jr_str(jls_ba8e25c73b574916))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_touchMotionGestureFactory = TouchMotionGestureFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_gameKeyCompleteMotionGestureInputEvent = l_completeMotionGestureInputEvent
        l_gameKey = jm_getGameKey_0(l_gameKeyCompleteMotionGestureInputEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_motionGestureInput = jm_getMotionGestureInput_0(l_completeMotionGestureInputEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_motionGestureInput = jgetf_RELEASED(l_touchMotionGestureFactory)) Then
            jm_putF_3__hSOS(TouchButtonsPaintableComposite__uget_logUtil(this), TouchButtonsPaintableComposite__uget_RELEASE(this), this, TouchButtonsPaintableComposite__uget_METHOD_NAME(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            TouchButtonsPaintableComposite__uset_released(this, 1)
            Return 0
        EndIf
        jt_0 = (l_motionGestureInput = jgetf_NO_MOTION(TouchMotionGestureFactory__s_getInstance_0()))
        If jt_0 Then
            jt_0 = (jm_isTimeTNT_0(TouchButtonsPaintableComposite__uget_timeHelper(this)) = 0)
        EndIf
        If jt_0 Then
            jm_putF_3__hSOS(TouchButtonsPaintableComposite__uget_logUtil(this), TouchButtonsPaintableComposite__uget_FAST_REPEAT(this), this, TouchButtonsPaintableComposite__uget_METHOD_NAME(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
        If (TouchButtonsPaintableComposite__uget_released(this) = 0) Then
            jm_putF_3__hSOS(TouchButtonsPaintableComposite__uget_logUtil(this), TouchButtonsPaintableComposite__uget_IGNORE(this), this, TouchButtonsPaintableComposite__uget_METHOD_NAME(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
        TouchButtonsPaintableComposite__uset_released(this, 0)
        jm_putF_3__hSOS(TouchButtonsPaintableComposite__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_a0884754bf51c9a8)), jm_toString_1__hO__xGameKey(StringUtil__s_getInstance_0(), l_gameKey)), jr_str(jls_6d8e8b9d1956d720)), jm_toString_1__hO__xMotionGestureInput(StringUtil__s_getInstance_0(), l_motionGestureInput))), this, TouchButtonsPaintableComposite__uget_METHOD_NAME(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_processInputMapping_2__hOO__xGameKey_MotionGestureInput(TouchButtonsPaintableComposite__uget_inputMappingInterface(this), l_gameKey, l_motionGestureInput)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(TouchButtonsPaintableComposite__uget_logUtil(this), jgetf_EXCEPTION(TouchButtonsPaintableComposite__uget_commonStrings(this)), this, TouchButtonsPaintableComposite__uget_METHOD_NAME(this), l_e)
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
Function TouchButtonsPaintableComposite__m_process_0%(this%)
    jm_removeListener_1__hO(CompleteMotionGestureInputEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_6b8d8c50b92b7e95 "Ignoring: MotionGestureInput Release"
; jstr jls_6d8e8b9d1956d720 " MotionGestureInput: "
; jstr jls_a0884754bf51c9a8 "GameKey: "
; jstr jls_ba8e25c73b574916 "onCompleteMotionGestureInputEvent"
; jstr jls_c9454b6a2a96d76f "Ignoring: Until Released"
; jstr jls_f1b1c70ddbc3bc7e "Ignoring: MotionGestureInput Repeated To Quickly"

