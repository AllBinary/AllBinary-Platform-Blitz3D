; jpackage org.allbinary.game.collision
; jclass CollidableHelperFactory extends Object
Global CollidableHelperFactory__sinit% = 0
Function CollidableHelperFactory__clinit%()
    If (CollidableHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    CollidableHelperFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CollidableHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CollidableHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CollidableHelperFactory__initFields(this)
    Return 0
End Function
Function CollidableHelperFactory__new_0%()
    Local this%
    CollidableHelperFactory__clinit()
    this = jnew(jcid_CollidableHelperFactory, jsize_CollidableHelperFactory)
    CollidableHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollidableHelperFactory__s_getInstance_0%()
    CollidableHelperFactory__clinit()
    If (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_COLLISIONS_WITH_SOURCE(GameFeatureFactory__s_getInstance_0())) <> 0) Then
        Return CollisionHelper__new_1(AllBinaryLayer__sget_NULL_ALLBINARY_LAYER())
    Else
        Return SourceCollisionHelper__new_1(AllBinaryLayer__sget_NULL_ALLBINARY_LAYER())
    EndIf
    Return 0
    Return 0
End Function

