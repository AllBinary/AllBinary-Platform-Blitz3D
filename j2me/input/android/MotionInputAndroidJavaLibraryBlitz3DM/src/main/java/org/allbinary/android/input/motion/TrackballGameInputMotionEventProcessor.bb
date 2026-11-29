; jpackage org.allbinary.android.input.motion
; jclass TrackballGameInputMotionEventProcessor extends MotionEventProcessor
; jfield TrackballGameInputMotionEventProcessor logUtil listener commonStrings
Global TrackballGameInputMotionEventProcessor__sinit% = 0
Global TrackballGameInputMotionEventProcessor__sv_PROCESSOR% = 0
Function TrackballGameInputMotionEventProcessor__sget_PROCESSOR%()
    TrackballGameInputMotionEventProcessor__clinit()
    Return TrackballGameInputMotionEventProcessor__sv_PROCESSOR
    Return 0
End Function
Function TrackballGameInputMotionEventProcessor__sset_PROCESSOR%(v%)
    TrackballGameInputMotionEventProcessor__clinit()
    TrackballGameInputMotionEventProcessor__sv_PROCESSOR = v
    Return v
    Return 0
End Function
Function TrackballGameInputMotionEventProcessor__clinit%()
    If (TrackballGameInputMotionEventProcessor__sinit <> 0) Then
        Return 0
    EndIf
    TrackballGameInputMotionEventProcessor__sinit = 1
    MotionEventProcessor__clinit()
    TrackballGameInputMotionEventProcessor__sv_PROCESSOR = TrackballGameInputMotionEventProcessor__new_0()
    Return 0
    Return 0
End Function
Function TrackballGameInputMotionEventProcessor__initFields%(this%)
    TrackballGameInputMotionEventProcessor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TrackballGameInputMotionEventProcessor__uset_listener(this, SingleKeyPressGameKeyFromMotionGestureEventListener__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TrackballGameInputMotionEventProcessor__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TrackballGameInputMotionEventProcessor__s_getInstance_0%()
    TrackballGameInputMotionEventProcessor__clinit()
    Return TrackballGameInputMotionEventProcessor__sget_PROCESSOR()
    Return 0
    Return 0
End Function
Function TrackballGameInputMotionEventProcessor__init_0%(this%)
    MotionEventProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TrackballGameInputMotionEventProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function TrackballGameInputMotionEventProcessor__new_0%()
    Local this%
    TrackballGameInputMotionEventProcessor__clinit()
    this = jnew(jcid_TrackballGameInputMotionEventProcessor, jsize_TrackballGameInputMotionEventProcessor)
    TrackballGameInputMotionEventProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TrackballGameInputMotionEventProcessor__m_process_1__pO%(this%, p_motionEvent%)
    Local l_motionEvent%, l_x%, l_y%, jt_0%, l_e%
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
        If (jf(l_x) < jf(0)) Then
            jm_onCompleteMotionGestureInputEvent_1__hU(TrackballGameInputMotionEventProcessor__uget_listener(this), LeftTrackballInputToGameKeyEventAction__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jf(l_x) > jf(0)) Then
            jm_onCompleteMotionGestureInputEvent_1__hU(TrackballGameInputMotionEventProcessor__uget_listener(this), RightTrackballInputToGameKeyEventAction__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jf(l_y) < jf(0)) Then
            jm_onCompleteMotionGestureInputEvent_1__hU(TrackballGameInputMotionEventProcessor__uget_listener(this), UpTrackballInputToGameKeyEventAction__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jf(l_y) > jf(0)) Then
            jm_onCompleteMotionGestureInputEvent_1__hU(TrackballGameInputMotionEventProcessor__uget_listener(this), DownTrackballInputToGameKeyEventAction__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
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
        jm_put_4__hSOSU(TrackballGameInputMotionEventProcessor__uget_logUtil(this), jgetf_EXCEPTION(TrackballGameInputMotionEventProcessor__uget_commonStrings(this)), this, jgetf_PROCESS(TrackballGameInputMotionEventProcessor__uget_commonStrings(this)), l_e)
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

