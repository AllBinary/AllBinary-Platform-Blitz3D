; jpackage org.allbinary.game.layer.unit
; jclass UnitGameInputProcessor extends GameInputProcessor
; jfield UnitGameInputProcessor unitLayer
Global UnitGameInputProcessor__sinit% = 0
Function UnitGameInputProcessor__clinit%()
    If (UnitGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    UnitGameInputProcessor__sinit = 1
    GameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function UnitGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function UnitGameInputProcessor__init_1%(this%, p_unitLayer%)
    Local l_unitLayer%
    l_unitLayer = p_unitLayer
    GameInputProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitGameInputProcessor__initFields(this)
    UnitGameInputProcessor__uset_unitLayer(this, l_unitLayer)
    Return 0
    Return 0
End Function
Function UnitGameInputProcessor__new_1%(p_unitLayer%)
    Local this%
    UnitGameInputProcessor__clinit()
    this = jnew(jcid_UnitGameInputProcessor, jsize_UnitGameInputProcessor)
    UnitGameInputProcessor__init_1(this, p_unitLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

