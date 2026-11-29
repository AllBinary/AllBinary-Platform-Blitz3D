; jpackage org.allbinary.game.view
; jclass StaticTileLayerViewPositionFactory extends Object implements ViewPositionFactoryInterface
Global StaticTileLayerViewPositionFactory__sinit% = 0
Function StaticTileLayerViewPositionFactory__clinit%()
    If (StaticTileLayerViewPositionFactory__sinit <> 0) Then
        Return 0
    EndIf
    StaticTileLayerViewPositionFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StaticTileLayerViewPositionFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function StaticTileLayerViewPositionFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return StaticTileLayerViewPositionFactory__initFields(this)
    Return 0
End Function
Function StaticTileLayerViewPositionFactory__new_0%()
    Local this%
    StaticTileLayerViewPositionFactory__clinit()
    this = jnew(jcid_StaticTileLayerViewPositionFactory, jsize_StaticTileLayerViewPositionFactory)
    StaticTileLayerViewPositionFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StaticTileLayerViewPositionFactory__m_getInstance_0%(this%)
    Return StaticTileLayerIntoPositionViewPosition__new_0()
    Return 0
    Return 0
End Function

