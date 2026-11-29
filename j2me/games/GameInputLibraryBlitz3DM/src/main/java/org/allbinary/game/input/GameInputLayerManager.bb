; jpackage org.allbinary.game.input
; jclass GameInputLayerManager extends LayerManager
Global GameInputLayerManager__sinit% = 0
Function GameInputLayerManager__clinit%()
    If (GameInputLayerManager__sinit <> 0) Then
        Return 0
    EndIf
    GameInputLayerManager__sinit = 1
    LayerManager__clinit()
    Return 0
    Return 0
End Function
Function GameInputLayerManager__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameInputLayerManager__init_0%(this%)
    LayerManager__init_1(this, LayerManagerNoDebug__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputLayerManager__initFields(this)
    Return 0
    Return 0
End Function
Function GameInputLayerManager__new_0%()
    Local this%
    GameInputLayerManager__clinit()
    this = jnew(jcid_GameInputLayerManager, jsize_GameInputLayerManager)
    GameInputLayerManager__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

