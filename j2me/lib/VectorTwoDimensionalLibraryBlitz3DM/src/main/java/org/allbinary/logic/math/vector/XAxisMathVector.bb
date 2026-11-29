; jpackage org.allbinary.logic.math.vector
; jclass XAxisMathVector extends MathVector
Global XAxisMathVector__sinit% = 0
Function XAxisMathVector__clinit%()
    If (XAxisMathVector__sinit <> 0) Then
        Return 0
    EndIf
    XAxisMathVector__sinit = 1
    MathVector__clinit()
    Return 0
    Return 0
End Function
Function XAxisMathVector__initFields%(this%)
    Return 0
    Return 0
End Function
Function XAxisMathVector__init_2%(this%, p_magnitudeBasicDecimal%, p_direction%)
    Local l_magnitudeBasicDecimal%, l_direction%
    l_magnitudeBasicDecimal = p_magnitudeBasicDecimal
    l_direction = p_direction
    MathVector__init_2(this, l_magnitudeBasicDecimal, l_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    XAxisMathVector__initFields(this)
    jm_calculate_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function XAxisMathVector__new_2%(p_magnitudeBasicDecimal%, p_direction%)
    Local this%
    XAxisMathVector__clinit()
    this = jnew(jcid_XAxisMathVector, jsize_XAxisMathVector)
    XAxisMathVector__init_2(this, p_magnitudeBasicDecimal, p_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function XAxisMathVector__m_calculate_0%(this%)
    Local l_result%
    l_result = YAxisMathVectorUtil__s_calculate_2__hLI(jm_getUnscaled_0(jm_getMagnitude_0(this)), jm_getDirection_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    XAxisMathVector__uset_resultBasicDecimal(this, BasicDecimal__new_1(l_result))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

