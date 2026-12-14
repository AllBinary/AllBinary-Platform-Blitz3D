; jpackage org.allbinary.game.layer.special
; jclass Special4GameInputProcessor extends SpecialGameInputProcessor
Global Special4GameInputProcessor__sinit% = 0
Function Special4GameInputProcessor__clinit%()
    If (Special4GameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    Special4GameInputProcessor__sinit = 1
    SpecialGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function Special4GameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function Special4GameInputProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Special4GameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function Special4GameInputProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    Special4GameInputProcessor__clinit()
    this = jnew(jcid_Special4GameInputProcessor, jsize_Special4GameInputProcessor)
    Special4GameInputProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Special4GameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_special4_2__hOO__xAllBinaryLayerManager_GameKeyEvent(Special4GameInputProcessor__uget_collidableDestroyableDamageableLayer(this), l_allbinaryLayerManager, l_gameKeyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

