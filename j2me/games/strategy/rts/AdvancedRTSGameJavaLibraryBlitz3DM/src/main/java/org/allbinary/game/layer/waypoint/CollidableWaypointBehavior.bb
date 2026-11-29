; jpackage org.allbinary.game.layer.waypoint
; jclass CollidableWaypointBehavior extends CollidableRTSBehavior
Global CollidableWaypointBehavior__sinit% = 0
Function CollidableWaypointBehavior__clinit%()
    If (CollidableWaypointBehavior__sinit <> 0) Then
        Return 0
    EndIf
    CollidableWaypointBehavior__sinit = 1
    CollidableRTSBehavior__clinit()
    Return 0
    Return 0
End Function
Function CollidableWaypointBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function CollidableWaypointBehavior__init_1%(this%, p_collidable%)
    Local l_collidable%
    l_collidable = p_collidable
    CollidableRTSBehavior__init_1(this, l_collidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableWaypointBehavior__initFields(this)
    Return 0
    Return 0
End Function
Function CollidableWaypointBehavior__new_1%(p_collidable%)
    Local this%
    CollidableWaypointBehavior__clinit()
    this = jnew(jcid_CollidableWaypointBehavior, jsize_CollidableWaypointBehavior)
    CollidableWaypointBehavior__init_1(this, p_collidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollidableWaypointBehavior__m_isCollision_2__pOO%(this%, p_ownerLayer%, p_collisionLayer%)
    Local l_ownerLayer%, l_collisionLayer%
    l_ownerLayer = p_ownerLayer
    l_collisionLayer = p_collisionLayer
    Return 0
    Return 0
    Return 0
End Function
Function CollidableWaypointBehavior__m_collide_2__pOO%(this%, p_ownerLayer%, p_collisionLayer%)
    Local l_ownerLayer%, l_collisionLayer%
    l_ownerLayer = p_ownerLayer
    l_collisionLayer = p_collisionLayer
    Return 0
    Return 0
End Function
Function CollidableWaypointBehavior__m_isCollisionInterface_2__pOO%(this%, p_ownerLayer%, p_collidableInterface%)
    Local l_ownerLayer%, l_collidableInterface%
    l_ownerLayer = p_ownerLayer
    l_collidableInterface = p_collidableInterface
    Return 0
    Return 0
    Return 0
End Function
Function CollidableWaypointBehavior__m_collideInterface_2__pOO%(this%, p_ownerLayer%, p_collidableInterface%)
    Local l_ownerLayer%, l_collidableInterface%
    l_ownerLayer = p_ownerLayer
    l_collidableInterface = p_collidableInterface
    Return 0
    Return 0
End Function

