; jpackage org.allbinary.business.user.commerce.money
; jclass Money extends Object
; jfield Money units DEFAULT_CURRENCY
Global Money__sinit% = 0
Function Money__clinit%()
    If (Money__sinit <> 0) Then
        Return 0
    EndIf
    Money__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Money__initFields%(this%)
    Money__uset_DEFAULT_CURRENCY(this, jr_str(jls_3518f8944d42212d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Money__init_1%(this%, p_money%)
    Local l_money%
    l_money = p_money
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Money__initFields(this)
    Money__uset_units(this, Long__new_1(jm_getUnits_0(l_money)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Money__new_1%(p_money%)
    Local this%
    Money__clinit()
    this = jnew(jcid_Money, jsize_Money)
    Money__init_1(this, p_money)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Money__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Money__initFields(this)
    Money__uset_units(this, Long__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Money__new_0%()
    Local this%
    Money__clinit()
    this = jnew(jcid_Money, jsize_Money)
    Money__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Money__init_b_1%(this%, p_usDollarStr%)
    Local l_usDollarStr%, jt_0%
    l_usDollarStr = p_usDollarStr
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Money__initFields(this)
    jt_0 = (l_usDollarStr <> 0)
    If jt_0 Then
        jt_0 = (jm_isNumber_1__hS(StringValidationUtil__s_getInstance_0(), l_usDollarStr) <> 0)
    EndIf
    If jt_0 Then
        Money__uset_units(this, Long__new_1(Money__u_convertUsdToUnits_1__hS(this, l_usDollarStr)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function Money__new_b_1%(p_usDollarStr%)
    Local this%
    Money__clinit()
    this = jnew(jcid_Money, jsize_Money)
    Money__init_b_1(this, p_usDollarStr)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Money__init_c_1%(this%, p_units%)
    Local l_units%
    l_units = p_units
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Money__initFields(this)
    Money__uset_units(this, Long__new_1(l_units))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Money__new_c_1%(p_units%)
    Local this%
    Money__clinit()
    this = jnew(jcid_Money, jsize_Money)
    Money__init_c_1(this, p_units)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Money__m_isValid_0%(this%)
    Local jt_0%, jt_1%
    jt_0 = (Money__uget_units(this) <> 0)
    If jt_0 Then
        jt_0 = (jm_longValue_0(Money__uget_units(this)) > 0)
    EndIf
    jt_1 = jt_0
    If jt_1 Then
        jt_1 = (jm_longValue_0(Money__uget_units(this)) < Long__sget_MAX_VALUE())
    EndIf
    If jt_1 Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Money__m_add_1__pO%(this%, p_moreMoney%)
    Local l_moreMoney%
    l_moreMoney = p_moreMoney
    jm_add_1__hS(this, jm_toString_0(l_moreMoney))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Money__m_add_1__pS%(this%, p_usDollarStr%)
    Local l_usDollarStr%
    l_usDollarStr = p_usDollarStr
    Money__uset_units(this, Long__new_1((jm_longValue_0(Money__uget_units(this)) + Money__u_convertUsdToUnits_1__hS(this, l_usDollarStr))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Money__m_subtract_1__pS%(this%, p_usDollarStr%)
    Local l_usDollarStr%
    l_usDollarStr = p_usDollarStr
    Money__uset_units(this, Long__new_1((jm_longValue_0(Money__uget_units(this)) - Money__u_convertUsdToUnits_1__hS(this, l_usDollarStr))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Money__m_multiply_1__pO%(this%, p_multiplier%)
    Local l_multiplier%
    l_multiplier = p_multiplier
    Money__uset_units(this, Long__new_1(jm_longValue_0(Float__new_1(jd((jf(jl2d(jm_longValue_0(Money__uget_units(this)))) * jf(jm_floatValue_0(l_multiplier))))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Money__m_multiply_1__pI%(this%, p_multiplier%)
    Local l_multiplier%
    l_multiplier = p_multiplier
    Money__uset_units(this, Long__new_1((jm_longValue_0(Money__uget_units(this)) * l_multiplier)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Money__m_convertUnitsTo_1__pS%(this%, p_currency%)
    Local l_currency%, l_stringBuffer%, l_dollar%, l_cents%
    l_currency = p_currency
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_compareTo_1__hS(l_currency, Money__uget_DEFAULT_CURRENCY(this)) = 0) Then
        l_dollar = jldiv(jm_longValue_0(Money__uget_units(this)), 100)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_cents = (jm_longValue_0(Money__uget_units(this)) - ((l_dollar * 100)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(Long__new_1(l_dollar)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_cents < 10) Then
            jm_append_1__hS(l_stringBuffer, jgetf_ZERO(CommonPhoneStrings__s_getInstance_0()))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(Long__new_1(l_cents)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function Money__m_convertUsdToUnits_1__pS%(this%, p_usDollarStr%)
    Local l_usDollarStr%, l_localUnit%, l_index%, l_stringUtil%, l_dollarStr%, l_centsStr%
    l_usDollarStr = p_usDollarStr
    l_localUnit = 0
    l_index = jm_indexOf_1__hS(l_usDollarStr, jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dollarStr = jgetf_EMPTY_STRING(l_stringUtil)
    l_centsStr = jgetf_EMPTY_STRING(l_stringUtil)
    If (l_index < 1) Then
        l_dollarStr = jr_newString1(l_usDollarStr)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_centsStr = jr_str(jls_b4b147bc52282873)
    Else
        l_dollarStr = jr_newString1(jm_substring_2__hII(l_usDollarStr, 0, l_index))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_centsStr = jr_newString1(jm_substring_1__hI(l_usDollarStr, (l_index + 1)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_localUnit = jm_longValue_0(Long__new_1((jm_longValue_0(Long__new_1(l_dollarStr)) * 100)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_localUnit = (l_localUnit + jm_longValue_0(Long__new_1(l_centsStr)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_localUnit
    Return 0
    Return 0
End Function
Function Money__m_getUnits_0%(this%)
    Return jm_longValue_0(Money__uget_units(this))
    Return 0
    Return 0
End Function
Function Money__m_getUnitsLong_0%(this%)
    Return Money__uget_units(this)
    Return 0
    Return 0
End Function
Function Money__m_toString_0%(this%)
    Return jr_newString1(Money__u_convertUnitsTo_1__hS(this, Money__uget_DEFAULT_CURRENCY(this)))
    Return 0
    Return 0
End Function
; jstr jls_3518f8944d42212d "USD"
; jstr jls_b4b147bc52282873 "00"

