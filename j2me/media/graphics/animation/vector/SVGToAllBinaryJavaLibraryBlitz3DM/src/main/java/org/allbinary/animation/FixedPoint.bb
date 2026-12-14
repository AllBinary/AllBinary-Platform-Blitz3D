; jpackage org.allbinary.animation
; jclass FixedPoint extends Object
; jfield FixedPoint ONE
Global FixedPoint__sinit% = 0
Global FixedPoint__sv_instance% = 0
Function FixedPoint__sget_instance%()
    FixedPoint__clinit()
    Return FixedPoint__sv_instance
    Return 0
End Function
Function FixedPoint__sset_instance%(v%)
    FixedPoint__clinit()
    FixedPoint__sv_instance = v
    Return v
    Return 0
End Function
Function FixedPoint__clinit%()
    If (FixedPoint__sinit <> 0) Then
        Return 0
    EndIf
    FixedPoint__sinit = 1
    Object__clinit()
    FixedPoint__sv_instance = FixedPoint__new_0()
    Return 0
    Return 0
End Function
Function FixedPoint__initFields%(this%)
    FixedPoint__uset_ONE(this, jishl(1, 16))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FixedPoint__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return FixedPoint__initFields(this)
    Return 0
End Function
Function FixedPoint__new_0%()
    Local this%
    FixedPoint__clinit()
    this = jnew(jcid_FixedPoint, jsize_FixedPoint)
    FixedPoint__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FixedPoint__s_getInstance_0%()
    FixedPoint__clinit()
    Return FixedPoint__sget_instance()
    Return 0
    Return 0
End Function
Function FixedPoint__m_toFixed_1__pD__xdouble%(this%, p_val%)
    Local l_val%
    l_val = p_val
    Return jr_d2i((jd((jf(l_val) * jf(1199570944)))))
    Return 0
    Return 0
End Function
Function FixedPoint__m_toFixed_1__pD__xfloat%(this%, p_val%)
    Local l_val%
    l_val = p_val
    Return jr_d2i((jd((jf(l_val) * jf(1199570944)))))
    Return 0
    Return 0
End Function
Function FixedPoint__m_mul_2__pII%(this%, p_a%, p_b%)
    Local l_a%, l_b%
    l_a = p_a
    l_b = p_b
    Return (jlshr(((l_a * l_b)), 16))
    Return 0
    Return 0
End Function
Function FixedPoint__m_div_2__pII%(this%, p_a%, p_b%)
    Local l_a%, l_b%
    l_a = p_a
    l_b = p_b
    Return (jldiv((jlshl((l_a), 16)), l_b))
    Return 0
    Return 0
End Function
Function FixedPoint__m_toInt_1__pI%(this%, p_fixed%)
    Local l_fixed%
    l_fixed = p_fixed
    Return jishr(l_fixed, 16)
    Return 0
    Return 0
End Function

