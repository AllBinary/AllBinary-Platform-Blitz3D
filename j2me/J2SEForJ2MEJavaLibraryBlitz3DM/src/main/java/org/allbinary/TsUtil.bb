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
Function TsUtil__m_hashCode_1__pO__xAny%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Return jm_hashCode_0(l_anyType)
    Return 0
    Return 0
End Function
Function TsUtil__m_waitFor_2__pOL__xAny_long%(this%, p_any%, p_timeoutMillis%)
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
Function TsUtil__m_getRecord_2__pOI__xAny_int%(this%, p_anyType%, p_recordId%)
    Local l_anyType%, l_recordId%, l_recordStore%, l_data%, jt_0%
    l_anyType = p_anyType
    l_recordId = p_recordId
    l_recordStore = l_anyType
    l_data = 0
    l_data = jr_newArray(jm_getRecordSize_1__hI(l_recordStore, l_recordId))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_getRecord_3__hIAI__xint_byteA_int(l_recordStore, l_recordId, l_data, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jr_alen(l_data) < 1) Then
        jt_0 = jgetf_NULL_BYTE_ARRAY(NullUtil__s_getInstance_0())
    Else
        jt_0 = l_data
    EndIf
    Return jt_0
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
Function TsUtil__m_equalIgnoreCase_2__pSS%(this%, p_a%, p_b%)
    Local l_a%, l_b%
    l_a = p_a
    l_b = p_b
    Return jm_equalsIgnoreCase_1__hS(l_a, l_b)
    Return 0
    Return 0
End Function
Function TsUtil__m_equalsNotstring_2__pOO__xAny_Any%(this%, p_anyType%, p_object2%)
    Local l_anyType%, l_object2%
    l_anyType = p_anyType
    l_object2 = p_object2
    Return jm_equals_1__hO__xAny(l_anyType, l_object2)
    Return 0
    Return 0
End Function
Function TsUtil__m_getClassClassLoader_1__pO__xAny%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Return jm_getClassLoader_0(jr_classOfObject(l_anyType))
    Return 0
    Return 0
End Function
Function TsUtil__m_toNumberFromChar_1__pC%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return l_value
    Return 0
    Return 0
End Function
Function TsUtil__m_toNumber_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return l_value
    Return 0
    Return 0
End Function
Function TsUtil__m_getByteArray_1__pS%(this%, p_string%)
    Local l_string%
    l_string = p_string
    Return jm_getBytes_0(l_string)
    Return 0
    Return 0
End Function
Function TsUtil__m_isItemListener_1__pO__xDisplayable%(this%, p_owner%)
    Local l_owner%
    l_owner = p_owner
    If jisa(jclass(l_owner), jcid_Form) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TsUtil__m_gc_0%(this%)
    System__s_gc_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

