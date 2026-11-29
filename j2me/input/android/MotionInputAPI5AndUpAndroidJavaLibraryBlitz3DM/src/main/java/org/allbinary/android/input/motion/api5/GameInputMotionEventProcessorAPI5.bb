; jpackage org.allbinary.android.input.motion.api5
; jclass GameInputMotionEventProcessorAPI5 extends BaseGameInputMotionEventProcessor
; jfield GameInputMotionEventProcessorAPI5 logUtil displayInfo motionRecognizerArray TOTAL_MINUS_ONE
Global GameInputMotionEventProcessorAPI5__sinit% = 0
Global GameInputMotionEventProcessorAPI5__sv_instance% = 0
Function GameInputMotionEventProcessorAPI5__sget_instance%()
    GameInputMotionEventProcessorAPI5__clinit()
    Return GameInputMotionEventProcessorAPI5__sv_instance
    Return 0
End Function
Function GameInputMotionEventProcessorAPI5__sset_instance%(v%)
    GameInputMotionEventProcessorAPI5__clinit()
    GameInputMotionEventProcessorAPI5__sv_instance = v
    Return v
    Return 0
End Function
Function GameInputMotionEventProcessorAPI5__clinit%()
    If (GameInputMotionEventProcessorAPI5__sinit <> 0) Then
        Return 0
    EndIf
    GameInputMotionEventProcessorAPI5__sinit = 1
    BaseGameInputMotionEventProcessor__clinit()
    GameInputMotionEventProcessorAPI5__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function GameInputMotionEventProcessorAPI5__initFields%(this%)
    GameInputMotionEventProcessorAPI5__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMotionEventProcessorAPI5__uset_displayInfo(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMotionEventProcessorAPI5__s_getInstance_0%()
    GameInputMotionEventProcessorAPI5__clinit()
    If (GameInputMotionEventProcessorAPI5__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        GameInputMotionEventProcessorAPI5__sset_instance(GameInputMotionEventProcessorAPI5__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return GameInputMotionEventProcessorAPI5__sget_instance()
    Return 0
    Return 0
End Function
Function GameInputMotionEventProcessorAPI5__init_0%(this%)
    Local l_size%, l_index%, jfirst_N69629%
    BaseGameInputMotionEventProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMotionEventProcessorAPI5__initFields(this)
    l_size = jgetf_MAX_POINTERS(GameInputMotionInfoAPI5__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMotionEventProcessorAPI5__uset_motionRecognizerArray(this, jr_newArray(l_size))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMotionEventProcessorAPI5__uset_TOTAL_MINUS_ONE(this, l_size)
    l_index = 0
    jfirst_N69629 = 1
    Repeat
        If (Not jfirst_N69629) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69629 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(GameInputMotionEventProcessorAPI5__uget_motionRecognizerArray(this), l_index, AllMotionRecognizer__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMotionEventProcessorAPI5__new_0%()
    Local this%
    GameInputMotionEventProcessorAPI5__clinit()
    this = jnew(jcid_GameInputMotionEventProcessorAPI5, jsize_GameInputMotionEventProcessorAPI5)
    GameInputMotionEventProcessorAPI5__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameInputMotionEventProcessorAPI5__m_isValid_1__pI%(this%, p_pointerId%)
    Local l_pointerId%, l_message%
    l_pointerId = p_pointerId
    If (l_pointerId > GameInputMotionEventProcessorAPI5__uget_TOTAL_MINUS_ONE(this)) Then
        l_message = jr_str(jls_d175c01610f47e9f)
        ForcedLogUtil__s_log_2__hSO(jr_concat(l_message, jr_strOfLong(l_pointerId)), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function
Function GameInputMotionEventProcessorAPI5__m_process_1__pO%(this%, p_motionEvent%)
    Local l_motionEvent%, l_action%, l_total%, l_message%, l_totalMinusOne%, l_pointerIndex%
    Local jfirst_N71572%, l_pointerId%, l_scalableListener%, l_x%, l_y%, jt_0%, jfirst_N70985%
    Local jfirst_N70406%, jt_1%, l_e%
    l_motionEvent = p_motionEvent
    Repeat
        l_action = jm_getAction_0(l_motionEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_total = jr_alen(GameInputMotionEventProcessorAPI5__uget_motionRecognizerArray(this))
        If (l_total > jm_getPointerCount_0(l_motionEvent)) Then
            l_total = jm_getPointerCount_0(l_motionEvent)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            l_message = jr_str(jls_a79485d406380543)
            ForcedLogUtil__s_log_2__hSO(jr_concat(l_message, jr_strOf(jm_getPointerCount_0(l_motionEvent))), this)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_totalMinusOne = (l_total - 1)
        If (l_action = MotionEvent__sget_ACTION_DOWN()) Then
            l_pointerIndex = l_totalMinusOne
            jfirst_N71572 = 1
            Repeat
                If (Not jfirst_N71572) Then
                    l_pointerIndex = (l_pointerIndex - 1)
                EndIf
                jfirst_N71572 = 0
                If (Not (l_pointerIndex >= 0)) Then
                    Exit
                EndIf
                l_pointerId = jm_getPointerId_1__hI(l_motionEvent, l_pointerIndex)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_isValid_1__hI(this, l_pointerId) <> 0) Then
                    l_scalableListener = jm_getScalableListener_0(GameInputMotionEventProcessorAPI5__uget_displayInfo(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_x = (jd((jf(((jm_getX_1__hI(l_motionEvent, l_pointerIndex) - jm_getLeft_0(GameInputMotionEventProcessorAPI5__uget_displayInfo(this))))) / jf(jm_getRatio_1__hD(l_scalableListener, jm_getRatio_0(GameInputMotionEventProcessorAPI5__uget_displayInfo(this)))))))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_y = (jd((jf(((jm_getY_1__hI(l_motionEvent, l_pointerIndex) - jm_getTop_0(GameInputMotionEventProcessorAPI5__uget_displayInfo(this))))) / jf(jm_getRatio_1__hD(l_scalableListener, jm_getRatio_0(GameInputMotionEventProcessorAPI5__uget_displayInfo(this)))))))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_processStartMotionEvent_4__hIIUI(jr_aget(GameInputMotionEventProcessorAPI5__uget_motionRecognizerArray(this), l_pointerId), l_x, l_y, jm_getDeviceId_0(l_motionEvent), 0)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jt_0 = (l_action = MotionEvent__sget_ACTION_UP())
            If Not jt_0 Then
                jt_0 = (l_action = MotionEvent__sget_ACTION_CANCEL())
            EndIf
            If jt_0 Then
                l_pointerIndex = l_totalMinusOne
                jfirst_N70985 = 1
                Repeat
                    If (Not jfirst_N70985) Then
                        l_pointerIndex = (l_pointerIndex - 1)
                    EndIf
                    jfirst_N70985 = 0
                    If (Not (l_pointerIndex >= 0)) Then
                        Exit
                    EndIf
                    l_pointerId = jm_getPointerId_1__hI(l_motionEvent, l_pointerIndex)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_isValid_1__hI(this, l_pointerId) <> 0) Then
                        l_scalableListener = jm_getScalableListener_0(GameInputMotionEventProcessorAPI5__uget_displayInfo(this))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        l_x = (jd((jf(((jm_getX_1__hI(l_motionEvent, l_pointerIndex) - jm_getLeft_0(GameInputMotionEventProcessorAPI5__uget_displayInfo(this))))) / jf(jm_getRatio_1__hD(l_scalableListener, jm_getRatio_0(GameInputMotionEventProcessorAPI5__uget_displayInfo(this)))))))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        l_y = (jd((jf(((jm_getY_1__hI(l_motionEvent, l_pointerIndex) - jm_getTop_0(GameInputMotionEventProcessorAPI5__uget_displayInfo(this))))) / jf(jm_getRatio_1__hD(l_scalableListener, jm_getRatio_0(GameInputMotionEventProcessorAPI5__uget_displayInfo(this)))))))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_processEndMotionEvent_4__hIIUI(jr_aget(GameInputMotionEventProcessorAPI5__uget_motionRecognizerArray(this), l_pointerId), l_x, l_y, jm_getDeviceId_0(l_motionEvent), 0)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                Forever
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_action = MotionEvent__sget_ACTION_MOVE()) Then
                l_pointerIndex = l_totalMinusOne
                jfirst_N70406 = 1
                Repeat
                    If (Not jfirst_N70406) Then
                        l_pointerIndex = (l_pointerIndex - 1)
                    EndIf
                    jfirst_N70406 = 0
                    If (Not (l_pointerIndex >= 0)) Then
                        Exit
                    EndIf
                    l_pointerId = jm_getPointerId_1__hI(l_motionEvent, l_pointerIndex)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_isValid_1__hI(this, l_pointerId) <> 0) Then
                        l_scalableListener = jm_getScalableListener_0(GameInputMotionEventProcessorAPI5__uget_displayInfo(this))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        l_x = (jd((jf(((jm_getX_1__hI(l_motionEvent, l_pointerIndex) - jm_getLeft_0(GameInputMotionEventProcessorAPI5__uget_displayInfo(this))))) / jf(jm_getRatio_1__hD(l_scalableListener, jm_getRatio_0(GameInputMotionEventProcessorAPI5__uget_displayInfo(this)))))))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        l_y = (jd((jf(((jm_getY_1__hI(l_motionEvent, l_pointerIndex) - jm_getTop_0(GameInputMotionEventProcessorAPI5__uget_displayInfo(this))))) / jf(jm_getRatio_1__hD(l_scalableListener, jm_getRatio_0(GameInputMotionEventProcessorAPI5__uget_displayInfo(this)))))))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_processDraggedMotionEvent_4__hIIUI(jr_aget(GameInputMotionEventProcessorAPI5__uget_motionRecognizerArray(this), l_pointerId), l_x, l_y, jm_getDeviceId_0(l_motionEvent), 0)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                Forever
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
        jm_put_4__hSOSU(GameInputMotionEventProcessorAPI5__uget_logUtil(this), jgetf_EXCEPTION(GameInputMotionEventProcessorAPI5__uget_commonStrings(this)), this, jgetf_PROCESS(GameInputMotionEventProcessorAPI5__uget_commonStrings(this)), l_e)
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
; jstr jls_a79485d406380543 "Log that Android has more pointers than I have expected so increase it motionEvent.getPointerCount(): "
; jstr jls_d175c01610f47e9f "Log that the pointer Ids are not what would be expected or Android has more than what I set my stuff to support pointerId: "

