; jpackage org.allbinary.logic.math
; jclass BasicDecimal extends Object
; jfield BasicDecimal units scaled factor factorValue
Global BasicDecimal__sinit% = 0
Global BasicDecimal__sv_ZERO_BIGDECIMAL% = 0
Function BasicDecimal__sget_ZERO_BIGDECIMAL%()
    BasicDecimal__clinit()
    Return BasicDecimal__sv_ZERO_BIGDECIMAL
    Return 0
End Function
Function BasicDecimal__sset_ZERO_BIGDECIMAL%(v%)
    BasicDecimal__clinit()
    BasicDecimal__sv_ZERO_BIGDECIMAL = v
    Return v
    Return 0
End Function
Function BasicDecimal__clinit%()
    If (BasicDecimal__sinit <> 0) Then
        Return 0
    EndIf
    BasicDecimal__sinit = 1
    Object__clinit()
    BasicDecimal__sv_ZERO_BIGDECIMAL = BasicDecimal__new_1(0)
    Return 0
    Return 0
End Function
Function BasicDecimal__initFields%(this%)
    BasicDecimal__uset_factor(this, jgetf_DEFAULT_SCALE_FACTOR(ScaleFactorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicDecimal__uset_factorValue(this, jgetf_DEFAULT_SCALE_VALUE(ScaleFactorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicDecimal__s_createBigDecimal_1__pO%(p_bigDecimal%)
    Local l_bigDecimal%
    BasicDecimal__clinit()
    l_bigDecimal = p_bigDecimal
    Return BasicDecimal__new_1(jm_getUnscaled_0(l_bigDecimal))
    Return 0
    Return 0
End Function
Function BasicDecimal__init_1%(this%, p_units%)
    Local l_units%
    l_units = p_units
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicDecimal__initFields(this)
    BasicDecimal__uset_units(this, l_units)
    jm_updateScaled_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicDecimal__new_1%(p_units%)
    Local this%
    BasicDecimal__clinit()
    this = jnew(jcid_BasicDecimal, jsize_BasicDecimal)
    BasicDecimal__init_1(this, p_units)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicDecimal__m_setint_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    BasicDecimal__uset_units(this, l_value)
    jm_updateScaled_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicDecimal__m_setlong_1__pL%(this%, p_value%)
    Local l_value%
    l_value = p_value
    BasicDecimal__uset_units(this, l_value)
    jm_updateScaled_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicDecimal__m_set_1__pO%(this%, p_bigDecimal%)
    Local l_bigDecimal%
    l_bigDecimal = p_bigDecimal
    BasicDecimal__uset_units(this, jm_getUnscaled_0(l_bigDecimal))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateScaled_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicDecimal__m_addint_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    BasicDecimal__uset_units(this, (BasicDecimal__uget_units(this) + l_value))
    jm_updateScaled_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicDecimal__m_addlong_1__pL%(this%, p_value%)
    Local l_value%
    l_value = p_value
    BasicDecimal__uset_units(this, (BasicDecimal__uget_units(this) + l_value))
    jm_updateScaled_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicDecimal__m_add_1__pO%(this%, p_bigDecimal%)
    Local l_bigDecimal%
    l_bigDecimal = p_bigDecimal
    BasicDecimal__uset_units(this, (BasicDecimal__uget_units(this) + jm_getUnscaled_0(l_bigDecimal)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateScaled_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicDecimal__m_subtractint_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    BasicDecimal__uset_units(this, (BasicDecimal__uget_units(this) - l_value))
    jm_updateScaled_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicDecimal__m_subtractlong_1__pL%(this%, p_value%)
    Local l_value%
    l_value = p_value
    BasicDecimal__uset_units(this, (BasicDecimal__uget_units(this) - l_value))
    jm_updateScaled_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicDecimal__m_subtract_1__pO%(this%, p_bigDecimal%)
    Local l_bigDecimal%
    l_bigDecimal = p_bigDecimal
    BasicDecimal__uset_units(this, (BasicDecimal__uget_units(this) - jm_getUnscaled_0(l_bigDecimal)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateScaled_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicDecimal__m_multiplyint_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    BasicDecimal__uset_units(this, (BasicDecimal__uget_units(this) * l_value))
    jm_updateScaled_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicDecimal__m_multiplylong_1__pL%(this%, p_value%)
    Local l_value%
    l_value = p_value
    BasicDecimal__uset_units(this, (BasicDecimal__uget_units(this) * l_value))
    jm_updateScaled_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicDecimal__m_multiply_1__pO%(this%, p_bigDecimal%)
    Local l_bigDecimal%
    l_bigDecimal = p_bigDecimal
    BasicDecimal__uset_units(this, (BasicDecimal__uget_units(this) * jm_getUnscaled_0(l_bigDecimal)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateScaled_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicDecimal__m_divideint_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    BasicDecimal__uset_units(this, jldiv(BasicDecimal__uget_units(this), l_value))
    jm_updateScaled_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicDecimal__m_dividelong_1__pL%(this%, p_value%)
    Local l_value%
    l_value = p_value
    BasicDecimal__uset_units(this, jldiv(BasicDecimal__uget_units(this), l_value))
    jm_updateScaled_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicDecimal__m_divide_1__pO%(this%, p_bigDecimal%)
    Local l_bigDecimal%
    l_bigDecimal = p_bigDecimal
    BasicDecimal__uset_units(this, jldiv(BasicDecimal__uget_units(this), jm_getUnscaled_0(l_bigDecimal)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateScaled_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicDecimal__m_getUnscaled_0%(this%)
    Return BasicDecimal__uget_units(this)
    Return 0
    Return 0
End Function
Function BasicDecimal__m_updateScaled_0%(this%)
    BasicDecimal__uset_scaled(this, (jldiv(BasicDecimal__uget_units(this), BasicDecimal__uget_factorValue(this))))
    Return 0
    Return 0
End Function
Function BasicDecimal__m_getScaled_0%(this%)
    Return BasicDecimal__uget_scaled(this)
    Return 0
    Return 0
End Function
Function BasicDecimal__m_toString_0%(this%)
    Return jr_strOfLong(BasicDecimal__uget_units(this))
    Return 0
    Return 0
End Function
Function BasicDecimal__m_getScaledFactor_0%(this%)
    Return BasicDecimal__uget_factor(this)
    Return 0
    Return 0
End Function
Function BasicDecimal__m_getScaledFactorValue_0%(this%)
    Return BasicDecimal__uget_factorValue(this)
    Return 0
    Return 0
End Function

