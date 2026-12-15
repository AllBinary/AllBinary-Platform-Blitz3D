; jpackage org.allbinary.util
; jclass ArrayUtil extends Object
; jfield ArrayUtil mathUtil
Global ArrayUtil__sinit% = 0
Global ArrayUtil__sv_instance% = 0
Function ArrayUtil__sget_instance%()
    ArrayUtil__clinit()
    Return ArrayUtil__sv_instance
    Return 0
End Function
Function ArrayUtil__sset_instance%(v%)
    ArrayUtil__clinit()
    ArrayUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ArrayUtil__clinit%()
    If (ArrayUtil__sinit <> 0) Then
        Return 0
    EndIf
    ArrayUtil__sinit = 1
    Object__clinit()
    ArrayUtil__sv_instance = ArrayUtil__new_0()
    Return 0
    Return 0
End Function
Function ArrayUtil__initFields%(this%)
    ArrayUtil__uset_mathUtil(this, MathUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ArrayUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ArrayUtil__initFields(this)
    Return 0
End Function
Function ArrayUtil__new_0%()
    Local this%
    ArrayUtil__clinit()
    this = jnew(jcid_ArrayUtil, jsize_ArrayUtil)
    ArrayUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ArrayUtil__s_getInstance_0%()
    ArrayUtil__clinit()
    Return ArrayUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ArrayUtil__m_copyOf_2__pAI__xAnyA_int%(this%, p_original%, p_newLength%)
    Local l_original%, l_newLength%
    l_original = p_original
    l_newLength = p_newLength
    Return jm_copyOfType_3__hAIU(this, l_original, l_newLength, jr_classOfObject(l_original))
    Return 0
    Return 0
End Function
Function ArrayUtil__m_copyOfType_3__pAIO__xAnyA_int_Class%(this%, p_original%, p_newLength%, p_newType%)
    Local l_original%, l_newLength%, l_newType%, l_copy%
    l_original = p_original
    l_newLength = p_newLength
    l_newType = p_newType
    l_copy = jr_newArray(l_newLength)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_arraycopy(l_original, 0, l_copy, 0, jm_min_2__hII(ArrayUtil__uget_mathUtil(this), jr_alen(l_original), l_newLength))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_copy
    Return 0
    Return 0
End Function
Function ArrayUtil__m_copyOfbyte_2__pAI__xbyteA_int%(this%, p_original%, p_newLength%)
    Local l_original%, l_newLength%, l_copy%
    l_original = p_original
    l_newLength = p_newLength
    l_copy = jr_newArray(l_newLength)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_arraycopy(l_original, 0, l_copy, 0, jm_min_2__hII(ArrayUtil__uget_mathUtil(this), jr_alen(l_original), l_newLength))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_copy
    Return 0
    Return 0
End Function
Function ArrayUtil__m_copyOfshort_2__pAI__xshortA_int%(this%, p_original%, p_newLength%)
    Local l_original%, l_newLength%, l_copy%
    l_original = p_original
    l_newLength = p_newLength
    l_copy = jr_newArray(l_newLength)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_arraycopy(l_original, 0, l_copy, 0, jm_min_2__hII(ArrayUtil__uget_mathUtil(this), jr_alen(l_original), l_newLength))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_copy
    Return 0
    Return 0
End Function
Function ArrayUtil__m_copyOfint_2__pAI__xintA_int%(this%, p_original%, p_newLength%)
    Local l_original%, l_newLength%, l_copy%
    l_original = p_original
    l_newLength = p_newLength
    l_copy = jr_newArray(l_newLength)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_arraycopy(l_original, 0, l_copy, 0, jm_min_2__hII(ArrayUtil__uget_mathUtil(this), jr_alen(l_original), l_newLength))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_copy
    Return 0
    Return 0
End Function
Function ArrayUtil__m_copyOflong_2__pAI__xlongA_int%(this%, p_original%, p_newLength%)
    Local l_original%, l_newLength%, l_copy%
    l_original = p_original
    l_newLength = p_newLength
    l_copy = jr_newArray(l_newLength)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_arraycopy(l_original, 0, l_copy, 0, jm_min_2__hII(ArrayUtil__uget_mathUtil(this), jr_alen(l_original), l_newLength))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_copy
    Return 0
    Return 0
End Function
Function ArrayUtil__m_copyOfchar_2__pAI__xcharA_int%(this%, p_original%, p_newLength%)
    Local l_original%, l_newLength%, l_copy%
    l_original = p_original
    l_newLength = p_newLength
    l_copy = jr_newArray(l_newLength)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_arraycopy(l_original, 0, l_copy, 0, jm_min_2__hII(ArrayUtil__uget_mathUtil(this), jr_alen(l_original), l_newLength))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_copy
    Return 0
    Return 0
End Function
Function ArrayUtil__m_copyOffloat_2__pAI__xfloatA_int%(this%, p_original%, p_newLength%)
    Local l_original%, l_newLength%, l_copy%
    l_original = p_original
    l_newLength = p_newLength
    l_copy = jr_newArray(l_newLength)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_arraycopy(l_original, 0, l_copy, 0, jm_min_2__hII(ArrayUtil__uget_mathUtil(this), jr_alen(l_original), l_newLength))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_copy
    Return 0
    Return 0
End Function
Function ArrayUtil__m_copyOfdouble_2__pAI__xdoubleA_int%(this%, p_original%, p_newLength%)
    Local l_original%, l_newLength%, l_copy%
    l_original = p_original
    l_newLength = p_newLength
    l_copy = jr_newArray(l_newLength)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_arraycopy(l_original, 0, l_copy, 0, jm_min_2__hII(ArrayUtil__uget_mathUtil(this), jr_alen(l_original), l_newLength))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_copy
    Return 0
    Return 0
End Function
Function ArrayUtil__m_copyOfboolean_2__pAI__xbooleanA_int%(this%, p_original%, p_newLength%)
    Local l_original%, l_newLength%, l_copy%
    l_original = p_original
    l_newLength = p_newLength
    l_copy = jr_newArray(l_newLength)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_arraycopy(l_original, 0, l_copy, 0, jm_min_2__hII(ArrayUtil__uget_mathUtil(this), jr_alen(l_original), l_newLength))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_copy
    Return 0
    Return 0
End Function
Function ArrayUtil__m_reverse_1__pA__xintA%(this%, p_intArray%)
    Local l_intArray%, l_length%, l_temp%, l_size%, l_index%, jfirst_N68923%
    l_intArray = p_intArray
    l_length = (jr_alen(l_intArray) - 1)
    l_temp = 0
    l_size = jidiv(l_length, 2)
    l_index = 0
    jfirst_N68923 = 1
    Repeat
        If (Not jfirst_N68923) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68923 = 0
        If (Not (l_index <= l_size)) Then
            Exit
        EndIf
        l_temp = jr_aget(l_intArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_intArray, l_index, jr_aget(l_intArray, (l_length - l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_intArray, (l_length - l_index), l_temp)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ArrayUtil__m_flip_3__pAII__xintA_int_int%(this%, p_intArray%, p_width%, p_height%)
    Local l_intArray%, l_width%, l_height%, l_length%, l_temp%, l_index%, l_rowIndex%, l_y%
    Local jfirst_N69326%, l_x%, jfirst_N69334%
    l_intArray = p_intArray
    l_width = p_width
    l_height = p_height
    l_length = (l_height - 1)
    l_temp = 0
    l_index = 0
    l_rowIndex = 0
    l_y = 0
    jfirst_N69326 = 1
    Repeat
        If (Not jfirst_N69326) Then
            l_y = (l_y + 1)
        EndIf
        jfirst_N69326 = 0
        If (Not (l_y <= jidiv(l_length, 2))) Then
            Exit
        EndIf
        l_x = 0
        jfirst_N69334 = 1
        Repeat
            If (Not jfirst_N69334) Then
                l_x = (l_x + 1)
            EndIf
            jfirst_N69334 = 0
            If (Not (l_x < l_width)) Then
                Exit
            EndIf
            l_rowIndex = ((((l_length - l_y)) * l_width))
            l_index = (l_x + ((l_y * l_width)))
            l_temp = jr_aget(l_intArray, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_intArray, l_index, jr_aget(l_intArray, (l_rowIndex + l_x)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_intArray, (l_rowIndex + l_x), l_temp)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ArrayUtil__m_toStringFromTwoDimensionaArray_1__pA__xintAA%(this%, p_twoDimensionalIntArray%)
    Local l_twoDimensionalIntArray%, l_stringBuffer%, l_commonSeps%, l_endIndex%, l_endIndex2%
    Local l_index%, jfirst_N70046%, l_index2%, jfirst_N70093%
    l_twoDimensionalIntArray = p_twoDimensionalIntArray
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_endIndex = jr_alen(l_twoDimensionalIntArray)
    l_endIndex2 = jr_alen(jr_aget(l_twoDimensionalIntArray, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70046 = 1
    Repeat
        If (Not jfirst_N70046) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70046 = 0
        If (Not (l_index < l_endIndex)) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_BRACE_OPEN(l_commonSeps))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index2 = 0
        jfirst_N70093 = 1
        Repeat
            If (Not jfirst_N70093) Then
                l_index2 = (l_index2 + 1)
            EndIf
            jfirst_N70093 = 0
            If (Not (l_index2 < l_endIndex2)) Then
                Exit
            EndIf
            jm_appendint_1__hU(l_stringBuffer, jr_aget(jr_aget(l_twoDimensionalIntArray, l_index), l_index2))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonSeps))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_BRACE_CLOSE(l_commonSeps))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function ArrayUtil__m_toStringFromObjectArray_1__pA__xAnyA%(this%, p_objectArray%)
    Local l_objectArray%, l_stringBuffer%, l_commonSeps%, l_index%, jfirst_N70595%
    l_objectArray = p_objectArray
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70595 = 1
    Repeat
        If (Not jfirst_N70595) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70595 = 0
        If (Not (l_index < jr_alen(l_objectArray))) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(StringUtil__s_getInstance_0(), jr_aget(l_objectArray, l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonSeps))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function ArrayUtil__m_toStringFromByteArray_1__pA__xbyteA%(this%, p_byteArray%)
    Local l_byteArray%, l_stringBuffer%, l_commonSeps%, l_index%, jfirst_N70975%
    l_byteArray = p_byteArray
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70975 = 1
    Repeat
        If (Not jfirst_N70975) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70975 = 0
        If (Not (l_index < jr_alen(l_byteArray))) Then
            Exit
        EndIf
        jm_appendbyte_1__hI(l_stringBuffer, jr_aget(l_byteArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonSeps))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function

