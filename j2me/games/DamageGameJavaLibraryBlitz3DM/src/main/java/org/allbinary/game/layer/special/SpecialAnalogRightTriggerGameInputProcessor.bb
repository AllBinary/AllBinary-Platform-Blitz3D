; jpackage org.allbinary.game.layer.special
; jclass SpecialAnalogRightTriggerGameInputProcessor extends SpecialGameInputProcessor
Global SpecialAnalogRightTriggerGameInputProcessor__sinit% = 0
Function SpecialAnalogRightTriggerGameInputProcessor__clinit%()
    If (SpecialAnalogRightTriggerGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SpecialAnalogRightTriggerGameInputProcessor__sinit = 1
    SpecialGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function SpecialAnalogRightTriggerGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialAnalogRightTriggerGameInputProcessor__init_1%(this%, p_collidableDestroyableDamageableLayer%)
    Local l_collidableDestroyableDamageableLayer%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    SpecialGameInputProcessor__init_1(this, l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialAnalogRightTriggerGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialAnalogRightTriggerGameInputProcessor__new_1%(p_collidableDestroyableDamageableLayer%)
    Local this%
    SpecialAnalogRightTriggerGameInputProcessor__clinit()
    this = jnew(jcid_SpecialAnalogRightTriggerGameInputProcessor, jsize_SpecialAnalogRightTriggerGameInputProcessor)
    SpecialAnalogRightTriggerGameInputProcessor__init_1(this, p_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialAnalogRightTriggerGameInputProcessor__m_processAnalog_3__pOOI%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%, p_yAnalogValue%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%, l_yAnalogValue%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    l_yAnalogValue = p_yAnalogValue
    jm_rightTrigger_3__hOOI__xAllBinaryLayerManager_GameKeyEvent_int(SpecialAnalogRightTriggerGameInputProcessor__uget_collidableDestroyableDamageableLayer(this), l_allbinaryLayerManager, l_gameKeyEvent, l_yAnalogValue)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

