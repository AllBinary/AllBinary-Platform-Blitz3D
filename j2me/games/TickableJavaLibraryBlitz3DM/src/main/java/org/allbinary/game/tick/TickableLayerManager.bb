; jpackage org.allbinary.game.tick
; jclass TickableLayerManager extends LayerManager
Global TickableLayerManager__sinit% = 0
Function TickableLayerManager__clinit%()
    If (TickableLayerManager__sinit <> 0) Then
        Return 0
    EndIf
    TickableLayerManager__sinit = 1
    LayerManager__clinit()
    Return 0
    Return 0
End Function
Function TickableLayerManager__initFields%(this%)
    Return 0
    Return 0
End Function
Function TickableLayerManager__init_0%(this%)
    LayerManager__init_1(this, LayerManagerNoDebug__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TickableLayerManager__initFields(this)
    Return 0
    Return 0
End Function
Function TickableLayerManager__new_0%()
    Local this%
    TickableLayerManager__clinit()
    this = jnew(jcid_TickableLayerManager, jsize_TickableLayerManager)
    TickableLayerManager__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

