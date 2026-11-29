; jpackage org.allbinary.game.layer.special
; jclass SpecialStrafeLeftGameInputProcessor extends SpecialGameInputProcessor
Global SpecialStrafeLeftGameInputProcessor__sinit% = 0
Function SpecialStrafeLeftGameInputProcessor__clinit%()
    If (SpecialStrafeLeftGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialStrafeLeftGameInputProcessor__sinit = 1
    SpecialGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialStrafeLeftGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialStrafeLeftGameInputProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialStrafeLeftGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialStrafeLeftGameInputProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialStrafeLeftGameInputProcessor__clinit()
    this = jnew(jcid_SpecialStrafeLeftGameInputProcessor, jsize_SpecialStrafeLeftGameInputProcessor)
    SpecialStrafeLeftGameInputProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialStrafeLeftGameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_strafeLeft_0(SpecialStrafeLeftGameInputProcessor__uget_collidableDestroyableDamageableLayer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

