; jpackage org.allbinary.game.layer.special
; jclass SpecialAnalogUpGameInputProcessor extends SpecialGameInputProcessor
Global SpecialAnalogUpGameInputProcessor__sinit% = 0
Function SpecialAnalogUpGameInputProcessor__clinit%()
    If (SpecialAnalogUpGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialAnalogUpGameInputProcessor__sinit = 1
    SpecialGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialAnalogUpGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialAnalogUpGameInputProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialAnalogUpGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialAnalogUpGameInputProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialAnalogUpGameInputProcessor__clinit()
    this = jnew(jcid_SpecialAnalogUpGameInputProcessor, jsize_SpecialAnalogUpGameInputProcessor)
    SpecialAnalogUpGameInputProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialAnalogUpGameInputProcessor__m_processAnalog_3__pOOI%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%, p_yAnalogValue%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%, l_yAnalogValue%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    l_yAnalogValue = p_yAnalogValue
    jm_upAnalog_1__hI(SpecialAnalogUpGameInputProcessor__uget_collidableDestroyableDamageableLayer(this), l_yAnalogValue)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

