; jpackage org.allbinary.game.layer.building
; jclass BuildingPropertiesFactory extends Object
; jfield BuildingPropertiesFactory damageFloatersPaintableInterface
Global BuildingPropertiesFactory__sinit% = 0
Global BuildingPropertiesFactory__sv_instance% = 0
Function BuildingPropertiesFactory__sget_instance%()
    BuildingPropertiesFactory__clinit()
    Return BuildingPropertiesFactory__sv_instance
    Return 0
End Function
Function BuildingPropertiesFactory__sset_instance%(v%)
    BuildingPropertiesFactory__clinit()
    BuildingPropertiesFactory__sv_instance = v
    Return v
    Return 0
End Function
Function BuildingPropertiesFactory__clinit%()
    If (BuildingPropertiesFactory__sinit <> 0) Then
        Return 0
    EndIf
    BuildingPropertiesFactory__sinit = 1
    Object__clinit()
    BuildingPropertiesFactory__sv_instance = BuildingPropertiesFactory__new_0()
    Return 0
    Return 0
End Function
Function BuildingPropertiesFactory__initFields%(this%)
    BuildingPropertiesFactory__uset_damageFloatersPaintableInterface(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingPropertiesFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BuildingPropertiesFactory__initFields(this)
    Return 0
End Function
Function BuildingPropertiesFactory__new_0%()
    Local this%
    BuildingPropertiesFactory__clinit()
    this = jnew(jcid_BuildingPropertiesFactory, jsize_BuildingPropertiesFactory)
    BuildingPropertiesFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BuildingPropertiesFactory__s_getInstance_0%()
    BuildingPropertiesFactory__clinit()
    Return BuildingPropertiesFactory__sget_instance()
    Return 0
    Return 0
End Function
Function BuildingPropertiesFactory__m_getEfficiencyPerLevel_1__pO%(this%, p_buildingLayer%)
    Local l_buildingLayer%
    l_buildingLayer = p_buildingLayer
    Return (jidiv(10000, jm_getMaxLevel_0(l_buildingLayer)) + jirem(10000, jm_getMaxLevel_0(l_buildingLayer)))
    Return 0
    Return 0
End Function
Function BuildingPropertiesFactory__m_getDamageFloaters_1__pO%(this%, p_buildingLayer%)
    Local l_buildingLayer%, l_damageFloaters%
    l_buildingLayer = p_buildingLayer
    l_damageFloaters = DamageFloaters__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_DAMAGE_FLOATERS(GameFeatureFactory__s_getInstance_0())) <> 0) Then
        l_damageFloaters = PtsDamageFloaters__new_1(l_buildingLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
        BuildingPropertiesFactory__uset_damageFloatersPaintableInterface(this, l_damageFloaters)
    Else
        l_damageFloaters = DamageFloaters__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_damageFloaters
    Return 0
    Return 0
End Function
Function BuildingPropertiesFactory__m_getHealthBar_1__pO%(this%, p_buildingLayer%)
    Local l_buildingLayer%, l_healthBar%
    l_buildingLayer = p_buildingLayer
    l_healthBar = NullPaintable__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_HEALTH_BARS(GameFeatureFactory__s_getInstance_0())) <> 0) Then
        l_healthBar = HealthBar__new_4(l_buildingLayer, jm_getHealthInterface_0(l_buildingLayer), HealthBarTwodAnimation__new_2(l_buildingLayer, jgetf_BOTTOMLEFT(BasicHudFactory__s_getInstance_0())), ($FFFFFFFF))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_healthBar
    Return 0
    Return 0
End Function
Function BuildingPropertiesFactory__m_getHashtable_0%(this%)
    Return jm_createHashtable_0(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function BuildingPropertiesFactory__m_getTrackingEvent_1__pO%(this%, p_buildingLayer%)
    Local l_buildingLayer%
    l_buildingLayer = p_buildingLayer
    Return TrackingEvent__new_1(l_buildingLayer)
    Return 0
    Return 0
End Function

