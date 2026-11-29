; jpackage org.allbinary.game.layer.special
; jclass SpecialAnalogRightGameInputProcessor extends SpecialGameInputProcessor
Global SpecialAnalogRightGameInputProcessor__sinit% = 0
Function SpecialAnalogRightGameInputProcessor__clinit%()
    If (SpecialAnalogRightGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialAnalogRightGameInputProcessor__sinit = 1
    SpecialGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialAnalogRightGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialAnalogRightGameInputProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialAnalogRightGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialAnalogRightGameInputProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialAnalogRightGameInputProcessor__clinit()
    this = jnew(jcid_SpecialAnalogRightGameInputProcessor, jsize_SpecialAnalogRightGameInputProcessor)
    SpecialAnalogRightGameInputProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialAnalogRightGameInputProcessor__m_processAnalog_3__pOOI%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%, p_xAnalogValue%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%, l_xAnalogValue%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    l_xAnalogValue = p_xAnalogValue
    jm_rightAnalog_1__hI(SpecialAnalogRightGameInputProcessor__uget_collidableDestroyableDamageableLayer(this), l_xAnalogValue)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

