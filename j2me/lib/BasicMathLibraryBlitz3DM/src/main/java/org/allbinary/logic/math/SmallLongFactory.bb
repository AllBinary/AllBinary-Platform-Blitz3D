; jpackage org.allbinary.logic.math
; jclass SmallLongFactory extends Object
; jfield SmallLongFactory NEGATIVE_MAX POSITIVE_MAX INTEGER_ARRAY STRING_ARRAY MIN lastMin lastNegativeMin
Global SmallLongFactory__sinit% = 0
Global SmallLongFactory__sv_instance% = 0
Function SmallLongFactory__sget_instance%()
    SmallLongFactory__clinit()
    Return SmallLongFactory__sv_instance
    Return 0
End Function
Function SmallLongFactory__sset_instance%(v%)
    SmallLongFactory__clinit()
    SmallLongFactory__sv_instance = v
    Return v
    Return 0
End Function
Function SmallLongFactory__clinit%()
    If (SmallLongFactory__sinit <> 0) Then
        Return 0
    EndIf
    SmallLongFactory__sinit = 1
    Object__clinit()
    SmallLongFactory__sv_instance = SmallLongFactory__new_0()
    Return 0
    Return 0
End Function
Function SmallLongFactory__initFields%(this%)
    SmallLongFactory__uset_NEGATIVE_MAX(this, 500)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallLongFactory__uset_POSITIVE_MAX(this, 721)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallLongFactory__uset_INTEGER_ARRAY(this, jr_newArray((SmallLongFactory__uget_NEGATIVE_MAX(this) + SmallLongFactory__uget_POSITIVE_MAX(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallLongFactory__uset_STRING_ARRAY(this, jr_newArray((SmallLongFactory__uget_NEGATIVE_MAX(this) + SmallLongFactory__uget_POSITIVE_MAX(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallLongFactory__uset_MIN(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallLongFactory__uset_lastMin(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallLongFactory__uset_lastNegativeMin(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SmallLongFactory__s_getInstance_0%()
    SmallLongFactory__clinit()
    Return SmallLongFactory__sget_instance()
    Return 0
    Return 0
End Function
Function SmallLongFactory__m_initWithRange_2__pII%(this%, p_value%, p_negativeValue%)
    Local l_value%, l_negativeValue%, l_index%, jfirst_N66454%, jfirst_N66615%
    l_value = p_value
    l_negativeValue = p_negativeValue
    l_index = (l_value - 1)
    jfirst_N66454 = 1
    Repeat
        If (Not jfirst_N66454) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N66454 = 0
        If (Not (l_index >= SmallLongFactory__uget_lastMin(this))) Then
            Exit
        EndIf
        jr_aset(SmallLongFactory__uget_INTEGER_ARRAY(this), (l_index + SmallLongFactory__uget_NEGATIVE_MAX(this)), Long__new_1(l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (l_negativeValue - 1)
    jfirst_N66615 = 1
    Repeat
        If (Not jfirst_N66615) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N66615 = 0
        If (Not (l_index >= SmallLongFactory__uget_lastNegativeMin(this))) Then
            Exit
        EndIf
        jr_aset(SmallLongFactory__uget_INTEGER_ARRAY(this), l_index, Long__new_1((0 - l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (SmallLongFactory__uget_lastMin(this) < l_value) Then
        SmallLongFactory__uset_lastMin(this, l_value)
        SmallLongFactory__uset_MIN(this, l_value)
    EndIf
    If (SmallLongFactory__uget_lastNegativeMin(this) < l_negativeValue) Then
        SmallLongFactory__uset_lastNegativeMin(this, l_negativeValue)
    EndIf
    Return 0
    Return 0
End Function
Function SmallLongFactory__m_init_0%(this%)
    Local jt_0%, l_index%, jfirst_N67075%, jfirst_N67239%
    If (jr_aget(SmallLongFactory__uget_INTEGER_ARRAY(this), 0) = 0) Then
        jt_0 = (SmallLongFactory__uget_lastMin(this) < SmallLongFactory__uget_POSITIVE_MAX(this))
        If Not jt_0 Then
            jt_0 = (SmallLongFactory__uget_lastNegativeMin(this) < SmallLongFactory__uget_NEGATIVE_MAX(this))
        EndIf
        If jt_0 Then
            l_index = (SmallLongFactory__uget_POSITIVE_MAX(this) - 1)
            jfirst_N67075 = 1
            Repeat
                If (Not jfirst_N67075) Then
                    l_index = (l_index - 1)
                EndIf
                jfirst_N67075 = 0
                If (Not (l_index >= SmallLongFactory__uget_lastMin(this))) Then
                    Exit
                EndIf
                jr_aset(SmallLongFactory__uget_INTEGER_ARRAY(this), (l_index + SmallLongFactory__uget_NEGATIVE_MAX(this)), Long__new_1(l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_index = (SmallLongFactory__uget_NEGATIVE_MAX(this) - 1)
            jfirst_N67239 = 1
            Repeat
                If (Not jfirst_N67239) Then
                    l_index = (l_index - 1)
                EndIf
                jfirst_N67239 = 0
                If (Not (l_index >= SmallLongFactory__uget_lastNegativeMin(this))) Then
                    Exit
                EndIf
                jr_aset(SmallLongFactory__uget_INTEGER_ARRAY(this), l_index, Long__new_1((0 - l_index)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Return 0
            EndIf
            SmallLongFactory__uset_lastMin(this, SmallLongFactory__uget_POSITIVE_MAX(this))
            SmallLongFactory__uset_lastNegativeMin(this, SmallLongFactory__uget_NEGATIVE_MAX(this))
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function SmallLongFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallLongFactory__initFields(this)
    Return 0
    Return 0
End Function
Function SmallLongFactory__new_0%()
    Local this%
    SmallLongFactory__clinit()
    this = jnew(jcid_SmallLongFactory, jsize_SmallLongFactory)
    SmallLongFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SmallLongFactory__m_getInstanceNoThrow_1__pL%(this%, p_index%)
    Local l_index%
    l_index = p_index
    If ((l_index + SmallLongFactory__uget_NEGATIVE_MAX(this)) > (jr_alen(SmallLongFactory__uget_INTEGER_ARRAY(this)) - 1)) Then
        Return jr_aget(SmallLongFactory__uget_INTEGER_ARRAY(this), (($FFFFFFFF) + SmallLongFactory__uget_NEGATIVE_MAX(this)))
    EndIf
    Return jr_aget(SmallLongFactory__uget_INTEGER_ARRAY(this), ((l_index) + SmallLongFactory__uget_NEGATIVE_MAX(this)))
    Return 0
    Return 0
End Function
Function SmallLongFactory__m_getString_1__pI%(this%, p_index%)
    Local l_index%, l_i%
    l_index = p_index
    l_i = (l_index + SmallLongFactory__uget_NEGATIVE_MAX(this))
    If (jr_aget(SmallLongFactory__uget_STRING_ARRAY(this), l_i) = 0) Then
        jr_aset(SmallLongFactory__uget_STRING_ARRAY(this), l_i, jm_toString_0(jr_aget(SmallLongFactory__uget_INTEGER_ARRAY(this), l_i)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jr_aget(SmallLongFactory__uget_STRING_ARRAY(this), l_i)
    Return 0
    Return 0
End Function

