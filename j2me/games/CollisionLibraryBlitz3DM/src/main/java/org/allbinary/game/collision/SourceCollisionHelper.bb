; jpackage org.allbinary.game.collision
; jclass SourceCollisionHelper extends CollisionHelper
Global SourceCollisionHelper__sinit% = 0
Function SourceCollisionHelper__clinit%()
    If (SourceCollisionHelper__sinit <> 0) Then
        Return 0
    EndIf
    SourceCollisionHelper__sinit = 1
    CollisionHelper__clinit()
    Return 0
    Return 0
End Function
Function SourceCollisionHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function SourceCollisionHelper__init_1%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    CollisionHelper__init_1(this, l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SourceCollisionHelper__initFields(this)
    Return 0
    Return 0
End Function
Function SourceCollisionHelper__new_1%(p_layerInterface%)
    Local this%
    SourceCollisionHelper__clinit()
    this = jnew(jcid_SourceCollisionHelper, jsize_SourceCollisionHelper)
    SourceCollisionHelper__init_1(this, p_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SourceCollisionHelper__m_isCollidable_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    If (SourceCollisionHelper__uget_sourceLayerInterface(this) <> l_layerInterface) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function

