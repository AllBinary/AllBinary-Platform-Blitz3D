; jpackage org.allbinary.math
; jclass AngleIncrementInfoFactory extends Object
; jfield AngleIncrementInfoFactory angleIncrementInfo
Global AngleIncrementInfoFactory__sinit% = 0
Global AngleIncrementInfoFactory__sv_instance% = 0
Function AngleIncrementInfoFactory__sget_instance%()
    AngleIncrementInfoFactory__clinit()
    Return AngleIncrementInfoFactory__sv_instance
    Return 0
End Function
Function AngleIncrementInfoFactory__sset_instance%(v%)
    AngleIncrementInfoFactory__clinit()
    AngleIncrementInfoFactory__sv_instance = v
    Return v
    Return 0
End Function
Function AngleIncrementInfoFactory__clinit%()
    If (AngleIncrementInfoFactory__sinit <> 0) Then
        Return 0
    EndIf
    AngleIncrementInfoFactory__sinit = 1
    Object__clinit()
    AngleIncrementInfoFactory__sv_instance = AngleIncrementInfoFactory__new_0()
    Return 0
    Return 0
End Function
Function AngleIncrementInfoFactory__initFields%(this%)
    AngleIncrementInfoFactory__uset_angleIncrementInfo(this, jr_newArray(jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AngleIncrementInfoFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AngleIncrementInfoFactory__initFields(this)
    Return 0
End Function
Function AngleIncrementInfoFactory__new_0%()
    Local this%
    AngleIncrementInfoFactory__clinit()
    this = jnew(jcid_AngleIncrementInfoFactory, jsize_AngleIncrementInfoFactory)
    AngleIncrementInfoFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AngleIncrementInfoFactory__s_getInstance_0%()
    AngleIncrementInfoFactory__clinit()
    Return AngleIncrementInfoFactory__sget_instance()
    Return 0
    Return 0
End Function
Function AngleIncrementInfoFactory__m_getAt_1__pI%(this%, p_angleIncrement%)
    Local l_angleIncrement%, l_halfAngleIncrement%, l_angleIncrementInfo%, l_angleIncrementInfoCanBeNull%
    l_angleIncrement = p_angleIncrement
    l_halfAngleIncrement = (jishr(l_angleIncrement, 1))
    l_angleIncrementInfo = 0
    l_angleIncrementInfoCanBeNull = jr_aget(AngleIncrementInfoFactory__uget_angleIncrementInfo(this), l_halfAngleIncrement)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_angleIncrementInfoCanBeNull = 0) Then
        l_angleIncrementInfo = AngleIncrementInfo__new_1(l_angleIncrement)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(AngleIncrementInfoFactory__uget_angleIncrementInfo(this), l_halfAngleIncrement, l_angleIncrementInfo)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_angleIncrementInfo
    Else
        l_angleIncrementInfo = l_angleIncrementInfoCanBeNull
    EndIf
    Return l_angleIncrementInfo
    Return 0
    Return 0
End Function

