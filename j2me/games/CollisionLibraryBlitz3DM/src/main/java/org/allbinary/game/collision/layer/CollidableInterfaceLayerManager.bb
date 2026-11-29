; jpackage org.allbinary.game.collision.layer
; jclass CollidableInterfaceLayerManager extends LayerManager
Global CollidableInterfaceLayerManager__sinit% = 0
Function CollidableInterfaceLayerManager__clinit%()
    If (CollidableInterfaceLayerManager__sinit <> 0) Then
        Return 0
    EndIf
    CollidableInterfaceLayerManager__sinit = 1
    LayerManager__clinit()
    Return 0
    Return 0
End Function
Function CollidableInterfaceLayerManager__initFields%(this%)
    Return 0
    Return 0
End Function
Function CollidableInterfaceLayerManager__init_0%(this%)
    LayerManager__init_1(this, LayerManagerNoDebug__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableInterfaceLayerManager__initFields(this)
    Return 0
    Return 0
End Function
Function CollidableInterfaceLayerManager__new_0%()
    Local this%
    CollidableInterfaceLayerManager__clinit()
    this = jnew(jcid_CollidableInterfaceLayerManager, jsize_CollidableInterfaceLayerManager)
    CollidableInterfaceLayerManager__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

