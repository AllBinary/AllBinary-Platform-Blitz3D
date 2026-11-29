; jpackage org.allbinary.game.layer.special
; jclass SpecialDownGameInputInterfaceProcessor extends SpecialGameInputInterfaceProcessor
Global SpecialDownGameInputInterfaceProcessor__sinit% = 0
Function SpecialDownGameInputInterfaceProcessor__clinit%()
    If (SpecialDownGameInputInterfaceProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialDownGameInputInterfaceProcessor__sinit = 1
    SpecialGameInputInterfaceProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialDownGameInputInterfaceProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialDownGameInputInterfaceProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputInterfaceProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialDownGameInputInterfaceProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialDownGameInputInterfaceProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialDownGameInputInterfaceProcessor__clinit()
    this = jnew(jcid_SpecialDownGameInputInterfaceProcessor, jsize_SpecialDownGameInputInterfaceProcessor)
    SpecialDownGameInputInterfaceProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialDownGameInputInterfaceProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_down_0(SpecialDownGameInputInterfaceProcessor__uget_specialGameInputInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

