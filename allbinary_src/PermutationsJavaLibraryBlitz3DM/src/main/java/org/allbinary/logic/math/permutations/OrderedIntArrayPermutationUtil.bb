; jpackage org.allbinary.logic.math.permutations
; jclass OrderedIntArrayPermutationUtil extends Object
; jfield OrderedIntArrayPermutationUtil TOTAL_ITERATIONS_TABLE FINISHED
Global OrderedIntArrayPermutationUtil__sinit% = 0
Global OrderedIntArrayPermutationUtil__sv_instance% = 0
Function OrderedIntArrayPermutationUtil__sget_instance%()
    OrderedIntArrayPermutationUtil__clinit()
    Return OrderedIntArrayPermutationUtil__sv_instance
    Return 0
End Function
Function OrderedIntArrayPermutationUtil__sset_instance%(v%)
    OrderedIntArrayPermutationUtil__clinit()
    OrderedIntArrayPermutationUtil__sv_instance = v
    Return v
    Return 0
End Function
Function OrderedIntArrayPermutationUtil__clinit%()
    If (OrderedIntArrayPermutationUtil__sinit <> 0) Then
        Return 0
    EndIf
    OrderedIntArrayPermutationUtil__sinit = 1
    Object__clinit()
    OrderedIntArrayPermutationUtil__sv_instance = OrderedIntArrayPermutationUtil__new_0()
    Return 0
    Return 0
End Function
Function OrderedIntArrayPermutationUtil__initFields%(this%)
    OrderedIntArrayPermutationUtil__uset_TOTAL_ITERATIONS_TABLE(this, jr_str(jls_6019fa903508c3ba))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderedIntArrayPermutationUtil__uset_FINISHED(this, jr_str(jls_f5503b690f439451))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderedIntArrayPermutationUtil__s_getInstance_0%()
    OrderedIntArrayPermutationUtil__clinit()
    Return OrderedIntArrayPermutationUtil__sget_instance()
    Return 0
    Return 0
End Function
Function OrderedIntArrayPermutationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderedIntArrayPermutationUtil__initFields(this)
    Return 0
    Return 0
End Function
Function OrderedIntArrayPermutationUtil__new_0%()
    Local this%
    OrderedIntArrayPermutationUtil__clinit()
    this = jnew(jcid_OrderedIntArrayPermutationUtil, jsize_OrderedIntArrayPermutationUtil)
    OrderedIntArrayPermutationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderedIntArrayPermutationUtil__m_getNext_1__pA%(this%, p_data%)
    Local l_data%, l_length%, l_i%, l_j%
    l_data = p_data
    l_length = jr_alen(l_data)
    l_i = (l_length - 1)
    While (jr_aget(l_data, (l_i - 1)) >= jr_aget(l_data, l_i))
        l_i = (l_i - 1)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_j = l_length
    While (jr_aget(l_data, (l_j - 1)) <= jr_aget(l_data, (l_i - 1)))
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
Function OrderedIntArrayPermutationUtil__m_swap_3__pAII%(this%, p_data%, p_a%, p_b%)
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
Function OrderedIntArrayPermutationUtil__m_factorial_1__pI%(this%, p_dataLength%)
    Local l_dataLength%, l_temp%, l_i%, jfirst_N67704%
    l_dataLength = p_dataLength
    l_temp = 1
    If (l_dataLength > 1) Then
        l_i = 1
        jfirst_N67704 = 1
        Repeat
            If (Not jfirst_N67704) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N67704 = 0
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
Function OrderedIntArrayPermutationUtil__m_generate_2__pAO%(this%, p_data%, p_visitor%)
    Local l_data%, l_visitor%, l_iterations%, l_count%, jfirst_N67994%
    l_data = p_data
    l_visitor = p_visitor
    l_iterations = jm_factorial_1__hI(this, jr_alen(l_data))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_print(OrderedIntArrayPermutationUtil__uget_TOTAL_ITERATIONS_TABLE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_println(jr_strOfLong(l_iterations))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_count = 0
    jfirst_N67994 = 1
    Repeat
        If (Not jfirst_N67994) Then
            l_count = (l_count + 1)
        EndIf
        jfirst_N67994 = 0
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
    jr_println(OrderedIntArrayPermutationUtil__uget_FINISHED(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderedIntArrayPermutationUtil__s_main_1__pA%(p_args%)
    Local l_args%, l_TOTAL%, l_data%, l_i%, jfirst_N68330%, l_permutationVisitor%, l_ORIGINAL_DATA_LABEL%
    OrderedIntArrayPermutationUtil__clinit()
    l_args = p_args
    l_TOTAL = 3
    l_data = jr_newArray(l_TOTAL)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N68330 = 1
    Repeat
        If (Not jfirst_N68330) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N68330 = 0
        If (Not (l_i < l_TOTAL)) Then
            Exit
        EndIf
        jr_aset(l_data, l_i, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_permutationVisitor = IntPermutationVisitor__new_1(l_data)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_ORIGINAL_DATA_LABEL = jr_str(jls_ed5e4262efcaf99a)
    jr_print(l_ORIGINAL_DATA_LABEL)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_print_2__hAO(l_permutationVisitor, l_data, StringMaker__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_generate_2__hAO(OrderedIntArrayPermutationUtil__s_getInstance_0(), l_data, l_permutationVisitor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_6019fa903508c3ba "Total Iterations: "
; jstr jls_ed5e4262efcaf99a "Original Data: "
; jstr jls_f5503b690f439451 "~000AFINISHED"

