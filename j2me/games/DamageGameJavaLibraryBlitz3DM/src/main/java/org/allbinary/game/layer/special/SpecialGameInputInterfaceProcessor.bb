; jpackage org.allbinary.game.layer.special
; jclass SpecialGameInputInterfaceProcessor extends GameInputProcessor
; jfield SpecialGameInputInterfaceProcessor specialGameInputInterface
Global SpecialGameInputInterfaceProcessor__sinit% = 0
Function SpecialGameInputInterfaceProcessor__clinit%()
    If (SpecialGameInputInterfaceProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialGameInputInterfaceProcessor__sinit = 1
    GameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialGameInputInterfaceProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialGameInputInterfaceProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    GameInputProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialGameInputInterfaceProcessor__initFields(this)
    SpecialGameInputInterfaceProcessor__uset_specialGameInputInterface(this, l_collidableDestroyableDamageableLayer)
    Return 0
    Return 0
End Function
Function SpecialGameInputInterfaceProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialGameInputInterfaceProcessor__clinit()
    this = jnew(jcid_SpecialGameInputInterfaceProcessor, jsize_SpecialGameInputInterfaceProcessor)
    SpecialGameInputInterfaceProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

