; jpackage org.allbinary.game.layer
; jclass VehicleFrictionProperties extends FrictionProperties
; jfield VehicleFrictionProperties TIRE_FRICTION_NOMINATOR BRAKE_FRICTION_NOMINATOR AIR_FRICTION_NOMINATOR CRASH_FRICTION_NOMINATOR
Global VehicleFrictionProperties__sinit% = 0
Function VehicleFrictionProperties__clinit%()
    If (VehicleFrictionProperties__sinit <> 0) Then
        Return 0
    EndIf
    VehicleFrictionProperties__sinit = 1
    FrictionProperties__clinit()
    Return 0
    Return 0
End Function
Function VehicleFrictionProperties__initFields%(this%)
    Return 0
    Return 0
End Function
Function VehicleFrictionProperties__init_4%(this%, p_tireFriction%, p_brakeFriction%, p_airFriction%, p_crashFriction%)
    Local l_tireFriction%, l_brakeFriction%, l_airFriction%, l_crashFriction%
    l_tireFriction = p_tireFriction
    l_brakeFriction = p_brakeFriction
    l_airFriction = p_airFriction
    l_crashFriction = p_crashFriction
    FrictionProperties__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VehicleFrictionProperties__initFields(this)
    VehicleFrictionProperties__uset_TIRE_FRICTION_NOMINATOR(this, (FrictionData__s_getFrictionDenominator_0() - l_tireFriction))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VehicleFrictionProperties__uset_BRAKE_FRICTION_NOMINATOR(this, (FrictionData__s_getFrictionDenominator_0() - l_brakeFriction))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VehicleFrictionProperties__uset_AIR_FRICTION_NOMINATOR(this, (FrictionData__s_getFrictionDenominator_0() - l_airFriction))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VehicleFrictionProperties__uset_CRASH_FRICTION_NOMINATOR(this, (FrictionData__s_getFrictionDenominator_0() - l_crashFriction))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VehicleFrictionProperties__new_4%(p_tireFriction%, p_brakeFriction%, p_airFriction%, p_crashFriction%)
    Local this%
    VehicleFrictionProperties__clinit()
    this = jnew(jcid_VehicleFrictionProperties, jsize_VehicleFrictionProperties)
    VehicleFrictionProperties__init_4(this, p_tireFriction, p_brakeFriction, p_airFriction, p_crashFriction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VehicleFrictionProperties__m_getTireFrictionNominator_0%(this%)
    Return VehicleFrictionProperties__uget_TIRE_FRICTION_NOMINATOR(this)
    Return 0
    Return 0
End Function
Function VehicleFrictionProperties__m_getBrakeFrictionNominator_0%(this%)
    Return VehicleFrictionProperties__uget_BRAKE_FRICTION_NOMINATOR(this)
    Return 0
    Return 0
End Function
Function VehicleFrictionProperties__m_getAirFrictionNominator_0%(this%)
    Return VehicleFrictionProperties__uget_AIR_FRICTION_NOMINATOR(this)
    Return 0
    Return 0
End Function
Function VehicleFrictionProperties__m_getCrashFrictionNominator_0%(this%)
    Return VehicleFrictionProperties__uget_CRASH_FRICTION_NOMINATOR(this)
    Return 0
    Return 0
End Function

