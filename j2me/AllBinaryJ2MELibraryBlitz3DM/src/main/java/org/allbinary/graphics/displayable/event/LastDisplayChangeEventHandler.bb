; jpackage org.allbinary.graphics.displayable.event
; jclass LastDisplayChangeEventHandler extends BasicEventHandler
Global LastDisplayChangeEventHandler__sinit% = 0
Global LastDisplayChangeEventHandler__sv_SINGLETON% = 0
Function LastDisplayChangeEventHandler__sget_SINGLETON%()
    LastDisplayChangeEventHandler__clinit()
    Return LastDisplayChangeEventHandler__sv_SINGLETON
    Return 0
End Function
Function LastDisplayChangeEventHandler__sset_SINGLETON%(v%)
    LastDisplayChangeEventHandler__clinit()
    LastDisplayChangeEventHandler__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function LastDisplayChangeEventHandler__clinit%()
    If (LastDisplayChangeEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    LastDisplayChangeEventHandler__sinit = 1
    BasicEventHandler__clinit()
    LastDisplayChangeEventHandler__sv_SINGLETON = LastDisplayChangeEventHandler__new_0()
    Return 0
    Return 0
End Function
Function LastDisplayChangeEventHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function LastDisplayChangeEventHandler__s_getInstance_0%()
    LastDisplayChangeEventHandler__clinit()
    Return LastDisplayChangeEventHandler__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function LastDisplayChangeEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LastDisplayChangeEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function LastDisplayChangeEventHandler__new_0%()
    Local this%
    LastDisplayChangeEventHandler__clinit()
    this = jnew(jcid_LastDisplayChangeEventHandler, jsize_LastDisplayChangeEventHandler)
    LastDisplayChangeEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LastDisplayChangeEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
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

