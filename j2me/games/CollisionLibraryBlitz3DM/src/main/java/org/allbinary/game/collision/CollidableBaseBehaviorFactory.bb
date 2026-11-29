; jpackage org.allbinary.game.collision
; jclass CollidableBaseBehaviorFactory extends Object implements CollidableBaseBehaviorFactoryInterface
Global CollidableBaseBehaviorFactory__sinit% = 0
Function CollidableBaseBehaviorFactory__clinit%()
    If (CollidableBaseBehaviorFactory__sinit <> 0) Then
        Return 0
    EndIf
    CollidableBaseBehaviorFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CollidableBaseBehaviorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CollidableBaseBehaviorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CollidableBaseBehaviorFactory__initFields(this)
    Return 0
End Function
Function CollidableBaseBehaviorFactory__new_0%()
    Local this%
    CollidableBaseBehaviorFactory__clinit()
    this = jnew(jcid_CollidableBaseBehaviorFactory, jsize_CollidableBaseBehaviorFactory)
    CollidableBaseBehaviorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollidableBaseBehaviorFactory__m_createBehavior_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

