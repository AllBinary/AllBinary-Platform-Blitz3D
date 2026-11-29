; jpackage org.allbinary.game.layer.special
; jclass SpecialRightGameInputInterfaceProcessor extends SpecialGameInputInterfaceProcessor
Global SpecialRightGameInputInterfaceProcessor__sinit% = 0
Function SpecialRightGameInputInterfaceProcessor__clinit%()
    If (SpecialRightGameInputInterfaceProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialRightGameInputInterfaceProcessor__sinit = 1
    SpecialGameInputInterfaceProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialRightGameInputInterfaceProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialRightGameInputInterfaceProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputInterfaceProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialRightGameInputInterfaceProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialRightGameInputInterfaceProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialRightGameInputInterfaceProcessor__clinit()
    this = jnew(jcid_SpecialRightGameInputInterfaceProcessor, jsize_SpecialRightGameInputInterfaceProcessor)
    SpecialRightGameInputInterfaceProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialRightGameInputInterfaceProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_right_0(SpecialRightGameInputInterfaceProcessor__uget_specialGameInputInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

