; jpackage org.allbinary.game.configuration
; jclass GameConfiguration extends Object
; jfield GameConfiguration name defaultValue value minValue maxValue modifiable
Global GameConfiguration__sinit% = 0
Global GameConfiguration__sv_MIN_VALUE% = 0
Function GameConfiguration__sget_MIN_VALUE%()
    GameConfiguration__clinit()
    Return GameConfiguration__sv_MIN_VALUE
    Return 0
End Function
Function GameConfiguration__sset_MIN_VALUE%(v%)
    GameConfiguration__clinit()
    GameConfiguration__sv_MIN_VALUE = v
    Return v
    Return 0
End Function
Function GameConfiguration__clinit%()
    If (GameConfiguration__sinit <> 0) Then
        Return 0
    EndIf
    GameConfiguration__sinit = 1
    Object__clinit()
    GameConfiguration__sv_MIN_VALUE = Integer__new_1(Integer__sget_MIN_VALUE())
    Return 0
    Return 0
End Function
Function GameConfiguration__initFields%(this%)
    GameConfiguration__uset_name(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfiguration__uset_defaultValue(this, jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfiguration__uset_value(this, GameConfiguration__sget_MIN_VALUE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfiguration__uset_minValue(this, GameConfiguration__uget_defaultValue(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfiguration__uset_maxValue(this, GameConfiguration__uget_defaultValue(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfiguration__uset_modifiable(this, jgetf_TRUE(BooleanFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameConfiguration__init_4%(this%, p_name%, p_defaultValue%, p_minValue%, p_maxValue%)
    Local l_name%, l_defaultValue%, l_minValue%, l_maxValue%
    l_name = p_name
    l_defaultValue = p_defaultValue
    l_minValue = p_minValue
    l_maxValue = p_maxValue
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfiguration__initFields(this)
    jm_setName_1__hS(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setDefaultValue_1__hO__xInteger(this, l_defaultValue)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfiguration__uset_value(this, jm_getDefaultValue_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinValue_1__hO__xInteger(this, l_minValue)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxValue_1__hO__xInteger(this, l_maxValue)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(jm_getHashtable_0(GameConfigurationSingleton__s_getInstance_0()), jm_getName_0(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameConfiguration__new_4%(p_name%, p_defaultValue%, p_minValue%, p_maxValue%)
    Local this%
    GameConfiguration__clinit()
    this = jnew(jcid_GameConfiguration, jsize_GameConfiguration)
    GameConfiguration__init_4(this, p_name, p_defaultValue, p_minValue, p_maxValue)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameConfiguration__m_setValue_1__pO%(this%, p_value%)
    Local l_value%, l_oldValue%
    l_value = p_value
    If (GameConfiguration__uget_value(this) <> l_value) Then
        l_oldValue = GameConfiguration__uget_value(this)
        GameConfiguration__uset_value(this, l_value)
        jm_fireEvent_1__hO__xGameFeatureEvent(GameFeatureEventHandler__s_getInstance_0(), GameFeatureEvent__new_2(this, jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), GameConfiguration__uget_name(this)), jr_str(jls_2f1c2c7ffcbfc80a)), jm_intValue_0(l_oldValue)), jr_str(jls_3501c7e67e015090)), jm_intValue_0(GameConfiguration__uget_value(this))))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GameConfiguration__m_getValue_0%(this%)
    Return GameConfiguration__uget_value(this)
    Return 0
    Return 0
End Function
Function GameConfiguration__m_setMaxValue_1__pO%(this%, p_maxValue%)
    Local l_maxValue%
    l_maxValue = p_maxValue
    GameConfiguration__uset_maxValue(this, l_maxValue)
    Return 0
    Return 0
End Function
Function GameConfiguration__m_getMaxValue_0%(this%)
    Return GameConfiguration__uget_maxValue(this)
    Return 0
    Return 0
End Function
Function GameConfiguration__m_setMinValue_1__pO%(this%, p_minValue%)
    Local l_minValue%
    l_minValue = p_minValue
    GameConfiguration__uset_minValue(this, l_minValue)
    Return 0
    Return 0
End Function
Function GameConfiguration__m_getMinValue_0%(this%)
    Return GameConfiguration__uget_minValue(this)
    Return 0
    Return 0
End Function
Function GameConfiguration__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    GameConfiguration__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function GameConfiguration__m_getName_0%(this%)
    Return GameConfiguration__uget_name(this)
    Return 0
    Return 0
End Function
Function GameConfiguration__m_setDefaultValue_1__pO%(this%, p_defaultValue%)
    Local l_defaultValue%
    l_defaultValue = p_defaultValue
    GameConfiguration__uset_defaultValue(this, l_defaultValue)
    Return 0
    Return 0
End Function
Function GameConfiguration__m_getDefaultValue_0%(this%)
    Return GameConfiguration__uget_defaultValue(this)
    Return 0
    Return 0
End Function
Function GameConfiguration__m_setDefault_0%(this%)
    jm_setValue_1__hO(this, jm_getDefaultValue_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameConfiguration__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_ade219425cdcce27))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, GameConfiguration__uget_name(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_4261a30e9212dc20))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getMinValue_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_2a9ad37cf738642d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getMaxValue_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_fd76f8f0567c8829))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getValue_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_3b63f4ec34ed3495))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getDefaultValue_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_5d3de125213d4a9e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_booleanValue_0(jm_isModifiable_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function GameConfiguration__m_setModifiable_1__pO%(this%, p_modifiable%)
    Local l_modifiable%
    l_modifiable = p_modifiable
    GameConfiguration__uset_modifiable(this, l_modifiable)
    Return 0
    Return 0
End Function
Function GameConfiguration__m_isModifiable_0%(this%)
    Return GameConfiguration__uget_modifiable(this)
    Return 0
    Return 0
End Function
; jstr jls_2a9ad37cf738642d " Max: "
; jstr jls_2f1c2c7ffcbfc80a " value: from: "
; jstr jls_3501c7e67e015090 " to "
; jstr jls_3b63f4ec34ed3495 " Default: "
; jstr jls_4261a30e9212dc20 " Min: "
; jstr jls_5d3de125213d4a9e " Modifiable: "
; jstr jls_ade219425cdcce27 "Name: "
; jstr jls_fd76f8f0567c8829 " Value: "

