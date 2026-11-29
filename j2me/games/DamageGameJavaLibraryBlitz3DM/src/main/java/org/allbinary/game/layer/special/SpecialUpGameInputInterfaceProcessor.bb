; jpackage org.allbinary.game.layer.special
; jclass SpecialUpGameInputInterfaceProcessor extends SpecialGameInputInterfaceProcessor
Global SpecialUpGameInputInterfaceProcessor__sinit% = 0
Function SpecialUpGameInputInterfaceProcessor__clinit%()
    If (SpecialUpGameInputInterfaceProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialUpGameInputInterfaceProcessor__sinit = 1
    SpecialGameInputInterfaceProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialUpGameInputInterfaceProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialUpGameInputInterfaceProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputInterfaceProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialUpGameInputInterfaceProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialUpGameInputInterfaceProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialUpGameInputInterfaceProcessor__clinit()
    this = jnew(jcid_SpecialUpGameInputInterfaceProcessor, jsize_SpecialUpGameInputInterfaceProcessor)
    SpecialUpGameInputInterfaceProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialUpGameInputInterfaceProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_up_0(SpecialUpGameInputInterfaceProcessor__uget_specialGameInputInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

