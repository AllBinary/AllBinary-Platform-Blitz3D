; jpackage org.allbinary.game.layer.special
; jclass SpecialUpGameInputProcessor extends SpecialGameInputProcessor
Global SpecialUpGameInputProcessor__sinit% = 0
Function SpecialUpGameInputProcessor__clinit%()
    If (SpecialUpGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialUpGameInputProcessor__sinit = 1
    SpecialGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialUpGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialUpGameInputProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialUpGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialUpGameInputProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialUpGameInputProcessor__clinit()
    this = jnew(jcid_SpecialUpGameInputProcessor, jsize_SpecialUpGameInputProcessor)
    SpecialUpGameInputProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialUpGameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_up_0(SpecialUpGameInputProcessor__uget_collidableDestroyableDamageableLayer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

