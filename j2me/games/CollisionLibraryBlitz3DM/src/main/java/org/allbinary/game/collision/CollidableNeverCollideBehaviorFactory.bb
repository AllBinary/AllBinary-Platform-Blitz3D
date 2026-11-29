; jpackage org.allbinary.game.collision
; jclass CollidableNeverCollideBehaviorFactory extends CollidableBaseBehaviorFactory
; jfield CollidableNeverCollideBehaviorFactory instance
Global CollidableNeverCollideBehaviorFactory__sinit% = 0
Global CollidableNeverCollideBehaviorFactory__sv_instanceC% = 0
Function CollidableNeverCollideBehaviorFactory__sget_instanceC%()
    CollidableNeverCollideBehaviorFactory__clinit()
    Return CollidableNeverCollideBehaviorFactory__sv_instanceC
    Return 0
End Function
Function CollidableNeverCollideBehaviorFactory__sset_instanceC%(v%)
    CollidableNeverCollideBehaviorFactory__clinit()
    CollidableNeverCollideBehaviorFactory__sv_instanceC = v
    Return v
    Return 0
End Function
Function CollidableNeverCollideBehaviorFactory__clinit%()
    If (CollidableNeverCollideBehaviorFactory__sinit <> 0) Then
        Return 0
    EndIf
    CollidableNeverCollideBehaviorFactory__sinit = 1
    CollidableBaseBehaviorFactory__clinit()
    CollidableNeverCollideBehaviorFactory__sv_instanceC = CollidableNeverCollideBehaviorFactory__new_0()
    Return 0
    Return 0
End Function
Function CollidableNeverCollideBehaviorFactory__initFields%(this%)
    CollidableNeverCollideBehaviorFactory__uset_instance(this, CollidableNeverCollideBehavior__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableNeverCollideBehaviorFactory__init_0%(this%)
    CollidableBaseBehaviorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CollidableNeverCollideBehaviorFactory__initFields(this)
    Return 0
End Function
Function CollidableNeverCollideBehaviorFactory__new_0%()
    Local this%
    CollidableNeverCollideBehaviorFactory__clinit()
    this = jnew(jcid_CollidableNeverCollideBehaviorFactory, jsize_CollidableNeverCollideBehaviorFactory)
    CollidableNeverCollideBehaviorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollidableNeverCollideBehaviorFactory__s_getInstance_0%()
    CollidableNeverCollideBehaviorFactory__clinit()
    Return CollidableNeverCollideBehaviorFactory__sget_instanceC()
    Return 0
    Return 0
End Function
Function CollidableNeverCollideBehaviorFactory__m_createBehavior_0%(this%)
    Return CollidableNeverCollideBehaviorFactory__uget_instance(this)
    Return 0
    Return 0
End Function

