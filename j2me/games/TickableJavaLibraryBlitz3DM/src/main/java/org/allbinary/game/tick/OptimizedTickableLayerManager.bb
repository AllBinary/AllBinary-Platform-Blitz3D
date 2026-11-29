; jpackage org.allbinary.game.tick
; jclass OptimizedTickableLayerManager extends LayerManager
Global OptimizedTickableLayerManager__sinit% = 0
Function OptimizedTickableLayerManager__clinit%()
    If (OptimizedTickableLayerManager__sinit <> 0) Then
        Return 0
    EndIf
    OptimizedTickableLayerManager__sinit = 1
    LayerManager__clinit()
    Return 0
    Return 0
End Function
Function OptimizedTickableLayerManager__initFields%(this%)
    Return 0
    Return 0
End Function
Function OptimizedTickableLayerManager__init_0%(this%)
    LayerManager__init_1(this, LayerManagerNoDebug__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OptimizedTickableLayerManager__initFields(this)
    Return 0
    Return 0
End Function
Function OptimizedTickableLayerManager__new_0%()
    Local this%
    OptimizedTickableLayerManager__clinit()
    this = jnew(jcid_OptimizedTickableLayerManager, jsize_OptimizedTickableLayerManager)
    OptimizedTickableLayerManager__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

