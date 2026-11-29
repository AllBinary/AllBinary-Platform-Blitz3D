; jpackage org.allbinary.game.layer.special
; jclass SpecialLeftGameInputProcessor extends SpecialGameInputProcessor
Global SpecialLeftGameInputProcessor__sinit% = 0
Function SpecialLeftGameInputProcessor__clinit%()
    If (SpecialLeftGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialLeftGameInputProcessor__sinit = 1
    SpecialGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialLeftGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialLeftGameInputProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialLeftGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialLeftGameInputProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialLeftGameInputProcessor__clinit()
    this = jnew(jcid_SpecialLeftGameInputProcessor, jsize_SpecialLeftGameInputProcessor)
    SpecialLeftGameInputProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialLeftGameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_left_0(SpecialLeftGameInputProcessor__uget_collidableDestroyableDamageableLayer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

