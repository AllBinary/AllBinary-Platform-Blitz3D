; jpackage org.allbinary.game.layer.building.event
; jclass LocalPlayerBuildingEventHandler extends BasicEventHandler
Global LocalPlayerBuildingEventHandler__sinit% = 0
Global LocalPlayerBuildingEventHandler__sv_eventHandler% = 0
Function LocalPlayerBuildingEventHandler__sget_eventHandler%()
    LocalPlayerBuildingEventHandler__clinit()
    Return LocalPlayerBuildingEventHandler__sv_eventHandler
    Return 0
End Function
Function LocalPlayerBuildingEventHandler__sset_eventHandler%(v%)
    LocalPlayerBuildingEventHandler__clinit()
    LocalPlayerBuildingEventHandler__sv_eventHandler = v
    Return v
    Return 0
End Function
Function LocalPlayerBuildingEventHandler__clinit%()
    If (LocalPlayerBuildingEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    LocalPlayerBuildingEventHandler__sinit = 1
    BasicEventHandler__clinit()
    LocalPlayerBuildingEventHandler__sv_eventHandler = LocalPlayerBuildingEventHandler__new_0()
    Return 0
    Return 0
End Function
Function LocalPlayerBuildingEventHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function LocalPlayerBuildingEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LocalPlayerBuildingEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function LocalPlayerBuildingEventHandler__new_0%()
    Local this%
    LocalPlayerBuildingEventHandler__clinit()
    this = jnew(jcid_LocalPlayerBuildingEventHandler, jsize_LocalPlayerBuildingEventHandler)
    LocalPlayerBuildingEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LocalPlayerBuildingEventHandler__s_getInstance_0%()
    LocalPlayerBuildingEventHandler__clinit()
    Return LocalPlayerBuildingEventHandler__sget_eventHandler()
    Return 0
    Return 0
End Function
Function LocalPlayerBuildingEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_buildingEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_buildingEventListenerInterface = (l_eventListenerInterface)
    jm_onBuildingEvent_1__hO__xRTSLayerEvent(l_buildingEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

