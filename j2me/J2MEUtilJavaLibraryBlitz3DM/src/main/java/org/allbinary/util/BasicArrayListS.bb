; jpackage org.allbinary.util
; jclass BasicArrayListS extends BasicArrayList
Global BasicArrayListS__sinit% = 0
Function BasicArrayListS__clinit%()
    If (BasicArrayListS__sinit <> 0) Then
        Return 0
    EndIf
    BasicArrayListS__sinit = 1
    BasicArrayList__clinit()
    Return 0
    Return 0
End Function
Function BasicArrayListS__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicArrayListS__init_1%(this%, p_size%)
    Local l_size%
    l_size = p_size
    BasicArrayList__init_1(this, jgetf_NULL_OBJECT_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicArrayListS__initFields(this)
    If (l_size < 0) Then
        jthrow(IllegalArgumentException__new_1(jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_41f184df1dab5fdd)), l_size))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    BasicArrayListS__uset_objectArray(this, jr_newArray(l_size))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicArrayListS__new_1%(p_size%)
    Local this%
    BasicArrayListS__clinit()
    this = jnew(jcid_BasicArrayListS, jsize_BasicArrayListS)
    BasicArrayListS__init_1(this, p_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_41f184df1dab5fdd "Init Size Exception: "

