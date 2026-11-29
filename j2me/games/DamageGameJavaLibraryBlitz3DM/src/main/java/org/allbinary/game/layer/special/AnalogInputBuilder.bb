; jpackage org.allbinary.game.layer.special
; jclass AnalogInputBuilder extends Object
Global AnalogInputBuilder__sinit% = 0
Global AnalogInputBuilder__sv_instance% = 0
Function AnalogInputBuilder__sget_instance%()
    AnalogInputBuilder__clinit()
    Return AnalogInputBuilder__sv_instance
    Return 0
End Function
Function AnalogInputBuilder__sset_instance%(v%)
    AnalogInputBuilder__clinit()
    AnalogInputBuilder__sv_instance = v
    Return v
    Return 0
End Function
Function AnalogInputBuilder__clinit%()
    If (AnalogInputBuilder__sinit <> 0) Then
        Return 0
    EndIf
    AnalogInputBuilder__sinit = 1
    Object__clinit()
    AnalogInputBuilder__sv_instance = AnalogInputBuilder__new_0()
    Return 0
    Return 0
End Function
Function AnalogInputBuilder__initFields%(this%)
    Return 0
    Return 0
End Function
Function AnalogInputBuilder__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AnalogInputBuilder__initFields(this)
    Return 0
End Function
Function AnalogInputBuilder__new_0%()
    Local this%
    AnalogInputBuilder__clinit()
    this = jnew(jcid_AnalogInputBuilder, jsize_AnalogInputBuilder)
    AnalogInputBuilder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AnalogInputBuilder__s_getInstance_0%()
    AnalogInputBuilder__clinit()
    Return AnalogInputBuilder__sget_instance()
    Return 0
    Return 0
End Function
Function AnalogInputBuilder__m_disable_2__pAO%(this%, p_inputProcessorArray%, p_collidableDestroyableDamageableLayer%)
    Local l_inputProcessorArray%, l_collidableDestroyableDamageableLayer%
    l_inputProcessorArray = p_inputProcessorArray
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    jr_aset(l_inputProcessorArray, Canvas__sget_UP(), SpecialUpGameInputProcessor__new_1(l_collidableDestroyableDamageableLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_inputProcessorArray, Canvas__sget_DOWN(), SpecialDownGameInputProcessor__new_1(l_collidableDestroyableDamageableLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_inputProcessorArray, Canvas__sget_RIGHT(), SpecialRightGameInputProcessor__new_1(l_collidableDestroyableDamageableLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_inputProcessorArray, Canvas__sget_LEFT(), SpecialLeftGameInputProcessor__new_1(l_collidableDestroyableDamageableLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_inputProcessorArray, Canvas__sget_KEY_NUM0(), Special1GameInputProcessor__new_1(l_collidableDestroyableDamageableLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_inputProcessorArray, Canvas__sget_KEY_NUM5(), Special3GameInputProcessor__new_1(l_collidableDestroyableDamageableLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AnalogInputBuilder__m_enable_2__pAO%(this%, p_inputProcessorArray%, p_collidableDestroyableDamageableLayer%)
    Local l_inputProcessorArray%, l_collidableDestroyableDamageableLayer%
    l_inputProcessorArray = p_inputProcessorArray
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    jr_aset(l_inputProcessorArray, Canvas__sget_UP(), SpecialAnalogUpGameInputProcessor__new_1(l_collidableDestroyableDamageableLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_inputProcessorArray, Canvas__sget_DOWN(), SpecialAnalogDownGameInputProcessor__new_1(l_collidableDestroyableDamageableLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_inputProcessorArray, Canvas__sget_RIGHT(), SpecialAnalogRightGameInputProcessor__new_1(l_collidableDestroyableDamageableLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_inputProcessorArray, Canvas__sget_LEFT(), SpecialAnalogLeftGameInputProcessor__new_1(l_collidableDestroyableDamageableLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_inputProcessorArray, Canvas__sget_KEY_NUM0(), SpecialAnalogLeftTriggerGameInputProcessor__new_1(l_collidableDestroyableDamageableLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_inputProcessorArray, Canvas__sget_KEY_NUM5(), SpecialAnalogRightTriggerGameInputProcessor__new_1(l_collidableDestroyableDamageableLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

