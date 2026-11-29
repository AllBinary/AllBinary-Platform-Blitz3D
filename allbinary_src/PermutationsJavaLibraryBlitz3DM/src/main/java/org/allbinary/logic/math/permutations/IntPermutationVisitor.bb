; jpackage org.allbinary.logic.math.permutations
; jclass IntPermutationVisitor extends Visitor
; jfield IntPermutationVisitor data stringBuilder
Global IntPermutationVisitor__sinit% = 0
Function IntPermutationVisitor__clinit%()
    If (IntPermutationVisitor__sinit <> 0) Then
        Return 0
    EndIf
    IntPermutationVisitor__sinit = 1
    Visitor__clinit()
    Return 0
    Return 0
End Function
Function IntPermutationVisitor__initFields%(this%)
    IntPermutationVisitor__uset_stringBuilder(this, StringMaker__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IntPermutationVisitor__init_1%(this%, p_data%)
    Local l_data%
    l_data = p_data
    Visitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    IntPermutationVisitor__initFields(this)
    IntPermutationVisitor__uset_data(this, l_data)
    Return 0
    Return 0
End Function
Function IntPermutationVisitor__new_1%(p_data%)
    Local this%
    IntPermutationVisitor__clinit()
    this = jnew(jcid_IntPermutationVisitor, jsize_IntPermutationVisitor)
    IntPermutationVisitor__init_1(this, p_data)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function IntPermutationVisitor__m_visit_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    jm_delete_2__hII(IntPermutationVisitor__uget_stringBuilder(this), 0, jm_length_0(IntPermutationVisitor__uget_stringBuilder(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_print_2__hAO(this, IntPermutationVisitor__uget_data(this), IntPermutationVisitor__uget_stringBuilder(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function IntPermutationVisitor__m_print_1__pA%(this%, p_data%)
    Local l_data%, l_stringBuilder%
    l_data = p_data
    l_stringBuilder = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_print_2__hAO(this, l_data, l_stringBuilder)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IntPermutationVisitor__m_print_2__pAO%(this%, p_data%, p_stringBuilder%)
    Local l_data%, l_stringBuilder%, l_commonSeps%, l_size%, l_i%, jfirst_N67422%
    l_data = p_data
    l_stringBuilder = p_stringBuilder
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_data)
    l_i = 0
    jfirst_N67422 = 1
    Repeat
        If (Not jfirst_N67422) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N67422 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuilder, jr_aget(l_data, l_i))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuilder, jgetf_SPACE(l_commonSeps))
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
    Return 0
    Return 0
End Function

