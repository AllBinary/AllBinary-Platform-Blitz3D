; jpackage org.allbinary.game.collision
; jclass CollidableAlwaysPickupNeverCollideBehavior extends CollidableNeverCollideBehavior
Global CollidableAlwaysPickupNeverCollideBehavior__sinit% = 0
Function CollidableAlwaysPickupNeverCollideBehavior__clinit%()
    If (CollidableAlwaysPickupNeverCollideBehavior__sinit <> 0) Then
        Return 0
    EndIf
    CollidableAlwaysPickupNeverCollideBehavior__sinit = 1
    CollidableNeverCollideBehavior__clinit()
    Return 0
    Return 0
End Function
Function CollidableAlwaysPickupNeverCollideBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function CollidableAlwaysPickupNeverCollideBehavior__init_0%(this%)
    CollidableNeverCollideBehavior__init_1(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableAlwaysPickupNeverCollideBehavior__initFields(this)
    Return 0
    Return 0
End Function
Function CollidableAlwaysPickupNeverCollideBehavior__new_0%()
    Local this%
    CollidableAlwaysPickupNeverCollideBehavior__clinit()
    this = jnew(jcid_CollidableAlwaysPickupNeverCollideBehavior, jsize_CollidableAlwaysPickupNeverCollideBehavior)
    CollidableAlwaysPickupNeverCollideBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollidableAlwaysPickupNeverCollideBehavior__m_getCollisionTypeWith_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    Return jgetf_PICKUP(CollisionTypeFactory__s_getInstance_0())
    Return 0
    Return 0
End Function

