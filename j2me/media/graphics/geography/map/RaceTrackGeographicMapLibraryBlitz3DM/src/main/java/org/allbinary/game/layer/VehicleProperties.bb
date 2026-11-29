; jpackage org.allbinary.game.layer
; jclass VehicleProperties extends Object
; jfield VehicleProperties velocityProperties vehicleFrictionProperties
Global VehicleProperties__sinit% = 0
Function VehicleProperties__clinit%()
    If (VehicleProperties__sinit <> 0) Then
        Return 0
    EndIf
    VehicleProperties__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function VehicleProperties__initFields%(this%)
    Return 0
    Return 0
End Function
Function VehicleProperties__init_2%(this%, p_velocityProperties%, p_vehicleFrictionProperties%)
    Local l_velocityProperties%, l_vehicleFrictionProperties%
    l_velocityProperties = p_velocityProperties
    l_vehicleFrictionProperties = p_vehicleFrictionProperties
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VehicleProperties__initFields(this)
    VehicleProperties__uset_velocityProperties(this, l_velocityProperties)
    VehicleProperties__uset_vehicleFrictionProperties(this, l_vehicleFrictionProperties)
    Return 0
    Return 0
End Function
Function VehicleProperties__new_2%(p_velocityProperties%, p_vehicleFrictionProperties%)
    Local this%
    VehicleProperties__clinit()
    this = jnew(jcid_VehicleProperties, jsize_VehicleProperties)
    VehicleProperties__init_2(this, p_velocityProperties, p_vehicleFrictionProperties)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VehicleProperties__m_getVehicleFrictionProperties_0%(this%)
    Return VehicleProperties__uget_vehicleFrictionProperties(this)
    Return 0
    Return 0
End Function
Function VehicleProperties__m_setVehicleFrictionProperties_1__pO%(this%, p_vehicleFrictionProperties%)
    Local l_vehicleFrictionProperties%
    l_vehicleFrictionProperties = p_vehicleFrictionProperties
    VehicleProperties__uset_vehicleFrictionProperties(this, l_vehicleFrictionProperties)
    Return 0
    Return 0
End Function
Function VehicleProperties__m_getVelocityProperties_0%(this%)
    Return VehicleProperties__uget_velocityProperties(this)
    Return 0
    Return 0
End Function

