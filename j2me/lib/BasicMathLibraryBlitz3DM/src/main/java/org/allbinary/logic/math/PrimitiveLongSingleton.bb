; jpackage org.allbinary.logic.math
; jclass PrimitiveLongSingleton extends Object
; jfield PrimitiveLongSingleton UNK NUMBER_ARRAY NUMBER_CHAR_ARRAY NUMBER_CHAR_ARRAYS ZERO
Global PrimitiveLongSingleton__sinit% = 0
Global PrimitiveLongSingleton__sv_instance% = 0
Function PrimitiveLongSingleton__sget_instance%()
    PrimitiveLongSingleton__clinit()
    Return PrimitiveLongSingleton__sv_instance
    Return 0
End Function
Function PrimitiveLongSingleton__sset_instance%(v%)
    PrimitiveLongSingleton__clinit()
    PrimitiveLongSingleton__sv_instance = v
    Return v
    Return 0
End Function
Function PrimitiveLongSingleton__clinit%()
    If (PrimitiveLongSingleton__sinit <> 0) Then
        Return 0
    EndIf
    PrimitiveLongSingleton__sinit = 1
    Object__clinit()
    PrimitiveLongSingleton__sv_instance = PrimitiveLongSingleton__new_0()
    Return 0
    Return 0
End Function
Function PrimitiveLongSingleton__initFields%(this%)
    Local jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, jt_6%, jt_7%, jt_8%, jt_9%, jt_10%, jt_11%
    Local jt_12%, jt_13%, jt_14%, jt_15%, jt_16%, jt_17%, jt_18%, jt_19%
    jt_1 = this
    jt_0 = jr_newArray(3)
    jr_aput(jt_0, 0, 85)
    jr_aput(jt_0, 1, 110)
    jr_aput(jt_0, 2, 107)
    PrimitiveLongSingleton__uset_UNK(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_3 = this
    jt_2 = jr_newArray(10)
    jr_aput(jt_2, 0, 0)
    jr_aput(jt_2, 1, 1)
    jr_aput(jt_2, 2, 2)
    jr_aput(jt_2, 3, 3)
    jr_aput(jt_2, 4, 4)
    jr_aput(jt_2, 5, 5)
    jr_aput(jt_2, 6, 6)
    jr_aput(jt_2, 7, 7)
    jr_aput(jt_2, 8, 8)
    jr_aput(jt_2, 9, 9)
    PrimitiveLongSingleton__uset_NUMBER_ARRAY(jt_3, jt_2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_5 = this
    jt_4 = jr_newArray(10)
    jr_aput(jt_4, 0, 48)
    jr_aput(jt_4, 1, 49)
    jr_aput(jt_4, 2, 50)
    jr_aput(jt_4, 3, 51)
    jr_aput(jt_4, 4, 52)
    jr_aput(jt_4, 5, 53)
    jr_aput(jt_4, 6, 54)
    jr_aput(jt_4, 7, 55)
    jr_aput(jt_4, 8, 56)
    jr_aput(jt_4, 9, 57)
    PrimitiveLongSingleton__uset_NUMBER_CHAR_ARRAY(jt_5, jt_4)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_17 = this
    jt_16 = jr_newArray(10)
    jt_6 = jr_newArray(1)
    jr_aput(jt_6, 0, 48)
    jr_aput(jt_16, 0, jt_6)
    jt_7 = jr_newArray(1)
    jr_aput(jt_7, 0, 49)
    jr_aput(jt_16, 1, jt_7)
    jt_8 = jr_newArray(1)
    jr_aput(jt_8, 0, 50)
    jr_aput(jt_16, 2, jt_8)
    jt_9 = jr_newArray(1)
    jr_aput(jt_9, 0, 51)
    jr_aput(jt_16, 3, jt_9)
    jt_10 = jr_newArray(1)
    jr_aput(jt_10, 0, 52)
    jr_aput(jt_16, 4, jt_10)
    jt_11 = jr_newArray(1)
    jr_aput(jt_11, 0, 53)
    jr_aput(jt_16, 5, jt_11)
    jt_12 = jr_newArray(1)
    jr_aput(jt_12, 0, 54)
    jr_aput(jt_16, 6, jt_12)
    jt_13 = jr_newArray(1)
    jr_aput(jt_13, 0, 55)
    jr_aput(jt_16, 7, jt_13)
    jt_14 = jr_newArray(1)
    jr_aput(jt_14, 0, 56)
    jr_aput(jt_16, 8, jt_14)
    jt_15 = jr_newArray(1)
    jr_aput(jt_15, 0, 57)
    jr_aput(jt_16, 9, jt_15)
    PrimitiveLongSingleton__uset_NUMBER_CHAR_ARRAYS(jt_17, jt_16)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_19 = this
    jt_18 = jr_newArray(1)
    jr_aput(jt_18, 0, jr_aget(PrimitiveLongSingleton__uget_NUMBER_CHAR_ARRAY(this), 0))
    PrimitiveLongSingleton__uset_ZERO(jt_19, jt_18)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PrimitiveLongSingleton__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PrimitiveLongSingleton__initFields(this)
    Return 0
End Function
Function PrimitiveLongSingleton__new_0%()
    Local this%
    PrimitiveLongSingleton__clinit()
    this = jnew(jcid_PrimitiveLongSingleton, jsize_PrimitiveLongSingleton)
    PrimitiveLongSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PrimitiveLongSingleton__s_getInstance_0%()
    PrimitiveLongSingleton__clinit()
    Return PrimitiveLongSingleton__sget_instance()
    Return 0
    Return 0
End Function
Function PrimitiveLongSingleton__m_getNumberFromChar_1__pC%(this%, p_numberAsChar%)
    Local l_numberAsChar%, l_size%, l_index%, jfirst_N66717%
    l_numberAsChar = p_numberAsChar
    l_size = jr_alen(PrimitiveLongSingleton__uget_NUMBER_CHAR_ARRAY(this))
    l_index = 0
    jfirst_N66717 = 1
    Repeat
        If (Not jfirst_N66717) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66717 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        If (jr_aget(PrimitiveLongSingleton__uget_NUMBER_CHAR_ARRAY(this), l_index) = l_numberAsChar) Then
            Return jr_aget(PrimitiveLongSingleton__uget_NUMBER_ARRAY(this), l_index)
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jthrow(Exception__new_1(jm_toString_0(jm_appendchar_1__hC(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_1228f94868f5feb1)), l_numberAsChar))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1228f94868f5feb1 "numberAsChar was not in array: "

