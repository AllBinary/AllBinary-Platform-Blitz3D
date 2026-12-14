; jpackage org.allbinary.input.motion.gesture.observer
; jclass ScrolledMotionGesturesHandler extends BasicEventHandler
Global ScrolledMotionGesturesHandler__sinit% = 0
Global ScrolledMotionGesturesHandler__sv_SINGLETON% = 0
Function ScrolledMotionGesturesHandler__sget_SINGLETON%()
    ScrolledMotionGesturesHandler__clinit()
    Return ScrolledMotionGesturesHandler__sv_SINGLETON
    Return 0
End Function
Function ScrolledMotionGesturesHandler__sset_SINGLETON%(v%)
    ScrolledMotionGesturesHandler__clinit()
    ScrolledMotionGesturesHandler__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function ScrolledMotionGesturesHandler__clinit%()
    If (ScrolledMotionGesturesHandler__sinit <> 0) Then
        Return 0
    EndIf
    ScrolledMotionGesturesHandler__sinit = 1
    BasicEventHandler__clinit()
    ScrolledMotionGesturesHandler__sv_SINGLETON = ScrolledMotionGesturesHandler__new_0()
    Return 0
    Return 0
End Function
Function ScrolledMotionGesturesHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScrolledMotionGesturesHandler__s_getInstance_0%()
    ScrolledMotionGesturesHandler__clinit()
    Return ScrolledMotionGesturesHandler__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function ScrolledMotionGesturesHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrolledMotionGesturesHandler__initFields(this)
    Return 0
    Return 0
End Function
Function ScrolledMotionGesturesHandler__new_0%()
    Local this%
    ScrolledMotionGesturesHandler__clinit()
    this = jnew(jcid_ScrolledMotionGesturesHandler, jsize_ScrolledMotionGesturesHandler)
    ScrolledMotionGesturesHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScrolledMotionGesturesHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_baseMotionGestureEventListener%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_baseMotionGestureEventListener = l_eventListenerInterface
    jm_onScrolledMotionGestureEvent_1__hO__xMotionGestureEvent(l_baseMotionGestureEventListener, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

