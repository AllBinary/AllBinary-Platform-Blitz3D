; jpackage org.allbinary.android.input.motion.api1
; jclass GameInputMotionEventProcessorAPI1 extends BaseGameInputMotionEventProcessor
; jfield GameInputMotionEventProcessorAPI1 logUtil motionRecognizer
Global GameInputMotionEventProcessorAPI1__sinit% = 0
Global GameInputMotionEventProcessorAPI1__sv_instance% = 0
Function GameInputMotionEventProcessorAPI1__sget_instance%()
    GameInputMotionEventProcessorAPI1__clinit()
    Return GameInputMotionEventProcessorAPI1__sv_instance
    Return 0
End Function
Function GameInputMotionEventProcessorAPI1__sset_instance%(v%)
    GameInputMotionEventProcessorAPI1__clinit()
    GameInputMotionEventProcessorAPI1__sv_instance = v
    Return v
    Return 0
End Function
Function GameInputMotionEventProcessorAPI1__clinit%()
    If (GameInputMotionEventProcessorAPI1__sinit <> 0) Then
        Return 0
    EndIf
    GameInputMotionEventProcessorAPI1__sinit = 1
    BaseGameInputMotionEventProcessor__clinit()
    GameInputMotionEventProcessorAPI1__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function GameInputMotionEventProcessorAPI1__initFields%(this%)
    GameInputMotionEventProcessorAPI1__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMotionEventProcessorAPI1__uset_motionRecognizer(this, AllMotionRecognizer__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMotionEventProcessorAPI1__s_getInstance_0%()
    GameInputMotionEventProcessorAPI1__clinit()
    If (GameInputMotionEventProcessorAPI1__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        GameInputMotionEventProcessorAPI1__sset_instance(GameInputMotionEventProcessorAPI1__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return GameInputMotionEventProcessorAPI1__sget_instance()
    Return 0
    Return 0
End Function
Function GameInputMotionEventProcessorAPI1__init_0%(this%)
    BaseGameInputMotionEventProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMotionEventProcessorAPI1__initFields(this)
    Return 0
    Return 0
End Function
Function GameInputMotionEventProcessorAPI1__new_0%()
    Local this%
    GameInputMotionEventProcessorAPI1__clinit()
    this = jnew(jcid_GameInputMotionEventProcessorAPI1, jsize_GameInputMotionEventProcessorAPI1)
    GameInputMotionEventProcessorAPI1__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameInputMotionEventProcessorAPI1__m_process_1__pO%(this%, p_motionEvent%)
    Local l_motionEvent%, l_x%, l_y%, l_action%, jt_0%, jt_1%, l_e%
    l_motionEvent = p_motionEvent
    Repeat
        l_x = jm_getX_0(l_motionEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_y = jm_getY_0(l_motionEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_action = jm_getAction_0(l_motionEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_action = MotionEvent__sget_ACTION_DOWN()) Then
            jm_processStartMotionEvent_4__hIIUI(GameInputMotionEventProcessorAPI1__uget_motionRecognizer(this), l_x, l_y, jm_getDeviceId_0(l_motionEvent), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jt_0 = (l_action = MotionEvent__sget_ACTION_UP())
            If Not jt_0 Then
                jt_0 = (l_action = MotionEvent__sget_ACTION_CANCEL())
            EndIf
            If jt_0 Then
                jm_processEndMotionEvent_4__hIIUI(GameInputMotionEventProcessorAPI1__uget_motionRecognizer(this), l_x, l_y, jm_getDeviceId_0(l_motionEvent), 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_action = MotionEvent__sget_ACTION_MOVE()) Then
                jm_processDraggedMotionEvent_4__hIIUI(GameInputMotionEventProcessorAPI1__uget_motionRecognizer(this), l_x, l_y, jm_getDeviceId_0(l_motionEvent), 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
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
        jm_put_4__hSOSU(GameInputMotionEventProcessorAPI1__uget_logUtil(this), jgetf_EXCEPTION(GameInputMotionEventProcessorAPI1__uget_commonStrings(this)), this, jgetf_PROCESS(GameInputMotionEventProcessorAPI1__uget_commonStrings(this)), l_e)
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

