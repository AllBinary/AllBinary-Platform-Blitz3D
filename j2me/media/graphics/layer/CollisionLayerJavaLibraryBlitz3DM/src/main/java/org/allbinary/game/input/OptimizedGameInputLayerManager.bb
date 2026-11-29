; jpackage org.allbinary.game.input
; jclass OptimizedGameInputLayerManager extends LayerManager
Global OptimizedGameInputLayerManager__sinit% = 0
Function OptimizedGameInputLayerManager__clinit%()
    If (OptimizedGameInputLayerManager__sinit <> 0) Then
        Return 0
    EndIf
    OptimizedGameInputLayerManager__sinit = 1
    LayerManager__clinit()
    Return 0
    Return 0
End Function
Function OptimizedGameInputLayerManager__initFields%(this%)
    Return 0
    Return 0
End Function
Function OptimizedGameInputLayerManager__init_0%(this%)
    LayerManager__init_1(this, LayerManagerNoDebug__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OptimizedGameInputLayerManager__initFields(this)
    Return 0
    Return 0
End Function
Function OptimizedGameInputLayerManager__new_0%()
    Local this%
    OptimizedGameInputLayerManager__clinit()
    this = jnew(jcid_OptimizedGameInputLayerManager, jsize_OptimizedGameInputLayerManager)
    OptimizedGameInputLayerManager__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

