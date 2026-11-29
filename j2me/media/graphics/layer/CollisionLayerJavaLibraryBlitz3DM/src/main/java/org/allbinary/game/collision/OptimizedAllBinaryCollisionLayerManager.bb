; jpackage org.allbinary.game.collision
; jclass OptimizedAllBinaryCollisionLayerManager extends LayerManager
Global OptimizedAllBinaryCollisionLayerManager__sinit% = 0
Function OptimizedAllBinaryCollisionLayerManager__clinit%()
    If (OptimizedAllBinaryCollisionLayerManager__sinit <> 0) Then
        Return 0
    EndIf
    OptimizedAllBinaryCollisionLayerManager__sinit = 1
    LayerManager__clinit()
    Return 0
    Return 0
End Function
Function OptimizedAllBinaryCollisionLayerManager__initFields%(this%)
    Return 0
    Return 0
End Function
Function OptimizedAllBinaryCollisionLayerManager__init_0%(this%)
    LayerManager__init_1(this, LayerManagerNoDebug__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OptimizedAllBinaryCollisionLayerManager__initFields(this)
    Return 0
    Return 0
End Function
Function OptimizedAllBinaryCollisionLayerManager__new_0%()
    Local this%
    OptimizedAllBinaryCollisionLayerManager__clinit()
    this = jnew(jcid_OptimizedAllBinaryCollisionLayerManager, jsize_OptimizedAllBinaryCollisionLayerManager)
    OptimizedAllBinaryCollisionLayerManager__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

