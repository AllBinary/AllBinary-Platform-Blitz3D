; jpackage org.allbinary.game.layer.special
; jclass SpecialFireGameInputInterfaceProcessor extends SpecialGameInputInterfaceProcessor
Global SpecialFireGameInputInterfaceProcessor__sinit% = 0
Function SpecialFireGameInputInterfaceProcessor__clinit%()
    If (SpecialFireGameInputInterfaceProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialFireGameInputInterfaceProcessor__sinit = 1
    SpecialGameInputInterfaceProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialFireGameInputInterfaceProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialFireGameInputInterfaceProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputInterfaceProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialFireGameInputInterfaceProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialFireGameInputInterfaceProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialFireGameInputInterfaceProcessor__clinit()
    this = jnew(jcid_SpecialFireGameInputInterfaceProcessor, jsize_SpecialFireGameInputInterfaceProcessor)
    SpecialFireGameInputInterfaceProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialFireGameInputInterfaceProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_fire_2__hOO__xAllBinaryLayerManager_GameKeyEvent(SpecialFireGameInputInterfaceProcessor__uget_specialGameInputInterface(this), l_allbinaryLayerManager, l_gameKeyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

