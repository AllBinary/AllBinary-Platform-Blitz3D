; jpackage org.allbinary.logic.math.permutations
; jclass OrderedObjectArrayPermutationUtil extends Object
; jfield OrderedObjectArrayPermutationUtil TOTAL_ITERATIONS_TABLE FINISHED
Global OrderedObjectArrayPermutationUtil__sinit% = 0
Global OrderedObjectArrayPermutationUtil__sv_instance% = 0
Function OrderedObjectArrayPermutationUtil__sget_instance%()
    OrderedObjectArrayPermutationUtil__clinit()
    Return OrderedObjectArrayPermutationUtil__sv_instance
    Return 0
End Function
Function OrderedObjectArrayPermutationUtil__sset_instance%(v%)
    OrderedObjectArrayPermutationUtil__clinit()
    OrderedObjectArrayPermutationUtil__sv_instance = v
    Return v
    Return 0
End Function
Function OrderedObjectArrayPermutationUtil__clinit%()
    If (OrderedObjectArrayPermutationUtil__sinit <> 0) Then
        Return 0
    EndIf
    OrderedObjectArrayPermutationUtil__sinit = 1
    Object__clinit()
    OrderedObjectArrayPermutationUtil__sv_instance = OrderedObjectArrayPermutationUtil__new_0()
    Return 0
    Return 0
End Function
Function OrderedObjectArrayPermutationUtil__initFields%(this%)
    OrderedObjectArrayPermutationUtil__uset_TOTAL_ITERATIONS_TABLE(this, jr_str(jls_6019fa903508c3ba))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderedObjectArrayPermutationUtil__uset_FINISHED(this, jr_str(jls_f5503b690f439451))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderedObjectArrayPermutationUtil__s_getInstance_0%()
    OrderedObjectArrayPermutationUtil__clinit()
    Return OrderedObjectArrayPermutationUtil__sget_instance()
    Return 0
    Return 0
End Function
Function OrderedObjectArrayPermutationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderedObjectArrayPermutationUtil__initFields(this)
    Return 0
    Return 0
End Function
Function OrderedObjectArrayPermutationUtil__new_0%()
    Local this%
    OrderedObjectArrayPermutationUtil__clinit()
    this = jnew(jcid_OrderedObjectArrayPermutationUtil, jsize_OrderedObjectArrayPermutationUtil)
    OrderedObjectArrayPermutationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderedObjectArrayPermutationUtil__m_getNext_1__pA%(this%, p_data%)
    Local l_data%, l_length%, l_i%, l_tsUtil%, l_j%
    l_data = p_data
    l_length = jr_alen(l_data)
    l_i = (l_length - 1)
    l_tsUtil = TsUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    While (jm_hashCode_1__hO(l_tsUtil, jr_aget(l_data, (l_i - 1))) >= jm_hashCode_1__hO(l_tsUtil, jr_aget(l_data, l_i)))
        l_i = (l_i - 1)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_j = l_length
    While (jm_hashCode_1__hO(l_tsUtil, jr_aget(l_data, (l_j - 1))) <= jm_hashCode_1__hO(l_tsUtil, jr_aget(l_data, (l_i - 1))))
        l_j = (l_j - 1)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_swap_3__hAII(this, l_data, (l_i - 1), (l_j - 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = (l_i + 1)
    l_j = l_length
    While (l_i < l_j)
        jm_swap_3__hAII(this, l_data, (l_i - 1), (l_j - 1))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_i = (l_i + 1)
        l_j = (l_j - 1)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderedObjectArrayPermutationUtil__m_swap_3__pAII%(this%, p_data%, p_a%, p_b%)
    Local l_data%, l_a%, l_b%, l_temp%
    l_data = p_data
    l_a = p_a
    l_b = p_b
    l_temp = jr_aget(l_data, l_a)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_data, l_a, jr_aget(l_data, l_b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_data, l_b, l_temp)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderedObjectArrayPermutationUtil__m_factorial_1__pI%(this%, p_dataLength%)
    Local l_dataLength%, l_temp%, l_i%, jfirst_N68028%
    l_dataLength = p_dataLength
    l_temp = 1
    If (l_dataLength > 1) Then
        l_i = 1
        jfirst_N68028 = 1
        Repeat
            If (Not jfirst_N68028) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N68028 = 0
            If (Not (l_i <= l_dataLength)) Then
                Exit
            EndIf
            l_temp = (l_temp * l_i)
        Forever
    EndIf
    Return l_temp
    Return 0
    Return 0
End Function
Function OrderedObjectArrayPermutationUtil__m_generate_2__pAO%(this%, p_data%, p_visitor%)
    Local l_data%, l_visitor%, l_iterations%, l_count%, jfirst_N68318%
    l_data = p_data
    l_visitor = p_visitor
    l_iterations = jm_factorial_1__hI(this, jr_alen(l_data))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_print(OrderedObjectArrayPermutationUtil__uget_TOTAL_ITERATIONS_TABLE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_println(jr_strOfLong(l_iterations))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_count = 0
    jfirst_N68318 = 1
    Repeat
        If (Not jfirst_N68318) Then
            l_count = (l_count + 1)
        EndIf
        jfirst_N68318 = 0
        If (Not (l_count < (l_iterations - 1))) Then
            Exit
        EndIf
        jm_getNext_1__hA(this, l_data)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_visit_1__hO(l_visitor, this)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_println(OrderedObjectArrayPermutationUtil__uget_FINISHED(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderedObjectArrayPermutationUtil__s_main_1__pA%(p_args%)
    Local l_args%, l_TOTAL%, l_data%, l_i%, jfirst_N68670%, l_permutationVisitor%, l_ORIGINAL_DATA_LABEL%
    OrderedObjectArrayPermutationUtil__clinit()
    l_args = p_args
    l_TOTAL = 7
    l_data = jr_newArray(l_TOTAL)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N68670 = 1
    Repeat
        If (Not jfirst_N68670) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N68670 = 0
        If (Not (l_i < l_TOTAL)) Then
            Exit
        EndIf
        jr_aset(l_data, l_i, ComparableObject__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Arrays__s_sortObjects_1(l_data)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_permutationVisitor = ObjectPermutationVisitor__new_1(l_data)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_ORIGINAL_DATA_LABEL = jr_str(jls_ed5e4262efcaf99a)
    jr_print(l_ORIGINAL_DATA_LABEL)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_visit_1__hA(l_permutationVisitor, l_data)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_generate_2__hAO(OrderedObjectArrayPermutationUtil__s_getInstance_0(), l_data, l_permutationVisitor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_6019fa903508c3ba "Total Iterations: "
; jstr jls_ed5e4262efcaf99a "Original Data: "
; jstr jls_f5503b690f439451 "~000AFINISHED"

