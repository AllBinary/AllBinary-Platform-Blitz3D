; jpackage org.allbinary.util
; jclass BasicArrayList extends Object
; jfield BasicArrayList arrayUtil objectArray currentIndex
Global BasicArrayList__sinit% = 0
Global BasicArrayList__sv_SIZE% = 0
Function BasicArrayList__sget_SIZE%()
    BasicArrayList__clinit()
    Return BasicArrayList__sv_SIZE
    Return 0
End Function
Function BasicArrayList__sset_SIZE%(v%)
    BasicArrayList__clinit()
    BasicArrayList__sv_SIZE = v
    Return v
    Return 0
End Function
Function BasicArrayList__clinit%()
    If (BasicArrayList__sinit <> 0) Then
        Return 0
    EndIf
    BasicArrayList__sinit = 1
    Object__clinit()
    BasicArrayList__sv_SIZE = jr_str(jls_a30d246b6348a4b7)
    Return 0
    Return 0
End Function
Function BasicArrayList__initFields%(this%)
    BasicArrayList__uset_arrayUtil(this, ArrayUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicArrayList__uset_currentIndex(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicArrayList__init_1%(this%, p_objectArray%)
    Local l_objectArray%
    l_objectArray = p_objectArray
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicArrayList__initFields(this)
    BasicArrayList__uset_objectArray(this, l_objectArray)
    Return 0
    Return 0
End Function
Function BasicArrayList__new_1%(p_objectArray%)
    Local this%
    BasicArrayList__clinit()
    this = jnew(jcid_BasicArrayList, jsize_BasicArrayList)
    BasicArrayList__init_1(this, p_objectArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicArrayList__m_addAt_2__pIO__xint_Any%(this%, p_index%, p_element%)
    Local l_index%, l_element%, l_stringBuffer%
    l_index = p_index
    l_element = p_element
    If ((l_index > BasicArrayList__uget_currentIndex(this)) Or (l_index < 0)) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_INDEX_LABEL(CommonLabels__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, BasicArrayList__sget_SIZE())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, BasicArrayList__uget_currentIndex(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(IndexOutOfBoundsException__new_1(jm_toString_0(l_stringBuffer)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_ensureCapacity_1__hI(this, (BasicArrayList__uget_currentIndex(this) + 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_arraycopy(BasicArrayList__uget_objectArray(this), l_index, BasicArrayList__uget_objectArray(this), (l_index + 1), (BasicArrayList__uget_currentIndex(this) - l_index))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(BasicArrayList__uget_objectArray(this), l_index, l_element)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicArrayList__uset_currentIndex(this, (BasicArrayList__uget_currentIndex(this) + 1))
    Return 0
    Return 0
End Function
Function BasicArrayList__m_add_1__pO__xAny%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    jm_ensureCapacity_1__hI(this, (BasicArrayList__uget_currentIndex(this) + 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(BasicArrayList__uget_objectArray(this), (BasicArrayList__uset_currentIndex(this, (BasicArrayList__uget_currentIndex(this) + 1)) - 1), l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function BasicArrayList__m_removeAt_1__pI%(this%, p_index%)
    Local l_index%, l_stringBuffer%, l_oldValue%, l_numMoved%
    l_index = p_index
    If (l_index >= BasicArrayList__uget_currentIndex(this)) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_INDEX_LABEL(CommonLabels__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, BasicArrayList__sget_SIZE())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, BasicArrayList__uget_currentIndex(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(IndexOutOfBoundsException__new_1(jm_toString_0(l_stringBuffer)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_oldValue = jr_aget(BasicArrayList__uget_objectArray(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_numMoved = ((BasicArrayList__uget_currentIndex(this) - l_index) - 1)
    If (l_numMoved > 0) Then
        jr_arraycopy(BasicArrayList__uget_objectArray(this), (l_index + 1), BasicArrayList__uget_objectArray(this), l_index, l_numMoved)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jr_aset(BasicArrayList__uget_objectArray(this), BasicArrayList__uset_currentIndex(this, (BasicArrayList__uget_currentIndex(this) - 1)), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_oldValue
    Return 0
    Return 0
End Function
Function BasicArrayList__m_remove_1__pO__xAny%(this%, p_anyType%)
    Local l_anyType%, l_index%, jfirst_N68405%, l_numMoved%, jfirst_N68003%, jt_0%
    l_anyType = p_anyType
    If (l_anyType = 0) Then
        l_index = 0
        jfirst_N68405 = 1
        Repeat
            If (Not jfirst_N68405) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N68405 = 0
            If (Not (l_index < BasicArrayList__uget_currentIndex(this))) Then
                Exit
            EndIf
            If (jr_aget(BasicArrayList__uget_objectArray(this), l_index) = 0) Then
                l_numMoved = ((BasicArrayList__uget_currentIndex(this) - l_index) - 1)
                If (l_numMoved > 0) Then
                    jr_arraycopy(BasicArrayList__uget_objectArray(this), (l_index + 1), BasicArrayList__uget_objectArray(this), l_index, l_numMoved)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jr_aset(BasicArrayList__uget_objectArray(this), BasicArrayList__uset_currentIndex(this, (BasicArrayList__uget_currentIndex(this) - 1)), 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                Return 1
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_index = 0
        jfirst_N68003 = 1
        Repeat
            If (Not jfirst_N68003) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N68003 = 0
            If (Not (l_index < BasicArrayList__uget_currentIndex(this))) Then
                Exit
            EndIf
            jt_0 = (l_anyType = jr_aget(BasicArrayList__uget_objectArray(this), l_index))
            If Not jt_0 Then
                jt_0 = (jm_equals_1__hO(l_anyType, jr_aget(BasicArrayList__uget_objectArray(this), l_index)) <> 0)
            EndIf
            If jt_0 Then
                l_numMoved = ((BasicArrayList__uget_currentIndex(this) - l_index) - 1)
                If (l_numMoved > 0) Then
                    jr_arraycopy(BasicArrayList__uget_objectArray(this), (l_index + 1), BasicArrayList__uget_objectArray(this), l_index, l_numMoved)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jr_aset(BasicArrayList__uget_objectArray(this), BasicArrayList__uset_currentIndex(this, (BasicArrayList__uget_currentIndex(this) - 1)), 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                Return 1
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function BasicArrayList__m_removeAll2_1__pO__xBasicArrayList%(this%, p_list%)
    Local l_list%, l_result%, l_size%, l_index%, jfirst_N68892%
    l_list = p_list
    l_result = 1
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68892 = 1
    Repeat
        If (Not jfirst_N68892) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68892 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        If (jm_remove_1__hO__xAny(this, jm_get_1__hI(l_list, l_index)) <> 0) Then
        Else
            l_result = 0
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_result
    Return 0
    Return 0
End Function
Function BasicArrayList__m_addAll2_1__pO__xBasicArrayList%(this%, p_list%)
    Local l_list%, l_listSize%, l_index%, jfirst_N69207%
    l_list = p_list
    jm_ensureCapacity_1__hU(this, (BasicArrayList__uget_currentIndex(this) + jgetf_currentIndex(l_list)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_listSize = jgetf_currentIndex(l_list)
    l_index = 0
    jfirst_N69207 = 1
    Repeat
        If (Not jfirst_N69207) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69207 = 0
        If (Not (l_index < l_listSize)) Then
            Exit
        EndIf
        jr_aset(BasicArrayList__uget_objectArray(this), (BasicArrayList__uset_currentIndex(this, (BasicArrayList__uget_currentIndex(this) + 1)) - 1), jr_aget(jgetf_objectArray(l_list), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function BasicArrayList__m_addAllList_1__pO__xBasicArrayList%(this%, p_list%)
    Local l_list%, l_newObjectArray%
    l_list = p_list
    l_newObjectArray = jm_toArray_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_addAll_1__hA__xAnyA(this, l_newObjectArray)
    Return 0
    Return 0
End Function
Function BasicArrayList__m_addAll_1__pA__xAnyA%(this%, p_newObjectArray%)
    Local l_newObjectArray%, l_numSize%
    l_newObjectArray = p_newObjectArray
    l_numSize = jr_alen(l_newObjectArray)
    jm_ensureCapacity_1__hI(this, (BasicArrayList__uget_currentIndex(this) + l_numSize))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_arraycopy(l_newObjectArray, 0, BasicArrayList__uget_objectArray(this), BasicArrayList__uget_currentIndex(this), l_numSize)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicArrayList__uset_currentIndex(this, (BasicArrayList__uget_currentIndex(this) + l_numSize))
    Return (l_numSize <> 0)
    Return 0
    Return 0
End Function
Function BasicArrayList__m_ensureCapacity_1__pI%(this%, p_minSize%)
    Local l_minSize%, l_oldCapacity%, l_newCapacity%
    l_minSize = p_minSize
    l_oldCapacity = jr_alen(BasicArrayList__uget_objectArray(this))
    If (l_minSize > l_oldCapacity) Then
        l_newCapacity = ((jishr(((l_oldCapacity * 3)), 1)) + 1)
        If (l_newCapacity < l_minSize) Then
            l_newCapacity = l_minSize
        EndIf
        BasicArrayList__uset_objectArray(this, jm_copyOf_2__hAI(BasicArrayList__uget_arrayUtil(this), BasicArrayList__uget_objectArray(this), l_newCapacity))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BasicArrayList__m_trimToSize_0%(this%)
    Local l_oldCapacity%
    l_oldCapacity = jr_alen(BasicArrayList__uget_objectArray(this))
    If (BasicArrayList__uget_currentIndex(this) < l_oldCapacity) Then
        BasicArrayList__uset_objectArray(this, jm_copyOf_2__hAI(BasicArrayList__uget_arrayUtil(this), BasicArrayList__uget_objectArray(this), BasicArrayList__uget_currentIndex(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BasicArrayList__m_indexOf_1__pO__xAny%(this%, p_anyType%)
    Local l_anyType%, l_i%, jfirst_N70518%, jfirst_N70369%
    l_anyType = p_anyType
    If (l_anyType = 0) Then
        l_i = 0
        jfirst_N70518 = 1
        Repeat
            If (Not jfirst_N70518) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N70518 = 0
            If (Not (l_i < BasicArrayList__uget_currentIndex(this))) Then
                Exit
            EndIf
            If (jr_aget(BasicArrayList__uget_objectArray(this), l_i) = 0) Then
                Return l_i
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_i = 0
        jfirst_N70369 = 1
        Repeat
            If (Not jfirst_N70369) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N70369 = 0
            If (Not (l_i < BasicArrayList__uget_currentIndex(this))) Then
                Exit
            EndIf
            If (jm_equals_1__hO(l_anyType, jr_aget(BasicArrayList__uget_objectArray(this), l_i)) <> 0) Then
                Return l_i
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function BasicArrayList__m_lastIndexOf_1__pO__xAny%(this%, p_anyType%)
    Local l_anyType%, l_i%, jfirst_N70911%, jfirst_N70753%
    l_anyType = p_anyType
    If (l_anyType = 0) Then
        l_i = (BasicArrayList__uget_currentIndex(this) - 1)
        jfirst_N70911 = 1
        Repeat
            If (Not jfirst_N70911) Then
                l_i = (l_i - 1)
            EndIf
            jfirst_N70911 = 0
            If (Not (l_i >= 0)) Then
                Exit
            EndIf
            If (jr_aget(BasicArrayList__uget_objectArray(this), l_i) = 0) Then
                Return l_i
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_i = (BasicArrayList__uget_currentIndex(this) - 1)
        jfirst_N70753 = 1
        Repeat
            If (Not jfirst_N70753) Then
                l_i = (l_i - 1)
            EndIf
            jfirst_N70753 = 0
            If (Not (l_i >= 0)) Then
                Exit
            EndIf
            If (jm_equals_1__hO(l_anyType, jr_aget(BasicArrayList__uget_objectArray(this), l_i)) <> 0) Then
                Return l_i
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function BasicArrayList__m_get_1__pI%(this%, p_index%)
    Local l_index%, l_stringBuffer%
    l_index = p_index
    If (l_index >= BasicArrayList__uget_currentIndex(this)) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_INDEX_LABEL(CommonLabels__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, BasicArrayList__sget_SIZE())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, BasicArrayList__uget_currentIndex(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(IndexOutOfBoundsException__new_1(jm_toString_0(l_stringBuffer)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jr_aget(BasicArrayList__uget_objectArray(this), l_index)
    Return 0
    Return 0
End Function
Function BasicArrayList__m_set_2__pIO__xint_Any%(this%, p_index%, p_element%)
    Local l_index%, l_element%, l_stringBuffer%, l_oldValue%
    l_index = p_index
    l_element = p_element
    If (l_index >= BasicArrayList__uget_currentIndex(this)) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_INDEX_LABEL(CommonLabels__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, BasicArrayList__sget_SIZE())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, BasicArrayList__uget_currentIndex(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(IndexOutOfBoundsException__new_1(jm_toString_0(l_stringBuffer)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_oldValue = jr_aget(BasicArrayList__uget_objectArray(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(BasicArrayList__uget_objectArray(this), l_index, l_element)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_oldValue
    Return 0
    Return 0
End Function
Function BasicArrayList__m_clear_0%(this%)
    Local l_i%, jfirst_N71953%
    l_i = 0
    jfirst_N71953 = 1
    Repeat
        If (Not jfirst_N71953) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N71953 = 0
        If (Not (l_i < BasicArrayList__uget_currentIndex(this))) Then
            Exit
        EndIf
        jr_aset(BasicArrayList__uget_objectArray(this), l_i, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicArrayList__uset_currentIndex(this, 0)
    Return 0
    Return 0
End Function
Function BasicArrayList__m_size_0%(this%)
    Return BasicArrayList__uget_currentIndex(this)
    Return 0
    Return 0
End Function
Function BasicArrayList__m_isEmpty_0%(this%)
    Return (BasicArrayList__uget_currentIndex(this) = 0)
    Return 0
    Return 0
End Function
Function BasicArrayList__m_contains_1__pO__xAny%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Return (jm_indexOf_1__hO__xAny(this, l_anyType) >= 0)
    Return 0
    Return 0
End Function
Function BasicArrayList__m_toArray_0%(this%)
    Return jm_copyOf_2__hAI(BasicArrayList__uget_arrayUtil(this), BasicArrayList__uget_objectArray(this), BasicArrayList__uget_currentIndex(this))
    Return 0
    Return 0
End Function
Function BasicArrayList__m_toArrayType_1__pA__xAnyA%(this%, p_objectArray%)
    Local l_objectArray%
    l_objectArray = p_objectArray
    If (jr_alen(l_objectArray) < BasicArrayList__uget_currentIndex(this)) Then
        Return jm_copyOfType_3__hAIU(BasicArrayList__uget_arrayUtil(this), BasicArrayList__uget_objectArray(this), BasicArrayList__uget_currentIndex(this), jr_classOfObject(l_objectArray))
    EndIf
    jr_arraycopy(BasicArrayList__uget_objectArray(this), 0, l_objectArray, 0, BasicArrayList__uget_currentIndex(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jr_alen(l_objectArray) > BasicArrayList__uget_currentIndex(this)) Then
        jr_aset(l_objectArray, BasicArrayList__uget_currentIndex(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_objectArray
    Return 0
    Return 0
End Function
Function BasicArrayList__m_clone_0%(this%)
    Local l_size%, l_list%, l_anyType%, l_index%, jfirst_N72892%
    l_size = jm_size_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = BasicArrayListS__new_1(l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_anyType = 0
    l_index = 0
    jfirst_N72892 = 1
    Repeat
        If (Not jfirst_N72892) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72892 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_anyType = jr_aget(BasicArrayList__uget_objectArray(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO__xAny(l_list, l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_list
    Return 0
    Return 0
End Function
Function BasicArrayList__m_toString_0%(this%)
    Local l_COMMA_SEP%, l_stringBuffer%, l_index%, jfirst_N73194%
    l_COMMA_SEP = jgetf_COMMA_SEP(CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N73194 = 1
    Repeat
        If (Not jfirst_N73194) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73194 = 0
        If (Not (l_index < BasicArrayList__uget_currentIndex(this))) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(jr_aget(BasicArrayList__uget_objectArray(this), l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_COMMA_SEP)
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
; jstr jls_a30d246b6348a4b7 ", Size: "

