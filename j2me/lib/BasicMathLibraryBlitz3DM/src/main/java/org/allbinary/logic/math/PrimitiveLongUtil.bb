; jpackage org.allbinary.logic.math
; jclass PrimitiveLongUtil extends Object
; jfield PrimitiveLongUtil logUtil powerOfTen maxValue maxDigits charArray currentTotalDigits primitiveLongSingleton
Global PrimitiveLongUtil__sinit% = 0
Function PrimitiveLongUtil__clinit%()
    If (PrimitiveLongUtil__sinit <> 0) Then
        Return 0
    EndIf
    PrimitiveLongUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PrimitiveLongUtil__initFields%(this%)
    PrimitiveLongUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PrimitiveLongUtil__uset_primitiveLongSingleton(this, PrimitiveLongSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PrimitiveLongUtil__s_createPowerOfTen_1__pI%(p_powerOfTen%)
    Local l_powerOfTen%, l_primitiveLongUtil%, l_logUtil%, l_commonStrings%
    PrimitiveLongUtil__clinit()
    l_powerOfTen = p_powerOfTen
    l_primitiveLongUtil = PrimitiveLongUtil__new_2(l_powerOfTen, jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jirem(l_powerOfTen, 10) <> 0) Then
        l_logUtil = LogUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSO__xString_PrimitiveLongUtil_String_Exception(l_logUtil, jgetf_EXCEPTION(l_commonStrings), l_primitiveLongUtil, jgetf_CONSTRUCTOR(l_commonStrings), Exception__new_1(jr_str(jls_92c0befb64306f00)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_primitiveLongUtil
    Return 0
    Return 0
End Function
Function PrimitiveLongUtil__init_2%(this%, p_powerOfTen%, p_unused%)
    Local l_powerOfTen%, l_unused%
    l_powerOfTen = p_powerOfTen
    l_unused = p_unused
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PrimitiveLongUtil__initFields(this)
    PrimitiveLongUtil__uset_maxDigits(this, jm_getTotalDigits_1__hI(MathUtil__s_getInstance_0(), l_powerOfTen))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PrimitiveLongUtil__uset_powerOfTen(this, l_powerOfTen)
    PrimitiveLongUtil__uset_maxValue(this, (((l_powerOfTen * 10)) - 1))
    PrimitiveLongUtil__uset_charArray(this, jr_newArray(PrimitiveLongUtil__uget_maxDigits(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PrimitiveLongUtil__new_2%(p_powerOfTen%, p_unused%)
    Local this%
    PrimitiveLongUtil__clinit()
    this = jnew(jcid_PrimitiveLongUtil, jsize_PrimitiveLongUtil)
    PrimitiveLongUtil__init_2(this, p_powerOfTen, p_unused)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PrimitiveLongUtil__m_getCharArray_1__pI%(this%, p_value%)
    Local l_value%, l_index%, l_div%, l_lastValue%, l_digit%, jt_0%, jt_1%
    l_value = p_value
    If (l_value < 10) Then
        jm_setCurrentTotalDigits_1__hI(this, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jr_aget(jgetf_NUMBER_CHAR_ARRAYS(PrimitiveLongUtil__uget_primitiveLongSingleton(this)), l_value)
    EndIf
    If (l_value > PrimitiveLongUtil__uget_maxValue(this)) Then
        jm_setCurrentTotalDigits_1__hI(this, 3)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jgetf_UNK(PrimitiveLongUtil__uget_primitiveLongSingleton(this))
    EndIf
    l_index = 0
    l_div = PrimitiveLongUtil__uget_powerOfTen(this)
    l_lastValue = 0
    While (l_div >= 1)
        l_digit = jidiv(((l_value - l_lastValue)), l_div)
        If ((l_digit >= 0) And (l_digit < 10)) Then
            If ((l_digit = 0) And (l_index = 0)) Then
            Else
                jt_1 = PrimitiveLongUtil__uget_charArray(this)
                jt_0 = l_index
                l_index = l_index + 1
                jr_aset(jt_1, jt_0, jr_aget(jgetf_NUMBER_CHAR_ARRAY(PrimitiveLongUtil__uget_primitiveLongSingleton(this)), l_digit))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_lastValue = (l_lastValue + (l_digit * l_div))
        EndIf
        l_div = jidiv(l_div, 10)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCurrentTotalDigits_1__hI(this, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PrimitiveLongUtil__uget_charArray(this)
    Return 0
    Return 0
End Function
Function PrimitiveLongUtil__m_setCurrentTotalDigits_1__pI%(this%, p_currentTotalDigits%)
    Local l_currentTotalDigits%
    l_currentTotalDigits = p_currentTotalDigits
    PrimitiveLongUtil__uset_currentTotalDigits(this, l_currentTotalDigits)
    Return 0
    Return 0
End Function
Function PrimitiveLongUtil__m_getCurrentTotalDigits_0%(this%)
    Return PrimitiveLongUtil__uget_currentTotalDigits(this)
    Return 0
    Return 0
End Function
Function PrimitiveLongUtil__m_getMaxDigits_0%(this%)
    Return PrimitiveLongUtil__uget_maxDigits(this)
    Return 0
    Return 0
End Function
; jstr jls_92c0befb64306f00 "Max must be power of 10"

