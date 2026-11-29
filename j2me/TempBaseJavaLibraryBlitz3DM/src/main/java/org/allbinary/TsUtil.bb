; jpackage org.allbinary
; jclass TsUtil extends Object
Global TsUtil__sinit% = 0
Global TsUtil__sv_instance% = 0
Function TsUtil__sget_instance%()
    TsUtil__clinit()
    Return TsUtil__sv_instance
    Return 0
End Function
Function TsUtil__sset_instance%(v%)
    TsUtil__clinit()
    TsUtil__sv_instance = v
    Return v
    Return 0
End Function
Function TsUtil__clinit%()
    If (TsUtil__sinit <> 0) Then
        Return 0
    EndIf
    TsUtil__sinit = 1
    Object__clinit()
    TsUtil__sv_instance = TsUtil__new_0()
    Return 0
    Return 0
End Function
Function TsUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function TsUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TsUtil__initFields(this)
    Return 0
End Function
Function TsUtil__new_0%()
    Local this%
    TsUtil__clinit()
    this = jnew(jcid_TsUtil, jsize_TsUtil)
    TsUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TsUtil__s_getInstance_0%()
    TsUtil__clinit()
    Return TsUtil__sget_instance()
    Return 0
    Return 0
End Function
Function TsUtil__m_longBitsToDouble_1__pL%(this%, p_bits%)
    Local l_bits%
    l_bits = p_bits
    Return Double__s_longBitsToDouble_1__hL(l_bits)
    Return 0
    Return 0
End Function
Function TsUtil__m_intBitsToFloat_1__pI%(this%, p_bits%)
    Local l_bits%
    l_bits = p_bits
    Return Float__s_intBitsToFloat_1__hI(l_bits)
    Return 0
    Return 0
End Function
Function TsUtil__m_hashCode_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Return jm_hashCode_0(l_anyType)
    Return 0
    Return 0
End Function
Function TsUtil__m_waitFor_2__pOL%(this%, p_any%, p_timeoutMillis%)
    Local l_any%, l_timeoutMillis%, l_anyType%
    l_any = p_any
    l_timeoutMillis = p_timeoutMillis
    l_anyType = l_any
    jm_wait_1__hL(l_anyType, l_timeoutMillis)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TsUtil__m_compareTo_2__pSS%(this%, p_a%, p_b%)
    Local l_a%, l_b%
    l_a = p_a
    l_b = p_b
    Return jm_compareTo_1__hS(l_a, l_b)
    Return 0
    Return 0
End Function

