; jpackage org.allbinary.logic.math.vector
; jclass MathVector extends Object implements MathVectorInterface
; jfield MathVector magnitudeBasicDecimal direction resultBasicDecimal
Global MathVector__sinit% = 0
Function MathVector__clinit%()
    If (MathVector__sinit <> 0) Then
        Return 0
    EndIf
    MathVector__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MathVector__initFields%(this%)
    Return 0
    Return 0
End Function
Function MathVector__init_2%(this%, p_magnitudeBasicDecimal%, p_direction%)
    Local l_magnitudeBasicDecimal%, l_direction%
    l_magnitudeBasicDecimal = p_magnitudeBasicDecimal
    l_direction = p_direction
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MathVector__initFields(this)
    MathVector__uset_magnitudeBasicDecimal(this, l_magnitudeBasicDecimal)
    MathVector__uset_direction(this, l_direction)
    Return 0
    Return 0
End Function
Function MathVector__new_2%(p_magnitudeBasicDecimal%, p_direction%)
    Local this%
    MathVector__clinit()
    this = jnew(jcid_MathVector, jsize_MathVector)
    MathVector__init_2(this, p_magnitudeBasicDecimal, p_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MathVector__m_getMagnitude_0%(this%)
    Return MathVector__uget_magnitudeBasicDecimal(this)
    Return 0
    Return 0
End Function
Function MathVector__m_getDirection_0%(this%)
    Return MathVector__uget_direction(this)
    Return 0
    Return 0
End Function
Function MathVector__m_getResult_0%(this%)
    Return MathVector__uget_resultBasicDecimal(this)
    Return 0
    Return 0
End Function

