; jpackage org.allbinary.game.layer.building.event
; jclass BuildingEventHandler extends BasicEventHandler
Global BuildingEventHandler__sinit% = 0
Global BuildingEventHandler__sv_eventHandler% = 0
Function BuildingEventHandler__sget_eventHandler%()
    BuildingEventHandler__clinit()
    Return BuildingEventHandler__sv_eventHandler
    Return 0
End Function
Function BuildingEventHandler__sset_eventHandler%(v%)
    BuildingEventHandler__clinit()
    BuildingEventHandler__sv_eventHandler = v
    Return v
    Return 0
End Function
Function BuildingEventHandler__clinit%()
    If (BuildingEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    BuildingEventHandler__sinit = 1
    BasicEventHandler__clinit()
    BuildingEventHandler__sv_eventHandler = BuildingEventHandler__new_0()
    Return 0
    Return 0
End Function
Function BuildingEventHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function BuildingEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function BuildingEventHandler__new_0%()
    Local this%
    BuildingEventHandler__clinit()
    this = jnew(jcid_BuildingEventHandler, jsize_BuildingEventHandler)
    BuildingEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BuildingEventHandler__s_getInstance_0%()
    BuildingEventHandler__clinit()
    Return BuildingEventHandler__sget_eventHandler()
    Return 0
    Return 0
End Function
Function BuildingEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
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

