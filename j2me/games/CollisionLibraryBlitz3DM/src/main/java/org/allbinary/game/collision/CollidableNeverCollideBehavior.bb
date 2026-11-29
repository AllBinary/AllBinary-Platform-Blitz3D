; jpackage org.allbinary.game.collision
; jclass CollidableNeverCollideBehavior extends CollidableBaseBehavior
Global CollidableNeverCollideBehavior__sinit% = 0
Function CollidableNeverCollideBehavior__clinit%()
    If (CollidableNeverCollideBehavior__sinit <> 0) Then
        Return 0
    EndIf
    CollidableNeverCollideBehavior__sinit = 1
    CollidableBaseBehavior__clinit()
    Return 0
    Return 0
End Function
Function CollidableNeverCollideBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function CollidableNeverCollideBehavior__init_1%(this%, p_isCollidable%)
    Local l_isCollidable%
    l_isCollidable = p_isCollidable
    CollidableBaseBehavior__init_1(this, l_isCollidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableNeverCollideBehavior__initFields(this)
    Return 0
    Return 0
End Function
Function CollidableNeverCollideBehavior__new_1%(p_isCollidable%)
    Local this%
    CollidableNeverCollideBehavior__clinit()
    this = jnew(jcid_CollidableNeverCollideBehavior, jsize_CollidableNeverCollideBehavior)
    CollidableNeverCollideBehavior__init_1(this, p_isCollidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollidableNeverCollideBehavior__m_isCollision_2__pOO%(this%, p_ownerLayer%, p_allbinaryCollidableLayer%)
    Local l_ownerLayer%, l_allbinaryCollidableLayer%
    l_ownerLayer = p_ownerLayer
    l_allbinaryCollidableLayer = p_allbinaryCollidableLayer
    Return 0
    Return 0
    Return 0
End Function
Function CollidableNeverCollideBehavior__m_collide_2__pOO%(this%, p_ownerLayer%, p_allbinaryCollidableLayer%)
    Local l_ownerLayer%, l_allbinaryCollidableLayer%
    l_ownerLayer = p_ownerLayer
    l_allbinaryCollidableLayer = p_allbinaryCollidableLayer
    Return 0
    Return 0
End Function
Function CollidableNeverCollideBehavior__m_collideInterface_2__pOO%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%
    l_ownerLayer = p_ownerLayer
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    Return 0
    Return 0
End Function
Function CollidableNeverCollideBehavior__m_isCollisionInterface_2__pOO%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%
    l_ownerLayer = p_ownerLayer
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    Return 0
    Return 0
    Return 0
End Function

