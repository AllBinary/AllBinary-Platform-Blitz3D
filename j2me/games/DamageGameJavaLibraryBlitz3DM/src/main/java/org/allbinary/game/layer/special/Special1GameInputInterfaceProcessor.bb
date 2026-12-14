; jpackage org.allbinary.game.layer.special
; jclass Special1GameInputInterfaceProcessor extends SpecialGameInputInterfaceProcessor
Global Special1GameInputInterfaceProcessor__sinit% = 0
Function Special1GameInputInterfaceProcessor__clinit%()
    If (Special1GameInputInterfaceProcessor__sinit <> 0) Then
        Return 0
    EndIf
    Special1GameInputInterfaceProcessor__sinit = 1
    SpecialGameInputInterfaceProcessor__clinit()
    Return 0
    Return 0
End Function
Function Special1GameInputInterfaceProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function Special1GameInputInterfaceProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputInterfaceProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Special1GameInputInterfaceProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function Special1GameInputInterfaceProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    Special1GameInputInterfaceProcessor__clinit()
    this = jnew(jcid_Special1GameInputInterfaceProcessor, jsize_Special1GameInputInterfaceProcessor)
    Special1GameInputInterfaceProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Special1GameInputInterfaceProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_special1_2__hOO__xAllBinaryLayerManager_GameKeyEvent(Special1GameInputInterfaceProcessor__uget_specialGameInputInterface(this), l_allbinaryLayerManager, l_gameKeyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

