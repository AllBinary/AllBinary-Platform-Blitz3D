; jpackage org.allbinary.logic.math.vector
; jclass YAxisMathVector extends MathVector
Global YAxisMathVector__sinit% = 0
Function YAxisMathVector__clinit%()
    If (YAxisMathVector__sinit <> 0) Then
        Return 0
    EndIf
    YAxisMathVector__sinit = 1
    MathVector__clinit()
    Return 0
    Return 0
End Function
Function YAxisMathVector__initFields%(this%)
    Return 0
    Return 0
End Function
Function YAxisMathVector__init_2%(this%, p_magnitudeBasicDecimal%, p_direction%)
    Local l_magnitudeBasicDecimal%, l_direction%
    l_magnitudeBasicDecimal = p_magnitudeBasicDecimal
    l_direction = p_direction
    MathVector__init_2(this, l_magnitudeBasicDecimal, l_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    YAxisMathVector__initFields(this)
    jm_calculate_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function YAxisMathVector__new_2%(p_magnitudeBasicDecimal%, p_direction%)
    Local this%
    YAxisMathVector__clinit()
    this = jnew(jcid_YAxisMathVector, jsize_YAxisMathVector)
    YAxisMathVector__init_2(this, p_magnitudeBasicDecimal, p_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function YAxisMathVector__m_getResult_0%(this%)
    Return YAxisMathVector__uget_resultBasicDecimal(this)
    Return 0
    Return 0
End Function
Function YAxisMathVector__m_calculate_0%(this%)
    Local l_result%
    l_result = YAxisMathVectorUtil__s_calculate_2__hLI(jm_getUnscaled_0(jm_getMagnitude_0(this)), jm_getDirection_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    YAxisMathVector__uset_resultBasicDecimal(this, BasicDecimal__new_1(l_result))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

