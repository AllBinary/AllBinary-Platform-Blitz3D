; jpackage org.allbinary.game.layer.building
; jclass SimulatedBuildingPropertiesFactory extends BuildingPropertiesFactory
Global SimulatedBuildingPropertiesFactory__sinit% = 0
Global SimulatedBuildingPropertiesFactory__sv_instanceC% = 0
Function SimulatedBuildingPropertiesFactory__sget_instanceC%()
    SimulatedBuildingPropertiesFactory__clinit()
    Return SimulatedBuildingPropertiesFactory__sv_instanceC
    Return 0
End Function
Function SimulatedBuildingPropertiesFactory__sset_instanceC%(v%)
    SimulatedBuildingPropertiesFactory__clinit()
    SimulatedBuildingPropertiesFactory__sv_instanceC = v
    Return v
    Return 0
End Function
Function SimulatedBuildingPropertiesFactory__clinit%()
    If (SimulatedBuildingPropertiesFactory__sinit <> 0) Then
        Return 0
    EndIf
    SimulatedBuildingPropertiesFactory__sinit = 1
    BuildingPropertiesFactory__clinit()
    SimulatedBuildingPropertiesFactory__sv_instanceC = SimulatedBuildingPropertiesFactory__new_0()
    Return 0
    Return 0
End Function
Function SimulatedBuildingPropertiesFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function SimulatedBuildingPropertiesFactory__init_0%(this%)
    BuildingPropertiesFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SimulatedBuildingPropertiesFactory__initFields(this)
    Return 0
End Function
Function SimulatedBuildingPropertiesFactory__new_0%()
    Local this%
    SimulatedBuildingPropertiesFactory__clinit()
    this = jnew(jcid_SimulatedBuildingPropertiesFactory, jsize_SimulatedBuildingPropertiesFactory)
    SimulatedBuildingPropertiesFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SimulatedBuildingPropertiesFactory__s_getInstance_0%()
    SimulatedBuildingPropertiesFactory__clinit()
    Return SimulatedBuildingPropertiesFactory__sget_instanceC()
    Return 0
    Return 0
End Function
Function SimulatedBuildingPropertiesFactory__m_getEfficiencyPerLevel_1__pO%(this%, p_buildingLayer%)
    Local l_buildingLayer%
    l_buildingLayer = p_buildingLayer
    Return 0
    Return 0
    Return 0
End Function
Function SimulatedBuildingPropertiesFactory__m_getDamageFloaters_1__pO%(this%, p_buildingLayer%)
    Local l_buildingLayer%, l_damageFloaters%
    l_buildingLayer = p_buildingLayer
    l_damageFloaters = DamageFloaters__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimulatedBuildingPropertiesFactory__uset_damageFloatersPaintableInterface(this, l_damageFloaters)
    Return l_damageFloaters
    Return 0
    Return 0
End Function
Function SimulatedBuildingPropertiesFactory__m_getHealthBar_1__pO%(this%, p_buildingLayer%)
    Local l_buildingLayer%
    l_buildingLayer = p_buildingLayer
    Return NullPaintable__s_getInstance_0()
    Return 0
    Return 0
End Function
Function SimulatedBuildingPropertiesFactory__m_getHashtable_0%(this%)
    Return jgetf_NULL_TABLE(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function SimulatedBuildingPropertiesFactory__m_getTrackingEvent_1__pO%(this%, p_buildingLayer%)
    Local l_buildingLayer%
    l_buildingLayer = p_buildingLayer
    Return TrackingEvent__new_1(TrackingEventHandler__s_getInstance_0())
    Return 0
    Return 0
End Function

