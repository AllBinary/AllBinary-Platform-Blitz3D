; jpackage org.allbinary.game.rand
; jclass MyRandomFactory extends Object
; jfield MyRandomFactory mathUtil rand
Global MyRandomFactory__sinit% = 0
Global MyRandomFactory__sv_instance% = 0
Function MyRandomFactory__sget_instance%()
    MyRandomFactory__clinit()
    Return MyRandomFactory__sv_instance
    Return 0
End Function
Function MyRandomFactory__sset_instance%(v%)
    MyRandomFactory__clinit()
    MyRandomFactory__sv_instance = v
    Return v
    Return 0
End Function
Function MyRandomFactory__clinit%()
    If (MyRandomFactory__sinit <> 0) Then
        Return 0
    EndIf
    MyRandomFactory__sinit = 1
    Object__clinit()
    MyRandomFactory__sv_instance = MyRandomFactory__new_0()
    Return 0
    Return 0
End Function
Function MyRandomFactory__initFields%(this%)
    MyRandomFactory__uset_mathUtil(this, MathUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyRandomFactory__s_getInstance_0%()
    MyRandomFactory__clinit()
    Return MyRandomFactory__sget_instance()
    Return 0
    Return 0
End Function
Function MyRandomFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyRandomFactory__initFields(this)
    MyRandomFactory__uset_rand(this, Random__new_1(System__s_currentTimeMillis_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyRandomFactory__new_0%()
    Local this%
    MyRandomFactory__clinit()
    this = jnew(jcid_MyRandomFactory, jsize_MyRandomFactory)
    MyRandomFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyRandomFactory__m_setSeed_1__pL%(this%, p_seed%)
    Local l_seed%
    l_seed = p_seed
    MyRandomFactory__uset_rand(this, Random__new_1(l_seed))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyRandomFactory__m_getNextInt_1__pI%(this%, p_range%)
    Local l_range%, l_div%
    l_range = p_range
    l_div = ((jidiv(Integer__sget_MAX_VALUE(), l_range)) + 1)
    Return (jidiv(jm_nextInt_0(MyRandomFactory__uget_rand(this)), l_div))
    Return 0
    Return 0
End Function
Function MyRandomFactory__m_getAbsoluteNextInt_1__pI%(this%, p_range%)
    Local l_range%
    l_range = p_range
    Return jm_abs_1__hI(MyRandomFactory__uget_mathUtil(this), jm_getNextInt_1__hI(this, l_range))
    Return 0
    Return 0
End Function
Function MyRandomFactory__m_getAbsoluteNextIntAllowZero_1__pI%(this%, p_range%)
    Local l_range%
    l_range = p_range
    If (l_range = 0) Then
        Return 0
    Else
        Return jm_abs_1__hI(MyRandomFactory__uget_mathUtil(this), jm_getNextInt_1__hI(this, l_range))
    EndIf
    Return 0
    Return 0
End Function
Function MyRandomFactory__m_shuffle_1__pA%(this%, p_intArray%)
    Local l_intArray%
    l_intArray = p_intArray
    jm_shuffleTotal_2__hAI(this, l_intArray, (jr_alen(l_intArray) * 7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyRandomFactory__m_shuffleTotal_2__pAI%(this%, p_intArray%, p_shuffleTotal%)
    Local l_intArray%, l_shuffleTotal%, l_size%, l_randomIndex%, l_randomIndex2%, l_value%, l_index%
    Local jfirst_N68038%
    l_intArray = p_intArray
    l_shuffleTotal = p_shuffleTotal
    l_size = jr_alen(l_intArray)
    l_randomIndex = 0
    l_randomIndex2 = 0
    l_value = 0
    l_index = 0
    jfirst_N68038 = 1
    Repeat
        If (Not jfirst_N68038) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68038 = 0
        If (Not (l_index < l_shuffleTotal)) Then
            Exit
        EndIf
        l_randomIndex = jm_getAbsoluteNextIntAllowZero_1__hI(this, l_size)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_randomIndex2 = jm_getAbsoluteNextIntAllowZero_1__hI(this, l_size)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jr_aget(l_intArray, l_randomIndex)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_intArray, l_randomIndex, jr_aget(l_intArray, l_randomIndex2))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_intArray, l_randomIndex2, l_value)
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
Function MyRandomFactory__m_shuffle2_2__pAA%(this%, p_intArray%, p_intArray2%)
    Local l_intArray%, l_intArray2%
    l_intArray = p_intArray
    l_intArray2 = p_intArray2
    jm_shuffle2Total_3__hAAI(this, l_intArray, l_intArray2, (jr_alen(l_intArray) * 7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyRandomFactory__m_shuffle2Total_3__pAAI%(this%, p_intArray%, p_intArray2%, p_shuffleTotal%)
    Local l_intArray%, l_intArray2%, l_shuffleTotal%, l_size%, l_randomIndex%, l_randomIndex2%
    Local l_value%, l_value2%, l_index%, jfirst_N68683%
    l_intArray = p_intArray
    l_intArray2 = p_intArray2
    l_shuffleTotal = p_shuffleTotal
    l_size = jr_alen(l_intArray)
    l_randomIndex = 0
    l_randomIndex2 = 0
    l_value = 0
    l_value2 = 0
    l_index = 0
    jfirst_N68683 = 1
    Repeat
        If (Not jfirst_N68683) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68683 = 0
        If (Not (l_index < l_shuffleTotal)) Then
            Exit
        EndIf
        l_randomIndex = jm_getAbsoluteNextIntAllowZero_1__hI(this, l_size)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_randomIndex2 = jm_getAbsoluteNextIntAllowZero_1__hI(this, l_size)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jr_aget(l_intArray, l_randomIndex)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value2 = jr_aget(l_intArray2, l_randomIndex)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_intArray, l_randomIndex, jr_aget(l_intArray, l_randomIndex2))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_intArray, l_randomIndex2, l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_intArray2, l_randomIndex, jr_aget(l_intArray2, l_randomIndex2))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_intArray2, l_randomIndex2, l_value2)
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
Function MyRandomFactory__s_main_1__pA%(p_args%)
    Local l_args%, l_randomFactory%, l_stringBuilder%, l_commonSeps%, l_size2%, l_index%, jfirst_N69370%
    Local l_intArray%, l_intArray2%, l_size%, jfirst_N69761%, jfirst_N69948%, jfirst_N70182%
    Local l_found%, jfirst_N70400%, l_index2%, jfirst_N70429%
    MyRandomFactory__clinit()
    l_args = p_args
    l_randomFactory = MyRandomFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuilder = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size2 = 100
    l_index = 0
    jfirst_N69370 = 1
    Repeat
        If (Not jfirst_N69370) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69370 = 0
        If (Not (l_index < l_size2)) Then
            Exit
        EndIf
        jm_append_1__hS(jm_appendint_1__hI(l_stringBuilder, jm_getAbsoluteNextInt_1__hI(l_randomFactory, 3)), jgetf_COMMA(l_commonSeps))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_println(jm_toString_0(l_stringBuilder))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuilder, 0, jm_length_0(l_stringBuilder))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_intArray = jr_newArray(52)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_intArray2 = jr_newArray(52)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_intArray)
    l_index = 0
    jfirst_N69761 = 1
    Repeat
        If (Not jfirst_N69761) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69761 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(l_intArray, l_index, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_intArray2, l_index, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_shuffle2_2__hAA(l_randomFactory, l_intArray, l_intArray2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69948 = 1
    Repeat
        If (Not jfirst_N69948) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69948 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_append_1__hS(jm_appendint_1__hI(l_stringBuilder, jr_aget(l_intArray, l_index)), jgetf_COMMA(l_commonSeps))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_println(jm_toString_0(l_stringBuilder))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuilder, 0, jm_length_0(l_stringBuilder))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70182 = 1
    Repeat
        If (Not jfirst_N70182) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70182 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_append_1__hS(jm_appendint_1__hI(l_stringBuilder, jr_aget(l_intArray2, l_index)), jgetf_COMMA(l_commonSeps))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_println(jm_toString_0(l_stringBuilder))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_found = 0
    l_index = 0
    jfirst_N70400 = 1
    Repeat
        If (Not jfirst_N70400) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70400 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_found = 0
        l_index2 = 0
        jfirst_N70429 = 1
        Repeat
            If (Not jfirst_N70429) Then
                l_index2 = (l_index2 + 1)
            EndIf
            jfirst_N70429 = 0
            If (Not (l_index2 < l_size)) Then
                Exit
            EndIf
            If (jr_aget(l_intArray, l_index2) = l_index) Then
                l_found = 1
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_found = 0) Then
            jthrow(RuntimeException__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

