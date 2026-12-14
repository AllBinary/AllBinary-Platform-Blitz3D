; jpackage org.allbinary.game.layer.special
; jclass Special1GameInputProcessor extends SpecialGameInputProcessor
Global Special1GameInputProcessor__sinit% = 0
Function Special1GameInputProcessor__clinit%()
    If (Special1GameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    Special1GameInputProcessor__sinit = 1
    SpecialGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function Special1GameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function Special1GameInputProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Special1GameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function Special1GameInputProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    Special1GameInputProcessor__clinit()
    this = jnew(jcid_Special1GameInputProcessor, jsize_Special1GameInputProcessor)
    Special1GameInputProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Special1GameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_special1_2__hOO__xAllBinaryLayerManager_GameKeyEvent(Special1GameInputProcessor__uget_collidableDestroyableDamageableLayer(this), l_allbinaryLayerManager, l_gameKeyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

