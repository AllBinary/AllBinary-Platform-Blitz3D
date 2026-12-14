; jpackage org.allbinary.input.motion.gesture.observer
; jclass MovedMotionGesturesHandler extends BasicEventHandler
Global MovedMotionGesturesHandler__sinit% = 0
Global MovedMotionGesturesHandler__sv_SINGLETON% = 0
Function MovedMotionGesturesHandler__sget_SINGLETON%()
    MovedMotionGesturesHandler__clinit()
    Return MovedMotionGesturesHandler__sv_SINGLETON
    Return 0
End Function
Function MovedMotionGesturesHandler__sset_SINGLETON%(v%)
    MovedMotionGesturesHandler__clinit()
    MovedMotionGesturesHandler__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function MovedMotionGesturesHandler__clinit%()
    If (MovedMotionGesturesHandler__sinit <> 0) Then
        Return 0
    EndIf
    MovedMotionGesturesHandler__sinit = 1
    BasicEventHandler__clinit()
    MovedMotionGesturesHandler__sv_SINGLETON = MovedMotionGesturesHandler__new_0()
    Return 0
    Return 0
End Function
Function MovedMotionGesturesHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function MovedMotionGesturesHandler__s_getInstance_0%()
    MovedMotionGesturesHandler__clinit()
    Return MovedMotionGesturesHandler__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function MovedMotionGesturesHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MovedMotionGesturesHandler__initFields(this)
    Return 0
    Return 0
End Function
Function MovedMotionGesturesHandler__new_0%()
    Local this%
    MovedMotionGesturesHandler__clinit()
    this = jnew(jcid_MovedMotionGesturesHandler, jsize_MovedMotionGesturesHandler)
    MovedMotionGesturesHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MovedMotionGesturesHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_baseMotionGestureEventListener%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_baseMotionGestureEventListener = l_eventListenerInterface
    jm_onMotionGestureEvent_1__hO__xMotionGestureEvent(l_baseMotionGestureEventListener, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

