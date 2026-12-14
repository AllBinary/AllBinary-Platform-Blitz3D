; jpackage org.allbinary.input.motion.gesture.observer
; jclass BasicMotionGesturesHandler extends BasicEventHandler
Global BasicMotionGesturesHandler__sinit% = 0
Global BasicMotionGesturesHandler__sv_SINGLETON% = 0
Function BasicMotionGesturesHandler__sget_SINGLETON%()
    BasicMotionGesturesHandler__clinit()
    Return BasicMotionGesturesHandler__sv_SINGLETON
    Return 0
End Function
Function BasicMotionGesturesHandler__sset_SINGLETON%(v%)
    BasicMotionGesturesHandler__clinit()
    BasicMotionGesturesHandler__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function BasicMotionGesturesHandler__clinit%()
    If (BasicMotionGesturesHandler__sinit <> 0) Then
        Return 0
    EndIf
    BasicMotionGesturesHandler__sinit = 1
    BasicEventHandler__clinit()
    BasicMotionGesturesHandler__sv_SINGLETON = BasicMotionGesturesHandler__new_0()
    Return 0
    Return 0
End Function
Function BasicMotionGesturesHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicMotionGesturesHandler__s_getInstance_0%()
    BasicMotionGesturesHandler__clinit()
    Return BasicMotionGesturesHandler__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function BasicMotionGesturesHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicMotionGesturesHandler__initFields(this)
    Return 0
    Return 0
End Function
Function BasicMotionGesturesHandler__new_0%()
    Local this%
    BasicMotionGesturesHandler__clinit()
    this = jnew(jcid_BasicMotionGesturesHandler, jsize_BasicMotionGesturesHandler)
    BasicMotionGesturesHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicMotionGesturesHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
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

