; jpackage org.allbinary.animation
; jclass PGUtil extends Object
Global PGUtil__sinit% = 0
Global PGUtil__sv_instance% = 0
Function PGUtil__sget_instance%()
    PGUtil__clinit()
    Return PGUtil__sv_instance
    Return 0
End Function
Function PGUtil__sset_instance%(v%)
    PGUtil__clinit()
    PGUtil__sv_instance = v
    Return v
    Return 0
End Function
Function PGUtil__clinit%()
    If (PGUtil__sinit <> 0) Then
        Return 0
    EndIf
    PGUtil__sinit = 1
    Object__clinit()
    PGUtil__sv_instance = PGUtil__new_0()
    Return 0
    Return 0
End Function
Function PGUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function PGUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PGUtil__initFields(this)
    Return 0
End Function
Function PGUtil__new_0%()
    Local this%
    PGUtil__clinit()
    this = jnew(jcid_PGUtil, jsize_PGUtil)
    PGUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PGUtil__s_getInstance_0%()
    PGUtil__clinit()
    Return PGUtil__sget_instance()
    Return 0
    Return 0
End Function
Function PGUtil__m_flattenCubicBezier_12__pIIIIIIIIAAAI%(this%, p_x0%, p_y0%, p_x1%, p_y1%, p_x2%, p_y2%, p_x3%, p_y3%, p_outX%, p_outY%, p_count%, p_maxPoints%)
    Local l_x0%, l_y0%, l_x1%, l_y1%, l_x2%, l_y2%, l_x3%, l_y3%, l_outX%, l_outY%, l_count%
    Local l_maxPoints%, l_fixedPoint%, l_steps%, l_i%, jfirst_N65848%, l_t%, l_mt%, l_mt3%, l_mt2t3%
    Local l_mtt23%, l_t3%, l_x%, l_y%
    l_x0 = p_x0
    l_y0 = p_y0
    l_x1 = p_x1
    l_y1 = p_y1
    l_x2 = p_x2
    l_y2 = p_y2
    l_x3 = p_x3
    l_y3 = p_y3
    l_outX = p_outX
    l_outY = p_outY
    l_count = p_count
    l_maxPoints = p_maxPoints
    l_fixedPoint = FixedPoint__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_steps = 10
    l_i = 1
    jfirst_N65848 = 1
    Repeat
        If (Not jfirst_N65848) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N65848 = 0
        If (Not (l_i <= l_steps)) Then
            Exit
        EndIf
        l_t = jm_div_2__hII(l_fixedPoint, jm_toFixed_1__hD(l_fixedPoint, jl2d(l_i)), jm_toFixed_1__hI(l_fixedPoint, l_steps))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_mt = (jgetf_ONE(l_fixedPoint) - l_t)
        l_mt3 = jm_mul_2__hII(l_fixedPoint, jm_mul_2__hII(l_fixedPoint, l_mt, l_mt), l_mt)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_mt2t3 = (3 * jm_mul_2__hII(l_fixedPoint, jm_mul_2__hII(l_fixedPoint, l_mt, l_mt), l_t))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_mtt23 = (3 * jm_mul_2__hII(l_fixedPoint, jm_mul_2__hII(l_fixedPoint, l_mt, l_t), l_t))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_t3 = jm_mul_2__hII(l_fixedPoint, jm_mul_2__hII(l_fixedPoint, l_t, l_t), l_t)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_x = (((jm_mul_2__hII(l_fixedPoint, l_mt3, l_x0) + jm_mul_2__hII(l_fixedPoint, l_mt2t3, l_x1)) + jm_mul_2__hII(l_fixedPoint, l_mtt23, l_x2)) + jm_mul_2__hII(l_fixedPoint, l_t3, l_x3))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_y = (((jm_mul_2__hII(l_fixedPoint, l_mt3, l_y0) + jm_mul_2__hII(l_fixedPoint, l_mt2t3, l_y1)) + jm_mul_2__hII(l_fixedPoint, l_mtt23, l_y2)) + jm_mul_2__hII(l_fixedPoint, l_t3, l_y3))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jr_aget(l_count, 0) < l_maxPoints) Then
            jr_aset(l_outX, jr_aget(l_count, 0), l_x)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_outY, jr_aget(l_count, 0), l_y)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_count, 0, (jr_aget(l_count, 0) + 1))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

