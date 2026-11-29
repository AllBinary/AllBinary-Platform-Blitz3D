; jpackage org.allbinary.logic.math.vector
; jclass AxisMathVectorUtil extends Object
; jfield AxisMathVectorUtil noDecimalTrigTable
Global AxisMathVectorUtil__sinit% = 0
Global AxisMathVectorUtil__sv_instance% = 0
Function AxisMathVectorUtil__sget_instance%()
    AxisMathVectorUtil__clinit()
    Return AxisMathVectorUtil__sv_instance
    Return 0
End Function
Function AxisMathVectorUtil__sset_instance%(v%)
    AxisMathVectorUtil__clinit()
    AxisMathVectorUtil__sv_instance = v
    Return v
    Return 0
End Function
Function AxisMathVectorUtil__clinit%()
    If (AxisMathVectorUtil__sinit <> 0) Then
        Return 0
    EndIf
    AxisMathVectorUtil__sinit = 1
    Object__clinit()
    AxisMathVectorUtil__sv_instance = AxisMathVectorUtil__new_0()
    Return 0
    Return 0
End Function
Function AxisMathVectorUtil__initFields%(this%)
    AxisMathVectorUtil__uset_noDecimalTrigTable(this, NoDecimalTrigTable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AxisMathVectorUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AxisMathVectorUtil__initFields(this)
    Return 0
End Function
Function AxisMathVectorUtil__new_0%()
    Local this%
    AxisMathVectorUtil__clinit()
    this = jnew(jcid_AxisMathVectorUtil, jsize_AxisMathVectorUtil)
    AxisMathVectorUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AxisMathVectorUtil__s_getInstance_0%()
    AxisMathVectorUtil__clinit()
    Return AxisMathVectorUtil__sget_instance()
    Return 0
    Return 0
End Function
Function AxisMathVectorUtil__m_calculateX_2__pLI%(this%, p_magnitude%, p_angle%)
    Local l_magnitude%, l_angle%
    l_magnitude = p_magnitude
    l_angle = p_angle
    Return jldiv((l_magnitude * jm_cos_1__hI(AxisMathVectorUtil__uget_noDecimalTrigTable(this), l_angle)), 10)
    Return 0
    Return 0
End Function
Function AxisMathVectorUtil__m_calculateY_2__pLI%(this%, p_magnitude%, p_angle%)
    Local l_magnitude%, l_angle%
    l_magnitude = p_magnitude
    l_angle = p_angle
    Return jldiv((l_magnitude * jm_sin_1__hI(AxisMathVectorUtil__uget_noDecimalTrigTable(this), l_angle)), 10)
    Return 0
    Return 0
End Function
Function AxisMathVectorUtil__m_calculateZ_2__pLI%(this%, p_magnitude%, p_otherAngle%)
    Local l_magnitude%, l_otherAngle%
    l_magnitude = p_magnitude
    l_otherAngle = p_otherAngle
    Return jldiv((l_magnitude * jm_sin_1__hI(AxisMathVectorUtil__uget_noDecimalTrigTable(this), l_otherAngle)), 10)
    Return 0
    Return 0
End Function

