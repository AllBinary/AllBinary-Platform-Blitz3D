; jpackage org.allbinary.game.tracking
; jclass TrackingEventHandler extends BasicEventHandler
Global TrackingEventHandler__sinit% = 0
Global TrackingEventHandler__sv_instance% = 0
Function TrackingEventHandler__sget_instance%()
    TrackingEventHandler__clinit()
    Return TrackingEventHandler__sv_instance
    Return 0
End Function
Function TrackingEventHandler__sset_instance%(v%)
    TrackingEventHandler__clinit()
    TrackingEventHandler__sv_instance = v
    Return v
    Return 0
End Function
Function TrackingEventHandler__clinit%()
    If (TrackingEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    TrackingEventHandler__sinit = 1
    BasicEventHandler__clinit()
    TrackingEventHandler__sv_instance = TrackingEventHandler__new_0()
    Return 0
    Return 0
End Function
Function TrackingEventHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function TrackingEventHandler__s_getInstance_0%()
    TrackingEventHandler__clinit()
    Return TrackingEventHandler__sget_instance()
    Return 0
    Return 0
End Function
Function TrackingEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TrackingEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function TrackingEventHandler__new_0%()
    Local this%
    TrackingEventHandler__clinit()
    this = jnew(jcid_TrackingEventHandler, jsize_TrackingEventHandler)
    TrackingEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TrackingEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_trackingEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_trackingEventListenerInterface = l_eventListenerInterface
    jm_onMovement_1__hO__xTrackingEvent(l_trackingEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

