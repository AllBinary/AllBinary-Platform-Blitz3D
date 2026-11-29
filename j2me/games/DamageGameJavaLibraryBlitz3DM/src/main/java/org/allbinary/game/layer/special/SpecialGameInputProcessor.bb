; jpackage org.allbinary.game.layer.special
; jclass SpecialGameInputProcessor extends GameInputProcessor
; jfield SpecialGameInputProcessor collidableDestroyableDamageableLayer
Global SpecialGameInputProcessor__sinit% = 0
Function SpecialGameInputProcessor__clinit%()
    If (SpecialGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialGameInputProcessor__sinit = 1
    GameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialGameInputProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    GameInputProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialGameInputProcessor__initFields(this)
    SpecialGameInputProcessor__uset_collidableDestroyableDamageableLayer(this, l_collidableDestroyableDamageableLayer)
    Return 0
    Return 0
End Function
Function SpecialGameInputProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialGameInputProcessor__clinit()
    this = jnew(jcid_SpecialGameInputProcessor, jsize_SpecialGameInputProcessor)
    SpecialGameInputProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

