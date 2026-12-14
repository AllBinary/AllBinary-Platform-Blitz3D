; jpackage org.allbinary.game.layer.special
; jclass SpecialFireGameInputProcessor extends SpecialGameInputProcessor
Global SpecialFireGameInputProcessor__sinit% = 0
Function SpecialFireGameInputProcessor__clinit%()
    If (SpecialFireGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialFireGameInputProcessor__sinit = 1
    SpecialGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialFireGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialFireGameInputProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialFireGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialFireGameInputProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialFireGameInputProcessor__clinit()
    this = jnew(jcid_SpecialFireGameInputProcessor, jsize_SpecialFireGameInputProcessor)
    SpecialFireGameInputProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialFireGameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_fire_2__hOO__xAllBinaryLayerManager_GameKeyEvent(SpecialFireGameInputProcessor__uget_collidableDestroyableDamageableLayer(this), l_allbinaryLayerManager, l_gameKeyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

