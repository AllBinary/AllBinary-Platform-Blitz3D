; jpackage org.allbinary.game.layer.special
; jclass SpecialAnalogLeftGameInputProcessor extends SpecialGameInputProcessor
Global SpecialAnalogLeftGameInputProcessor__sinit% = 0
Function SpecialAnalogLeftGameInputProcessor__clinit%()
    If (SpecialAnalogLeftGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialAnalogLeftGameInputProcessor__sinit = 1
    SpecialGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialAnalogLeftGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialAnalogLeftGameInputProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialAnalogLeftGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialAnalogLeftGameInputProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialAnalogLeftGameInputProcessor__clinit()
    this = jnew(jcid_SpecialAnalogLeftGameInputProcessor, jsize_SpecialAnalogLeftGameInputProcessor)
    SpecialAnalogLeftGameInputProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialAnalogLeftGameInputProcessor__m_processAnalog_3__pOOI%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%, p_xAnalogValue%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%, l_xAnalogValue%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    l_xAnalogValue = p_xAnalogValue
    jm_leftAnalog_1__hI(SpecialAnalogLeftGameInputProcessor__uget_collidableDestroyableDamageableLayer(this), l_xAnalogValue)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

