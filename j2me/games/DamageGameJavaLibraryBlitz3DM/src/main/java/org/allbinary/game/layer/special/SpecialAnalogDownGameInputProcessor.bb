; jpackage org.allbinary.game.layer.special
; jclass SpecialAnalogDownGameInputProcessor extends SpecialGameInputProcessor
Global SpecialAnalogDownGameInputProcessor__sinit% = 0
Function SpecialAnalogDownGameInputProcessor__clinit%()
    If (SpecialAnalogDownGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialAnalogDownGameInputProcessor__sinit = 1
    SpecialGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialAnalogDownGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialAnalogDownGameInputProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialAnalogDownGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialAnalogDownGameInputProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialAnalogDownGameInputProcessor__clinit()
    this = jnew(jcid_SpecialAnalogDownGameInputProcessor, jsize_SpecialAnalogDownGameInputProcessor)
    SpecialAnalogDownGameInputProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialAnalogDownGameInputProcessor__m_processAnalog_3__pOOI%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%, p_yAnalogValue%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%, l_yAnalogValue%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    l_yAnalogValue = p_yAnalogValue
    jm_downAnalog_1__hI(SpecialAnalogDownGameInputProcessor__uget_collidableDestroyableDamageableLayer(this), l_yAnalogValue)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

