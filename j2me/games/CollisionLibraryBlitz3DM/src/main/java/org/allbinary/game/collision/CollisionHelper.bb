; jpackage org.allbinary.game.collision
; jclass CollisionHelper extends Object
; jfield CollisionHelper sourceLayerInterface
Global CollisionHelper__sinit% = 0
Function CollisionHelper__clinit%()
    If (CollisionHelper__sinit <> 0) Then
        Return 0
    EndIf
    CollisionHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CollisionHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function CollisionHelper__init_1%(this%, p_sourceLayerInterface%)
    Local l_sourceLayerInterface%
    l_sourceLayerInterface = p_sourceLayerInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollisionHelper__initFields(this)
    CollisionHelper__uset_sourceLayerInterface(this, l_sourceLayerInterface)
    Return 0
    Return 0
End Function
Function CollisionHelper__new_1%(p_sourceLayerInterface%)
    Local this%
    CollisionHelper__clinit()
    this = jnew(jcid_CollisionHelper, jsize_CollisionHelper)
    CollisionHelper__init_1(this, p_sourceLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollisionHelper__m_isCollidable_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    Return 1
    Return 0
    Return 0
End Function
Function CollisionHelper__m_getOwnerLayerInterface_0%(this%)
    Return CollisionHelper__uget_sourceLayerInterface(this)
    Return 0
    Return 0
End Function
Function CollisionHelper__m_setOwnerLayerInterface_1__pO%(this%, p_sourceLayerInterface%)
    Local l_sourceLayerInterface%
    l_sourceLayerInterface = p_sourceLayerInterface
    CollisionHelper__uset_sourceLayerInterface(this, l_sourceLayerInterface)
    Return 0
    Return 0
End Function

