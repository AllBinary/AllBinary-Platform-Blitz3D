; jpackage org.allbinary.game.collision
; jclass CollidableAlwaysPickupNeverCollideBehaviorFactory extends CollidableBaseBehaviorFactory
; jfield CollidableAlwaysPickupNeverCollideBehaviorFactory instance
Global CollidableAlwaysPickupNeverCollideBehaviorFactory__sinit% = 0
Global CollidableAlwaysPickupNeverCollideBehaviorFactory__sv_instanceC% = 0
Function CollidableAlwaysPickupNeverCollideBehaviorFactory__sget_instanceC%()
    CollidableAlwaysPickupNeverCollideBehaviorFactory__clinit()
    Return CollidableAlwaysPickupNeverCollideBehaviorFactory__sv_instanceC
    Return 0
End Function
Function CollidableAlwaysPickupNeverCollideBehaviorFactory__sset_instanceC%(v%)
    CollidableAlwaysPickupNeverCollideBehaviorFactory__clinit()
    CollidableAlwaysPickupNeverCollideBehaviorFactory__sv_instanceC = v
    Return v
    Return 0
End Function
Function CollidableAlwaysPickupNeverCollideBehaviorFactory__clinit%()
    If (CollidableAlwaysPickupNeverCollideBehaviorFactory__sinit <> 0) Then
        Return 0
    EndIf
    CollidableAlwaysPickupNeverCollideBehaviorFactory__sinit = 1
    CollidableBaseBehaviorFactory__clinit()
    CollidableAlwaysPickupNeverCollideBehaviorFactory__sv_instanceC = CollidableAlwaysPickupNeverCollideBehaviorFactory__new_0()
    Return 0
    Return 0
End Function
Function CollidableAlwaysPickupNeverCollideBehaviorFactory__initFields%(this%)
    CollidableAlwaysPickupNeverCollideBehaviorFactory__uset_instance(this, CollidableAlwaysPickupNeverCollideBehavior__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableAlwaysPickupNeverCollideBehaviorFactory__init_0%(this%)
    CollidableBaseBehaviorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CollidableAlwaysPickupNeverCollideBehaviorFactory__initFields(this)
    Return 0
End Function
Function CollidableAlwaysPickupNeverCollideBehaviorFactory__new_0%()
    Local this%
    CollidableAlwaysPickupNeverCollideBehaviorFactory__clinit()
    this = jnew(jcid_CollidableAlwaysPickupNeverCollideBehaviorFactory, jsize_CollidableAlwaysPickupNeverCollideBehaviorFactory)
    CollidableAlwaysPickupNeverCollideBehaviorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollidableAlwaysPickupNeverCollideBehaviorFactory__s_getInstance_0%()
    CollidableAlwaysPickupNeverCollideBehaviorFactory__clinit()
    Return CollidableAlwaysPickupNeverCollideBehaviorFactory__sget_instanceC()
    Return 0
    Return 0
End Function
Function CollidableAlwaysPickupNeverCollideBehaviorFactory__m_createBehavior_0%(this%)
    Return CollidableAlwaysPickupNeverCollideBehaviorFactory__uget_instance(this)
    Return 0
    Return 0
End Function

