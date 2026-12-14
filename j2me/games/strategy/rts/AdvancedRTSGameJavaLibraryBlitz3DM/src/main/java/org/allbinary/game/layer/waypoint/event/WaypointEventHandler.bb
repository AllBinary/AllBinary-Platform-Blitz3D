; jpackage org.allbinary.game.layer.waypoint.event
; jclass WaypointEventHandler extends BasicEventHandler
Global WaypointEventHandler__sinit% = 0
Function WaypointEventHandler__clinit%()
    If (WaypointEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    WaypointEventHandler__sinit = 1
    BasicEventHandler__clinit()
    Return 0
    Return 0
End Function
Function WaypointEventHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function WaypointEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function WaypointEventHandler__new_0%()
    Local this%
    WaypointEventHandler__clinit()
    this = jnew(jcid_WaypointEventHandler, jsize_WaypointEventHandler)
    WaypointEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WaypointEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_waypointEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_waypointEventListenerInterface = (l_eventListenerInterface)
    jm_onWaypointEvent_1__hO__xRTSLayerEvent(l_waypointEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

