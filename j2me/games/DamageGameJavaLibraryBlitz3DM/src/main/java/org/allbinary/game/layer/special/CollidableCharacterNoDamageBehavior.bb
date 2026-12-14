; jpackage org.allbinary.game.layer.special
; jclass CollidableCharacterNoDamageBehavior extends CollidableDestroyableDamageableBehavior
Global CollidableCharacterNoDamageBehavior__sinit% = 0
Function CollidableCharacterNoDamageBehavior__clinit%()
    If (CollidableCharacterNoDamageBehavior__sinit <> 0) Then
        Return 0
    EndIf
    CollidableCharacterNoDamageBehavior__sinit = 1
    CollidableDestroyableDamageableBehavior__clinit()
    Return 0
    Return 0
End Function
Function CollidableCharacterNoDamageBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function CollidableCharacterNoDamageBehavior__init_1%(this%, p_collidable%)
    Local l_collidable%
    l_collidable = p_collidable
    CollidableDestroyableDamageableBehavior__init_1(this, l_collidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableCharacterNoDamageBehavior__initFields(this)
    Return 0
    Return 0
End Function
Function CollidableCharacterNoDamageBehavior__new_1%(p_collidable%)
    Local this%
    CollidableCharacterNoDamageBehavior__clinit()
    this = jnew(jcid_CollidableCharacterNoDamageBehavior, jsize_CollidableCharacterNoDamageBehavior)
    CollidableCharacterNoDamageBehavior__init_1(this, p_collidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollidableCharacterNoDamageBehavior__m_collide_2__pOO%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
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
        l_collidableDestroyableDamageableLayer = l_ownerLayer
        jm_doPickupLayer_1__hO__xPickedUpLayerInterface(jm_getPickupBehavior_0(l_collidableDestroyableDamageableLayer), l_collidableInterfaceCompositeInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
    EndIf
    Return 0
    Return 0
End Function
Function CollidableCharacterNoDamageBehavior__m_collideInterface_2__pOO%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%
    l_ownerLayer = p_ownerLayer
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    ForcedLogUtil__s_log_2__hSO(jgetf_NOT_IMPLEMENTED(CollidableCharacterNoDamageBehavior__uget_commonStrings(this)), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

