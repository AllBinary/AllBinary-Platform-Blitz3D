; jpackage org.allbinary.logic.math.permutations
; jclass ComparableObject extends Object implements Comparable
Global ComparableObject__sinit% = 0
Function ComparableObject__clinit%()
    If (ComparableObject__sinit <> 0) Then
        Return 0
    EndIf
    ComparableObject__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ComparableObject__initFields%(this%)
    Return 0
    Return 0
End Function
Function ComparableObject__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ComparableObject__initFields(this)
    Return 0
End Function
Function ComparableObject__new_0%()
    Local this%
    ComparableObject__clinit()
    this = jnew(jcid_ComparableObject, jsize_ComparableObject)
    ComparableObject__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ComparableObject__m_compareTo_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    If (jm_hashCode_1__hO(TsUtil__s_getInstance_0(), this) < jm_hashCode_1__hO__xAny(TsUtil__s_getInstance_0(), l_anyType)) Then
        Return ($FFFFFFFF)
    ElseIf (jm_hashCode_1__hO(TsUtil__s_getInstance_0(), this) > jm_hashCode_1__hO__xAny(TsUtil__s_getInstance_0(), l_anyType)) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function

