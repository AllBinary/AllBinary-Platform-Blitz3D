; jpackage org.allbinary.util
; jclass BasicArrayListUtil extends Object
; jfield BasicArrayListUtil NULL_ARRAY_OF_ARRAY myRandomFactory immutableInstance
Global BasicArrayListUtil__sinit% = 0
Global BasicArrayListUtil__sv_instance% = 0
Function BasicArrayListUtil__sget_instance%()
    BasicArrayListUtil__clinit()
    Return BasicArrayListUtil__sv_instance
    Return 0
End Function
Function BasicArrayListUtil__sset_instance%(v%)
    BasicArrayListUtil__clinit()
    BasicArrayListUtil__sv_instance = v
    Return v
    Return 0
End Function
Function BasicArrayListUtil__clinit%()
    If (BasicArrayListUtil__sinit <> 0) Then
        Return 0
    EndIf
    BasicArrayListUtil__sinit = 1
    Object__clinit()
    BasicArrayListUtil__sv_instance = BasicArrayListUtil__new_0()
    Return 0
    Return 0
End Function
Function BasicArrayListUtil__initFields%(this%)
    BasicArrayListUtil__uset_NULL_ARRAY_OF_ARRAY(this, jr_newArray2(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicArrayListUtil__uset_myRandomFactory(this, MyRandomFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicArrayListUtil__uset_immutableInstance(this, ImmutableBasicArrayList__new_2(jr_str(jls_11efd9ae6f76e706), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicArrayListUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicArrayListUtil__initFields(this)
    Return 0
End Function
Function BasicArrayListUtil__new_0%()
    Local this%
    BasicArrayListUtil__clinit()
    this = jnew(jcid_BasicArrayListUtil, jsize_BasicArrayListUtil)
    BasicArrayListUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicArrayListUtil__s_getInstance_0%()
    BasicArrayListUtil__clinit()
    Return BasicArrayListUtil__sget_instance()
    Return 0
    Return 0
End Function
Function BasicArrayListUtil__m_getRandom_1__pO%(this%, p_list%)
    Local l_list%, l_i_random%
    l_list = p_list
    l_i_random = jm_getRandomIndex_1__hO__xBasicArrayList(this, l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jr_aget(jgetf_objectArray(l_list), l_i_random)
    Return 0
    Return 0
End Function
Function BasicArrayListUtil__m_getRandomIndex_1__pO%(this%, p_list%)
    Local l_list%
    l_list = p_list
    Return jm_getAbsoluteNextInt_1__hI(BasicArrayListUtil__uget_myRandomFactory(this), jm_size_0(l_list))
    Return 0
    Return 0
End Function
Function BasicArrayListUtil__m_reverse_1__pO%(this%, p_list%)
    Local l_list%, l_lastMinusOneIndex%, l_temp%, l_size%, l_secondSwapIndex%, l_index%, jfirst_N68114%
    l_list = p_list
    l_lastMinusOneIndex = (jm_size_0(l_list) - 2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_temp = 0
    l_size = jidiv(l_lastMinusOneIndex, 2)
    l_secondSwapIndex = 0
    l_index = 0
    jfirst_N68114 = 1
    Repeat
        If (Not jfirst_N68114) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68114 = 0
        If (Not (l_index <= l_size)) Then
            Exit
        EndIf
        l_secondSwapIndex = (l_lastMinusOneIndex - l_index)
        l_temp = jm_removeAt_1__hI(l_list, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addAt_2__hIU(l_list, l_index, jm_removeAt_1__hI(l_list, l_secondSwapIndex))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addAt_2__hIO__xint_Any(l_list, (l_secondSwapIndex + 1), l_temp)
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
Function BasicArrayListUtil__m_log_1__pO%(this%, p_list%)
    Local l_list%, l_S_LABEL%, l_size%, l_stringBuffer%, l_index%, jfirst_N68640%, l_usedList%
    l_list = p_list
    l_S_LABEL = jr_str(jls_4c456cc99bc5edac)
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TOTAL_LABEL(CommonLabels__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (l_size - 1)
    jfirst_N68640 = 1
    Repeat
        If (Not jfirst_N68640) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N68640 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_usedList = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_S_LABEL)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jm_size_0(l_usedList))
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
Function BasicArrayListUtil__m_getImmutableInstance_0%(this%)
    Return BasicArrayListUtil__uget_immutableInstance(this)
    Return 0
    Return 0
End Function
Function BasicArrayListUtil__s_main_1__pA%(p_args%)
    Local l_args%, l_commonPhoneStrings%, l_list%
    BasicArrayListUtil__clinit()
    l_args = p_args
    l_commonPhoneStrings = CommonPhoneStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_list, jgetf_ONE(l_commonPhoneStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_list, jgetf_TWO(l_commonPhoneStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_list, jgetf_THREE(l_commonPhoneStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_list, jgetf_FOUR(l_commonPhoneStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_list, jgetf_FIVE(l_commonPhoneStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_list, jgetf_SIX(l_commonPhoneStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_list, jgetf_SEVEN(l_commonPhoneStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_list, jgetf_EIGHT(l_commonPhoneStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_list, jgetf_NINE(l_commonPhoneStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_reverse_1__hO__xBasicArrayList(BasicArrayListUtil__s_getInstance_0(), l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_println(jm_toString_0(l_list))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_11efd9ae6f76e706 "Immutable"
; jstr jls_4c456cc99bc5edac " s: "

