; jpackage org.allbinary.game.layer.special
; jclass CollidableDestroyableDamageableBehavior extends CollidableBaseBehavior
; jfield CollidableDestroyableDamageableBehavior damageUtil
Global CollidableDestroyableDamageableBehavior__sinit% = 0
Function CollidableDestroyableDamageableBehavior__clinit%()
    If (CollidableDestroyableDamageableBehavior__sinit <> 0) Then
        Return 0
    EndIf
    CollidableDestroyableDamageableBehavior__sinit = 1
    CollidableBaseBehavior__clinit()
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableBehavior__initFields%(this%)
    CollidableDestroyableDamageableBehavior__uset_damageUtil(this, DamageUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableBehavior__init_1%(this%, p_collidable%)
    Local l_collidable%
    l_collidable = p_collidable
    CollidableBaseBehavior__init_1(this, l_collidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableDestroyableDamageableBehavior__initFields(this)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableBehavior__new_1%(p_collidable%)
    Local this%
    CollidableDestroyableDamageableBehavior__clinit()
    this = jnew(jcid_CollidableDestroyableDamageableBehavior, jsize_CollidableDestroyableDamageableBehavior)
    CollidableDestroyableDamageableBehavior__init_1(this, p_collidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollidableDestroyableDamageableBehavior__m_isCollision_2__pOO%(this%, p_ownerLayer%, p_collisionLayer%)
    Local l_ownerLayer%, l_collisionLayer%
    l_ownerLayer = p_ownerLayer
    l_collisionLayer = p_collisionLayer
    If (jr_aget(jm_getGroupInterface_0(l_ownerLayer), 0) <> jr_aget(jm_getGroupInterface_0(l_collisionLayer), 0)) Then
        Return CollidableBaseBehavior__m_isCollision_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer(this, l_ownerLayer, l_collisionLayer)
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableBehavior__m_collide_2__pOO%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%, l_ownerCollidableDestroyableDamageableLayer%
    Local l_collidableDestroyableDamageableLayer%
    l_ownerLayer = p_ownerLayer
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    l_ownerCollidableDestroyableDamageableLayer = l_ownerLayer
    l_collidableDestroyableDamageableLayer = l_collidableInterfaceCompositeInterface
    jm_damage_2__hII(l_ownerCollidableDestroyableDamageableLayer, jm_getDamage_1__hI(l_collidableDestroyableDamageableLayer, 0), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableBehavior__m_isCollisionInterface_2__pOO%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%
    l_ownerLayer = p_ownerLayer
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    ForcedLogUtil__s_log_2__hSO(jr_str(jls_a08b284f60196a9e), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableBehavior__m_collideInterface_2__pOO%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%
    l_ownerLayer = p_ownerLayer
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    ForcedLogUtil__s_log_2__hSO(jr_str(jls_a08b284f60196a9e), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_a08b284f60196a9e "No Longer Used"

