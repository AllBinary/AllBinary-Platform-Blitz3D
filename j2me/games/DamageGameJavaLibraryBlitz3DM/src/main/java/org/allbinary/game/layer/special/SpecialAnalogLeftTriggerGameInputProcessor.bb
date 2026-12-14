; jpackage org.allbinary.game.layer.special
; jclass SpecialAnalogLeftTriggerGameInputProcessor extends SpecialGameInputProcessor
Global SpecialAnalogLeftTriggerGameInputProcessor__sinit% = 0
Function SpecialAnalogLeftTriggerGameInputProcessor__clinit%()
    If (SpecialAnalogLeftTriggerGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialAnalogLeftTriggerGameInputProcessor__sinit = 1
    SpecialGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialAnalogLeftTriggerGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialAnalogLeftTriggerGameInputProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialAnalogLeftTriggerGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialAnalogLeftTriggerGameInputProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialAnalogLeftTriggerGameInputProcessor__clinit()
    this = jnew(jcid_SpecialAnalogLeftTriggerGameInputProcessor, jsize_SpecialAnalogLeftTriggerGameInputProcessor)
    SpecialAnalogLeftTriggerGameInputProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialAnalogLeftTriggerGameInputProcessor__m_processAnalog_3__pOOI%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%, p_yAnalogValue%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%, l_yAnalogValue%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    l_yAnalogValue = p_yAnalogValue
    jm_leftTrigger_3__hOOI__xAllBinaryLayerManager_GameKeyEvent_int(SpecialAnalogLeftTriggerGameInputProcessor__uget_collidableDestroyableDamageableLayer(this), l_allbinaryLayerManager, l_gameKeyEvent, l_yAnalogValue)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

