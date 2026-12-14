; jpackage org.allbinary.graphics.displayable.event
; jclass DisplayChangeEventHandler extends BasicEventHandler
Global DisplayChangeEventHandler__sinit% = 0
Global DisplayChangeEventHandler__sv_SINGLETON% = 0
Function DisplayChangeEventHandler__sget_SINGLETON%()
    DisplayChangeEventHandler__clinit()
    Return DisplayChangeEventHandler__sv_SINGLETON
    Return 0
End Function
Function DisplayChangeEventHandler__sset_SINGLETON%(v%)
    DisplayChangeEventHandler__clinit()
    DisplayChangeEventHandler__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function DisplayChangeEventHandler__clinit%()
    If (DisplayChangeEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    DisplayChangeEventHandler__sinit = 1
    BasicEventHandler__clinit()
    DisplayChangeEventHandler__sv_SINGLETON = DisplayChangeEventHandler__new_0()
    Return 0
    Return 0
End Function
Function DisplayChangeEventHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function DisplayChangeEventHandler__s_getInstance_0%()
    DisplayChangeEventHandler__clinit()
    Return DisplayChangeEventHandler__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function DisplayChangeEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayChangeEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function DisplayChangeEventHandler__new_0%()
    Local this%
    DisplayChangeEventHandler__clinit()
    this = jnew(jcid_DisplayChangeEventHandler, jsize_DisplayChangeEventHandler)
    DisplayChangeEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DisplayChangeEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_displayChangeEventListener%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_displayChangeEventListener = (l_eventListenerInterface)
    jm_onDisplayChangeEvent_1__hO__xDisplayChangeEvent(l_displayChangeEventListener, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

