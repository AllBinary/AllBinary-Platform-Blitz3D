; jpackage org.allbinary.game.layer.special
; jclass SpecialLeftGameInputInterfaceProcessor extends SpecialGameInputInterfaceProcessor
Global SpecialLeftGameInputInterfaceProcessor__sinit% = 0
Function SpecialLeftGameInputInterfaceProcessor__clinit%()
    If (SpecialLeftGameInputInterfaceProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialLeftGameInputInterfaceProcessor__sinit = 1
    SpecialGameInputInterfaceProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialLeftGameInputInterfaceProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialLeftGameInputInterfaceProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputInterfaceProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialLeftGameInputInterfaceProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialLeftGameInputInterfaceProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialLeftGameInputInterfaceProcessor__clinit()
    this = jnew(jcid_SpecialLeftGameInputInterfaceProcessor, jsize_SpecialLeftGameInputInterfaceProcessor)
    SpecialLeftGameInputInterfaceProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialLeftGameInputInterfaceProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_left_0(SpecialLeftGameInputInterfaceProcessor__uget_specialGameInputInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

