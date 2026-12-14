; jpackage org.allbinary.bounds.event
; jclass BoundsChangeEventHandler extends BasicEventHandler
Global BoundsChangeEventHandler__sinit% = 0
Global BoundsChangeEventHandler__sv_SINGLETON% = 0
Function BoundsChangeEventHandler__sget_SINGLETON%()
    BoundsChangeEventHandler__clinit()
    Return BoundsChangeEventHandler__sv_SINGLETON
    Return 0
End Function
Function BoundsChangeEventHandler__sset_SINGLETON%(v%)
    BoundsChangeEventHandler__clinit()
    BoundsChangeEventHandler__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function BoundsChangeEventHandler__clinit%()
    If (BoundsChangeEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    BoundsChangeEventHandler__sinit = 1
    BasicEventHandler__clinit()
    BoundsChangeEventHandler__sv_SINGLETON = BoundsChangeEventHandler__new_0()
    Return 0
    Return 0
End Function
Function BoundsChangeEventHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function BoundsChangeEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BoundsChangeEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function BoundsChangeEventHandler__new_0%()
    Local this%
    BoundsChangeEventHandler__clinit()
    this = jnew(jcid_BoundsChangeEventHandler, jsize_BoundsChangeEventHandler)
    BoundsChangeEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BoundsChangeEventHandler__s_getInstance_0%()
    BoundsChangeEventHandler__clinit()
    Return BoundsChangeEventHandler__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function BoundsChangeEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_boundsChangeEventListener%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_boundsChangeEventListener = l_eventListenerInterface
    jm_onBoundsChangeEvent_1__hO__xBoundsChangeEvent(l_boundsChangeEventListener, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

