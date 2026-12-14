; jpackage org.allbinary.game.layer
; jclass CollidableRTSBehavior extends CollidableDestroyableDamageableBehavior
Global CollidableRTSBehavior__sinit% = 0
Function CollidableRTSBehavior__clinit%()
    If (CollidableRTSBehavior__sinit <> 0) Then
        Return 0
    EndIf
    CollidableRTSBehavior__sinit = 1
    CollidableDestroyableDamageableBehavior__clinit()
    Return 0
    Return 0
End Function
Function CollidableRTSBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function CollidableRTSBehavior__init_1%(this%, p_collidable%)
    Local l_collidable%
    l_collidable = p_collidable
    CollidableDestroyableDamageableBehavior__init_1(this, l_collidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableRTSBehavior__initFields(this)
    Return 0
    Return 0
End Function
Function CollidableRTSBehavior__new_1%(p_collidable%)
    Local this%
    CollidableRTSBehavior__clinit()
    this = jnew(jcid_CollidableRTSBehavior, jsize_CollidableRTSBehavior)
    CollidableRTSBehavior__init_1(this, p_collidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollidableRTSBehavior__m_isCollision_2__pOO%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%, l_collisionTypeFactory%, l_collisionType%
    Local jt_0%, jt_1%, jt_2%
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
    ElseIf (l_collisionType = jgetf_COLLISION(l_collisionTypeFactory)) Then
        Return CollidableDestroyableDamageableBehavior__m_isCollision_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer(this, l_ownerLayer, l_collidableInterfaceCompositeInterface)
    Else
        jt_0 = (jm_getX2_0(l_collidableInterfaceCompositeInterface) <= jm_getXP_0(l_ownerLayer))
        If Not jt_0 Then
            jt_0 = (jm_getY2_0(l_collidableInterfaceCompositeInterface) <= jm_getYP_0(l_ownerLayer))
        EndIf
        jt_1 = jt_0
        If Not jt_1 Then
            jt_1 = (jm_getYP_0(l_collidableInterfaceCompositeInterface) >= jm_getY2_0(l_ownerLayer))
        EndIf
        jt_2 = jt_1
        If Not jt_2 Then
            jt_2 = (jm_getXP_0(l_collidableInterfaceCompositeInterface) >= jm_getX2_0(l_ownerLayer))
        EndIf
        If jt_2 Then
            Return 0
        Else
            Return 1
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function CollidableRTSBehavior__m_collide_2__pOO%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%, l_collisionTypeFactory%, l_collisionType%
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
    ElseIf (l_collisionType = jgetf_COLLISION(l_collisionTypeFactory)) Then
        CollidableDestroyableDamageableBehavior__m_collide_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer(this, l_ownerLayer, l_collidableInterfaceCompositeInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_collideNone_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer(this, l_ownerLayer, l_collidableInterfaceCompositeInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CollidableRTSBehavior__m_collideNone_2__pOO%(this%, p_ownerLayer%, p_collidableInterface%)
    Local l_ownerLayer%, l_collidableInterface%
    l_ownerLayer = p_ownerLayer
    l_collidableInterface = p_collidableInterface
    Return 0
    Return 0
End Function

