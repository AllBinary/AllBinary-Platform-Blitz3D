; jpackage org.allbinary.game.layer.special
; jclass SpecialRightGameInputProcessor extends SpecialGameInputProcessor
Global SpecialRightGameInputProcessor__sinit% = 0
Function SpecialRightGameInputProcessor__clinit%()
    If (SpecialRightGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialRightGameInputProcessor__sinit = 1
    SpecialGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialRightGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialRightGameInputProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialRightGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialRightGameInputProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialRightGameInputProcessor__clinit()
    this = jnew(jcid_SpecialRightGameInputProcessor, jsize_SpecialRightGameInputProcessor)
    SpecialRightGameInputProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialRightGameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_right_0(SpecialRightGameInputProcessor__uget_collidableDestroyableDamageableLayer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

