; jpackage org.allbinary.game.layer.special
; jclass SpecialStrafeRightGameInputProcessor extends SpecialGameInputProcessor
Global SpecialStrafeRightGameInputProcessor__sinit% = 0
Function SpecialStrafeRightGameInputProcessor__clinit%()
    If (SpecialStrafeRightGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialStrafeRightGameInputProcessor__sinit = 1
    SpecialGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialStrafeRightGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialStrafeRightGameInputProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialStrafeRightGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialStrafeRightGameInputProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialStrafeRightGameInputProcessor__clinit()
    this = jnew(jcid_SpecialStrafeRightGameInputProcessor, jsize_SpecialStrafeRightGameInputProcessor)
    SpecialStrafeRightGameInputProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialStrafeRightGameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_strafeRight_0(SpecialStrafeRightGameInputProcessor__uget_collidableDestroyableDamageableLayer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

