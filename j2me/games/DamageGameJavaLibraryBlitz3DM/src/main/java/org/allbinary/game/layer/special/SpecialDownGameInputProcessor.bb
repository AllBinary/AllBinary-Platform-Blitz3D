; jpackage org.allbinary.game.layer.special
; jclass SpecialDownGameInputProcessor extends SpecialGameInputProcessor
Global SpecialDownGameInputProcessor__sinit% = 0
Function SpecialDownGameInputProcessor__clinit%()
    If (SpecialDownGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialDownGameInputProcessor__sinit = 1
    SpecialGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialDownGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialDownGameInputProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialDownGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialDownGameInputProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialDownGameInputProcessor__clinit()
    this = jnew(jcid_SpecialDownGameInputProcessor, jsize_SpecialDownGameInputProcessor)
    SpecialDownGameInputProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialDownGameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_down_0(SpecialDownGameInputProcessor__uget_collidableDestroyableDamageableLayer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

