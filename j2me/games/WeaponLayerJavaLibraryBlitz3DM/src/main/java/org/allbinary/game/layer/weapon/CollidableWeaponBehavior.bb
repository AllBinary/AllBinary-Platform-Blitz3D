; jpackage org.allbinary.game.layer.weapon
; jclass CollidableWeaponBehavior extends CollidableDestroyableDamageableBehavior
; jfield CollidableWeaponBehavior collided collisionHelper
Global CollidableWeaponBehavior__sinit% = 0
Global CollidableWeaponBehavior__sv_NULL_COLLIDABLE_WEAPON_BEHAVIOR% = 0
Function CollidableWeaponBehavior__sget_NULL_COLLIDABLE_WEAPON_BEHAVIOR%()
    CollidableWeaponBehavior__clinit()
    Return CollidableWeaponBehavior__sv_NULL_COLLIDABLE_WEAPON_BEHAVIOR
    Return 0
End Function
Function CollidableWeaponBehavior__sset_NULL_COLLIDABLE_WEAPON_BEHAVIOR%(v%)
    CollidableWeaponBehavior__clinit()
    CollidableWeaponBehavior__sv_NULL_COLLIDABLE_WEAPON_BEHAVIOR = v
    Return v
    Return 0
End Function
Function CollidableWeaponBehavior__clinit%()
    If (CollidableWeaponBehavior__sinit <> 0) Then
        Return 0
    EndIf
    CollidableWeaponBehavior__sinit = 1
    CollidableDestroyableDamageableBehavior__clinit()
    CollidableWeaponBehavior__sv_NULL_COLLIDABLE_WEAPON_BEHAVIOR = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function CollidableWeaponBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function CollidableWeaponBehavior__s_getNullInstance_0%()
    CollidableWeaponBehavior__clinit()
    If (CollidableWeaponBehavior__sget_NULL_COLLIDABLE_WEAPON_BEHAVIOR() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        CollidableWeaponBehavior__sset_NULL_COLLIDABLE_WEAPON_BEHAVIOR(CollidableWeaponBehavior__new_1(0))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return CollidableWeaponBehavior__sget_NULL_COLLIDABLE_WEAPON_BEHAVIOR()
    Return 0
    Return 0
End Function
Function CollidableWeaponBehavior__init_1%(this%, p_collidable%)
    Local l_collidable%
    l_collidable = p_collidable
    CollidableDestroyableDamageableBehavior__init_1(this, l_collidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableWeaponBehavior__initFields(this)
    jm_setCollided_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCollidable_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableWeaponBehavior__uset_collisionHelper(this, CollidableHelperFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableWeaponBehavior__new_1%(p_collidable%)
    Local this%
    CollidableWeaponBehavior__clinit()
    this = jnew(jcid_CollidableWeaponBehavior, jsize_CollidableWeaponBehavior)
    CollidableWeaponBehavior__init_1(this, p_collidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollidableWeaponBehavior__m_init_1__pO%(this%, p_sourceLayerInterface%)
    Local l_sourceLayerInterface%
    l_sourceLayerInterface = p_sourceLayerInterface
    jm_setCollided_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setOwnerLayerInterface_1__hO__xAllBinaryLayer(CollidableWeaponBehavior__uget_collisionHelper(this), l_sourceLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableWeaponBehavior__m_isCollision_2__pOO%(this%, p_ownerLayer%, p_collisionLayer%)
    Local l_ownerLayer%, l_collisionLayer%
    l_ownerLayer = p_ownerLayer
    l_collisionLayer = p_collisionLayer
    If (jm_isCollidable_1__hO__xCollidableCompositeLayer(CollidableWeaponBehavior__uget_collisionHelper(this), l_collisionLayer) <> 0) Then
        If (jr_aget(jm_getGroupInterface_0(l_ownerLayer), 0) <> jr_aget(jm_getGroupInterface_0(l_collisionLayer), 0)) Then
            Return CollidableDestroyableDamageableBehavior__m_isCollision_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer(this, l_ownerLayer, l_collisionLayer)
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function CollidableWeaponBehavior__m_collide_2__pOO%(this%, p_ownerLayer%, p_collisionLayer%)
    Local l_ownerLayer%, l_collisionLayer%
    l_ownerLayer = p_ownerLayer
    l_collisionLayer = p_collisionLayer
    CollidableDestroyableDamageableBehavior__m_collide_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer(this, l_ownerLayer, l_collisionLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableWeaponBehavior__uset_collided(this, 1)
    Return 0
    Return 0
End Function
Function CollidableWeaponBehavior__m_isCollisionInterface_2__pOO%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%, l_layerInterface%
    l_ownerLayer = p_ownerLayer
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    If (jm_isCollidable_1__hO__xCollidableCompositeLayer(CollidableWeaponBehavior__uget_collisionHelper(this), l_collidableInterfaceCompositeInterface) <> 0) Then
        l_layerInterface = l_collidableInterfaceCompositeInterface
        If (jr_aget(jm_getGroupInterface_0(l_ownerLayer), 0) <> jr_aget(jm_getGroupInterface_0(l_layerInterface), 0)) Then
            If (jm_isCollision_2__hOO__xCollidableCompositeLayer_AllBinaryLayer(CollidableWeaponBehavior__uget_layerCollisionUtil(this), l_ownerLayer, l_layerInterface) <> 0) Then
                Return 1
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function CollidableWeaponBehavior__m_collideInterface_2__pOO%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%, l_ownerDamageableInterface%
    Local l_damageableInterface%
    l_ownerLayer = p_ownerLayer
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    l_ownerDamageableInterface = l_ownerLayer
    l_damageableInterface = l_collidableInterfaceCompositeInterface
    jm_process_2__hOO__xDamageableInterface_DamageableInterface(CollidableWeaponBehavior__uget_damageUtil(this), l_ownerDamageableInterface, l_damageableInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableWeaponBehavior__uset_collided(this, 1)
    Return 0
    Return 0
End Function
Function CollidableWeaponBehavior__m_getCollisionTypeWith_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    Return jgetf_COLLISION(CollisionTypeFactory__s_getInstance_0())
    Return 0
    Return 0
End Function
Function CollidableWeaponBehavior__m_isCollided_0%(this%)
    Return CollidableWeaponBehavior__uget_collided(this)
    Return 0
    Return 0
End Function
Function CollidableWeaponBehavior__m_setCollided_1__pZ%(this%, p_collided%)
    Local l_collided%
    l_collided = p_collided
    CollidableWeaponBehavior__uset_collided(this, l_collided)
    Return 0
    Return 0
End Function

