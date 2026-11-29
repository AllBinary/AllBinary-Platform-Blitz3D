; jpackage org.allbinary.logic.math
; jclass MathUtil extends Object
; jfield MathUtil ACCURACY
Global MathUtil__sinit% = 0
Global MathUtil__sv_instance% = 0
Function MathUtil__sget_instance%()
    MathUtil__clinit()
    Return MathUtil__sv_instance
    Return 0
End Function
Function MathUtil__sset_instance%(v%)
    MathUtil__clinit()
    MathUtil__sv_instance = v
    Return v
    Return 0
End Function
Function MathUtil__clinit%()
    If (MathUtil__sinit <> 0) Then
        Return 0
    EndIf
    MathUtil__sinit = 1
    Object__clinit()
    MathUtil__sv_instance = MathUtil__new_0()
    Return 0
    Return 0
End Function
Function MathUtil__initFields%(this%)
    MathUtil__uset_ACCURACY(this, 100)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MathUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MathUtil__initFields(this)
    Return 0
End Function
Function MathUtil__new_0%()
    Local this%
    MathUtil__clinit()
    this = jnew(jcid_MathUtil, jsize_MathUtil)
    MathUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MathUtil__s_getInstance_0%()
    MathUtil__clinit()
    Return MathUtil__sget_instance()
    Return 0
    Return 0
End Function
Function MathUtil__m_getTotalDigits_1__pI%(this%, p_digits%)
    Local l_digits%, l_total%
    l_digits = p_digits
    l_total = 0
    While (l_digits > 0)
        l_digits = jidiv(l_digits, 10)
        l_total = (l_total + 1)
    Wend
    Return l_total
    Return 0
    Return 0
End Function
Function MathUtil__m_sqrt_1__pI%(this%, p_value%)
    Local l_value%, l_accumulated%, l_result%, jfirst_N66096%
    l_value = p_value
    If (l_value <= 1) Then
        Return l_value
    EndIf
    l_accumulated = jishr(l_value, 1)
    l_result = jishr(((l_accumulated + (jidiv(l_value, l_accumulated)))), 1)
    jfirst_N66096 = 1
    Repeat
        If ((Not jfirst_N66096) And (Not (l_accumulated > l_result))) Then
            Exit
        EndIf
        jfirst_N66096 = 0
        l_accumulated = l_result
        l_result = jishr(((l_accumulated + (jidiv(l_value, l_accumulated)))), 1)
    Forever
    Return l_accumulated
    Return 0
    Return 0
End Function
Function MathUtil__m_sqrtd_1__pI%(this%, p_x%)
    Local l_x%, l_result%, l_index%, jfirst_N66452%
    l_x = p_x
    If (l_x = 0) Then
        Return 0
    EndIf
    If (l_x < 0) Then
        Return jd((0.0 - jf(1065353216)))
    EndIf
    l_result = jl2d(l_x)
    l_index = 0
    jfirst_N66452 = 1
    Repeat
        If (Not jfirst_N66452) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66452 = 0
        If (Not (l_index < MathUtil__uget_ACCURACY(this))) Then
            Exit
        EndIf
        l_result = jd((jf((jd((jf(l_result) + jf((jd((jf(jl2d(l_x)) / jf(l_result))))))))) / jf(1073741824)))
    Forever
    Return l_result
    Return 0
    Return 0
End Function
Function MathUtil__m_abs_1__pI%(this%, p_value%)
    Local l_value%, jt_0%
    l_value = p_value
    If ((l_value < 0)) Then
        jt_0 = (0 - l_value)
    Else
        jt_0 = l_value
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function
Function MathUtil__m_abslong_1__pL%(this%, p_value%)
    Local l_value%, jt_0%
    l_value = p_value
    If ((l_value < 0)) Then
        jt_0 = (-l_value)
    Else
        jt_0 = l_value
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function
Function MathUtil__m_min_2__pII%(this%, p_value%, p_value2%)
    Local l_value%, l_value2%, jt_0%
    l_value = p_value
    l_value2 = p_value2
    If ((l_value <= l_value2)) Then
        jt_0 = l_value
    Else
        jt_0 = l_value2
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function
Function MathUtil__m_max_2__pII%(this%, p_value%, p_value2%)
    Local l_value%, l_value2%, jt_0%
    l_value = p_value
    l_value2 = p_value2
    If ((l_value >= l_value2)) Then
        jt_0 = l_value
    Else
        jt_0 = l_value2
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function

