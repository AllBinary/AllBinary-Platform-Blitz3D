; jpackage org.allbinary.game.layer
; jclass CollidableVehicleBehavior extends CollidableDestroyableDamageableBehavior
; jfield CollidableVehicleBehavior totalImpactVelocity halfImpactVelocityX halfImpactVelocityY
Global CollidableVehicleBehavior__sinit% = 0
Function CollidableVehicleBehavior__clinit%()
    If (CollidableVehicleBehavior__sinit <> 0) Then
        Return 0
    EndIf
    CollidableVehicleBehavior__sinit = 1
    CollidableDestroyableDamageableBehavior__clinit()
    Return 0
    Return 0
End Function
Function CollidableVehicleBehavior__initFields%(this%)
    CollidableVehicleBehavior__uset_totalImpactVelocity(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableVehicleBehavior__init_1%(this%, p_collidable%)
    Local l_collidable%
    l_collidable = p_collidable
    CollidableDestroyableDamageableBehavior__init_1(this, l_collidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableVehicleBehavior__initFields(this)
    Return 0
    Return 0
End Function
Function CollidableVehicleBehavior__new_1%(p_collidable%)
    Local this%
    CollidableVehicleBehavior__clinit()
    this = jnew(jcid_CollidableVehicleBehavior, jsize_CollidableVehicleBehavior)
    CollidableVehicleBehavior__init_1(this, p_collidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollidableVehicleBehavior__m_collide_2__pOO%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%, l_collisionTypeFactory%, l_collisionType%
    Local l_collidableDestroyableDamageableLayer%
    l_ownerLayer = p_ownerLayer
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    l_collisionTypeFactory = CollisionTypeFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_collisionType = jm_getCollisionTypeWith_1__hO__xCollidableCompositeLayer(jm_getCollidableInferface_0(l_collidableInterfaceCompositeInterface), l_ownerLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_collisionType = jgetf_PICKUP(l_collisionTypeFactory)) Then
        l_collidableDestroyableDamageableLayer = (l_ownerLayer)
        jm_doPickupLayer_1__hO__xPickedUpLayerInterface(jm_getPickupBehavior_0(l_collidableDestroyableDamageableLayer), l_collidableInterfaceCompositeInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_collisionType = jgetf_COLLISION(l_collisionTypeFactory)) Then
        CollidableDestroyableDamageableBehavior__m_collide_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer(this, l_ownerLayer, l_collidableInterfaceCompositeInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_collideVehicle_2__hOO__xCollidableCompositeLayer_VehiclePropertiesCompositeInterface(this, l_ownerLayer, l_collidableInterfaceCompositeInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CollidableVehicleBehavior__m_collideInterface_2__pOO%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%
    l_ownerLayer = p_ownerLayer
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    ForcedLogUtil__s_log_2__hSO(jr_str(jls_315068d5406a39db), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableVehicleBehavior__m_collideVehicle_2__pOO%(this%, p_ownerLayer%, p_vehiclePropertiesCompositeInterface%)
    Local l_ownerLayer%, l_vehiclePropertiesCompositeInterface%, l_ownerVehicleLayerInterface%
    Local l_ownerVehicleProperties%, l_vehicleProperties%, l_impactVelocityX%, l_impactVelocityY%
    l_ownerLayer = p_ownerLayer
    l_vehiclePropertiesCompositeInterface = p_vehiclePropertiesCompositeInterface
    l_ownerVehicleLayerInterface = (l_ownerLayer)
    l_ownerVehicleProperties = jm_getVehicleProperties_0(l_ownerVehicleLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vehicleProperties = jm_getVehicleProperties_0(l_vehiclePropertiesCompositeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_impactVelocityX = (jm_getUnscaled_0(jm_getVelocityXBasicDecimalP_0(jm_getVelocityProperties_0(l_ownerVehicleProperties))) - jm_getUnscaled_0(jm_getVelocityXBasicDecimalP_0(jm_getVelocityProperties_0(l_vehicleProperties))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_impactVelocityY = (jm_getUnscaled_0(jm_getVelocityYBasicDecimalP_0(jm_getVelocityProperties_0(l_ownerVehicleProperties))) - jm_getUnscaled_0(jm_getVelocityYBasicDecimalP_0(jm_getVelocityProperties_0(l_vehicleProperties))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_impactVelocityX <> 0) Then
        CollidableVehicleBehavior__uset_halfImpactVelocityX(this, (jlshr(l_impactVelocityX, 1)))
        jm_addlong_1__hL(jm_getVelocityXBasicDecimalP_0(jm_getVelocityProperties_0(l_ownerVehicleProperties)), CollidableVehicleBehavior__uget_halfImpactVelocityX(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addlong_1__hL(jm_getVelocityXBasicDecimalP_0(jm_getVelocityProperties_0(l_vehicleProperties)), CollidableVehicleBehavior__uget_halfImpactVelocityX(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
    EndIf
    If (l_impactVelocityY <> 0) Then
        CollidableVehicleBehavior__uset_halfImpactVelocityY(this, (jlshr(l_impactVelocityY, 1)))
        jm_addlong_1__hL(jm_getVelocityYBasicDecimalP_0(jm_getVelocityProperties_0(l_ownerVehicleProperties)), CollidableVehicleBehavior__uget_halfImpactVelocityY(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addlong_1__hL(jm_getVelocityXBasicDecimalP_0(jm_getVelocityProperties_0(l_vehicleProperties)), CollidableVehicleBehavior__uget_halfImpactVelocityY(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
    EndIf
    jm_collideFriction_1__hO__xVehiclePropertiesCompositeInterface(this, l_ownerVehicleLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_collideFriction_1__hO__xVehiclePropertiesCompositeInterface(this, l_vehiclePropertiesCompositeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableVehicleBehavior__uset_totalImpactVelocity(this, (l_impactVelocityX + l_impactVelocityY))
    Return 0
    Return 0
End Function
Function CollidableVehicleBehavior__m_collideFriction_1__pO%(this%, p_vehiclePropertiesCompositeInterface%)
    Local l_vehiclePropertiesCompositeInterface%, l_vehicleFrictionProperties%
    l_vehiclePropertiesCompositeInterface = p_vehiclePropertiesCompositeInterface
    l_vehicleFrictionProperties = jm_getVehicleFrictionProperties_0(jm_getVehicleProperties_0(l_vehiclePropertiesCompositeInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_friction_2__hUI(jm_getVehicleFrictionProperties_0(jm_getVehicleProperties_0(l_vehiclePropertiesCompositeInterface)), jm_getVelocityProperties_0(jm_getVehicleProperties_0(l_vehiclePropertiesCompositeInterface)), jm_getCrashFrictionNominator_0(l_vehicleFrictionProperties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_315068d5406a39db "Don't Use Interface Version It Is Slower"

