; jpackage org.allbinary.game.layer.weapon
; jclass CollidableDamageWeaponBehavior extends CollidableDestroyableDamageableBehavior
; jfield CollidableDamageWeaponBehavior collided collisionHelper
Global CollidableDamageWeaponBehavior__sinit% = 0
Function CollidableDamageWeaponBehavior__clinit%()
    If (CollidableDamageWeaponBehavior__sinit <> 0) Then
        Return 0
    EndIf
    CollidableDamageWeaponBehavior__sinit = 1
    CollidableDestroyableDamageableBehavior__clinit()
    Return 0
    Return 0
End Function
Function CollidableDamageWeaponBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function CollidableDamageWeaponBehavior__init_1%(this%, p_collidable%)
    Local l_collidable%
    l_collidable = p_collidable
    CollidableDestroyableDamageableBehavior__init_1(this, l_collidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableDamageWeaponBehavior__initFields(this)
    jm_setCollided_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCollidable_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableDamageWeaponBehavior__uset_collisionHelper(this, CollidableHelperFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableDamageWeaponBehavior__new_1%(p_collidable%)
    Local this%
    CollidableDamageWeaponBehavior__clinit()
    this = jnew(jcid_CollidableDamageWeaponBehavior, jsize_CollidableDamageWeaponBehavior)
    CollidableDamageWeaponBehavior__init_1(this, p_collidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollidableDamageWeaponBehavior__m_init_1__pO%(this%, p_sourceLayerInterface%)
    Local l_sourceLayerInterface%
    l_sourceLayerInterface = p_sourceLayerInterface
    jm_setCollided_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setOwnerLayerInterface_1__hO__xAllBinaryLayer(CollidableDamageWeaponBehavior__uget_collisionHelper(this), l_sourceLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableDamageWeaponBehavior__m_isCollision_2__pOO%(this%, p_ownerLayer%, p_collisionLayer%)
    Local l_ownerLayer%, l_collisionLayer%
    l_ownerLayer = p_ownerLayer
    l_collisionLayer = p_collisionLayer
    If (jm_isCollidable_1__hO__xCollidableCompositeLayer(CollidableDamageWeaponBehavior__uget_collisionHelper(this), l_collisionLayer) <> 0) Then
        If (jr_aget(jm_getGroupInterface_0(l_ownerLayer), 0) <> jr_aget(jm_getGroupInterface_0(l_collisionLayer), 0)) Then
            Return CollidableDestroyableDamageableBehavior__m_isCollision_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer(this, l_ownerLayer, l_collisionLayer)
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function CollidableDamageWeaponBehavior__m_collide_2__pOO%(this%, p_ownerLayer%, p_collisionLayer%)
    Local l_ownerLayer%, l_collisionLayer%
    l_ownerLayer = p_ownerLayer
    l_collisionLayer = p_collisionLayer
    CollidableDestroyableDamageableBehavior__m_collide_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer(this, l_ownerLayer, l_collisionLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableDamageWeaponBehavior__uset_collided(this, 1)
    Return 0
    Return 0
End Function
Function CollidableDamageWeaponBehavior__m_isCollisionInterface_2__pOO%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%, l_layerInterface%
    l_ownerLayer = p_ownerLayer
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    If (jm_isCollidable_1__hO__xCollidableCompositeLayer(CollidableDamageWeaponBehavior__uget_collisionHelper(this), l_collidableInterfaceCompositeInterface) <> 0) Then
        l_layerInterface = l_collidableInterfaceCompositeInterface
        If (jr_aget(jm_getGroupInterface_0(l_ownerLayer), 0) <> jr_aget(jm_getGroupInterface_0(l_layerInterface), 0)) Then
            If (jm_isCollision_2__hOO__xCollidableCompositeLayer_AllBinaryLayer(CollidableDamageWeaponBehavior__uget_layerCollisionUtil(this), l_ownerLayer, l_layerInterface) <> 0) Then
                Return 1
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function CollidableDamageWeaponBehavior__m_collideInterface_2__pOO%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%
    l_ownerLayer = p_ownerLayer
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    jm_process_2__hOO__xDamageableInterface_DamageableInterface(CollidableDamageWeaponBehavior__uget_damageUtil(this), l_ownerLayer, l_collidableInterfaceCompositeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableDamageWeaponBehavior__uset_collided(this, 1)
    Return 0
    Return 0
End Function
Function CollidableDamageWeaponBehavior__m_getCollisionTypeWith_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    Return jgetf_COLLISION(CollisionTypeFactory__s_getInstance_0())
    Return 0
    Return 0
End Function
Function CollidableDamageWeaponBehavior__m_isCollided_0%(this%)
    Return CollidableDamageWeaponBehavior__uget_collided(this)
    Return 0
    Return 0
End Function
Function CollidableDamageWeaponBehavior__m_setCollided_1__pZ%(this%, p_collided%)
    Local l_collided%
    l_collided = p_collided
    CollidableDamageWeaponBehavior__uset_collided(this, l_collided)
    Return 0
    Return 0
End Function

