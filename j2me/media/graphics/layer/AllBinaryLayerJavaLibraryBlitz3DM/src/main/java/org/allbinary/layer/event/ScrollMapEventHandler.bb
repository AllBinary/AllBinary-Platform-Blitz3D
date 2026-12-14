; jpackage org.allbinary.layer.event
; jclass ScrollMapEventHandler extends BasicEventHandler
Global ScrollMapEventHandler__sinit% = 0
Global ScrollMapEventHandler__sv_SINGLETON% = 0
Function ScrollMapEventHandler__sget_SINGLETON%()
    ScrollMapEventHandler__clinit()
    Return ScrollMapEventHandler__sv_SINGLETON
    Return 0
End Function
Function ScrollMapEventHandler__sset_SINGLETON%(v%)
    ScrollMapEventHandler__clinit()
    ScrollMapEventHandler__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function ScrollMapEventHandler__clinit%()
    If (ScrollMapEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    ScrollMapEventHandler__sinit = 1
    BasicEventHandler__clinit()
    ScrollMapEventHandler__sv_SINGLETON = ScrollMapEventHandler__new_0()
    Return 0
    Return 0
End Function
Function ScrollMapEventHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScrollMapEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollMapEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function ScrollMapEventHandler__new_0%()
    Local this%
    ScrollMapEventHandler__clinit()
    this = jnew(jcid_ScrollMapEventHandler, jsize_ScrollMapEventHandler)
    ScrollMapEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScrollMapEventHandler__s_getInstance_0%()
    ScrollMapEventHandler__clinit()
    Return ScrollMapEventHandler__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function ScrollMapEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_scrollMapEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_scrollMapEventListenerInterface = (l_eventListenerInterface)
    jm_onMoveEvent_1__hO__xScrollMapEvent(l_scrollMapEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

