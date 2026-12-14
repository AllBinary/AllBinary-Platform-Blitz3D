; jpackage org.allbinary.game.physics.velocity
; jclass BasicVelocityProperties extends Object implements BasicVelocityInterface
; jfield BasicVelocityProperties logUtil velocityXBasicDecimal velocityYBasicDecimal velocityZBasicDecimal axisMathVectorUtil directionUtil
Global BasicVelocityProperties__sinit% = 0
Function BasicVelocityProperties__clinit%()
    If (BasicVelocityProperties__sinit <> 0) Then
        Return 0
    EndIf
    BasicVelocityProperties__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicVelocityProperties__initFields%(this%)
    BasicVelocityProperties__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicVelocityProperties__uset_axisMathVectorUtil(this, AxisMathVectorUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicVelocityProperties__uset_directionUtil(this, DirectionUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicVelocityProperties__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicVelocityProperties__initFields(this)
    BasicVelocityProperties__uset_velocityXBasicDecimal(this, BasicDecimal__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicVelocityProperties__uset_velocityYBasicDecimal(this, BasicDecimal__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicVelocityProperties__uset_velocityZBasicDecimal(this, BasicDecimal__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicVelocityProperties__new_0%()
    Local this%
    BasicVelocityProperties__clinit()
    this = jnew(jcid_BasicVelocityProperties, jsize_BasicVelocityProperties)
    BasicVelocityProperties__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicVelocityProperties__m_zero_0%(this%)
    jm_setint_1__hI(BasicVelocityProperties__uget_velocityXBasicDecimal(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setint_1__hI(BasicVelocityProperties__uget_velocityYBasicDecimal(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setint_1__hI(BasicVelocityProperties__uget_velocityZBasicDecimal(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicVelocityProperties__m_getVelocityXBasicDecimalP_0%(this%)
    Return BasicVelocityProperties__uget_velocityXBasicDecimal(this)
    Return 0
    Return 0
End Function
Function BasicVelocityProperties__m_getVelocityYBasicDecimalP_0%(this%)
    Return BasicVelocityProperties__uget_velocityYBasicDecimal(this)
    Return 0
    Return 0
End Function
Function BasicVelocityProperties__m_getVelocityZBasicDecimalP_0%(this%)
    Return BasicVelocityProperties__uget_velocityZBasicDecimal(this)
    Return 0
    Return 0
End Function
Function BasicVelocityProperties__m_setVelocityWithBigDecimalAndDirection_3__pOOO%(this%, p_magnitudeBasicDecimal%, p_direction%, p_otherDirection%)
    Local l_magnitudeBasicDecimal%, l_direction%, l_otherDirection%, l_angle%, l_otherAngle%
    l_magnitudeBasicDecimal = p_magnitudeBasicDecimal
    l_direction = p_direction
    l_otherDirection = p_otherDirection
    l_angle = jm_getAngle_1__hO__xDirection(BasicVelocityProperties__uget_directionUtil(this), l_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_otherAngle = jm_getAngle_1__hO__xDirection(BasicVelocityProperties__uget_directionUtil(this), l_otherDirection)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVelocityWithBigDecimal_3__hOOO__xBasicDecimal_Angle_Angle(this, l_magnitudeBasicDecimal, l_angle, l_otherAngle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicVelocityProperties__m_setVelocityWithDirection_3__pLOO%(this%, p_magnitude%, p_direction%, p_otherDirection%)
    Local l_magnitude%, l_direction%, l_otherDirection%, l_angle%, l_otherAngle%
    l_magnitude = p_magnitude
    l_direction = p_direction
    l_otherDirection = p_otherDirection
    l_angle = jm_getAngle_1__hO__xDirection(BasicVelocityProperties__uget_directionUtil(this), l_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_otherAngle = jm_getAngle_1__hO__xDirection(BasicVelocityProperties__uget_directionUtil(this), l_otherDirection)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVelocity_3__hLOO__xlong_Angle_Angle(this, l_magnitude, l_angle, l_otherAngle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicVelocityProperties__m_addVelocityWithBigDecimalAndDirection_3__pOOO%(this%, p_magnitudeBasicDecimal%, p_direction%, p_otherDirection%)
    Local l_magnitudeBasicDecimal%, l_direction%, l_otherDirection%, l_angle%, l_otherAngle%
    l_magnitudeBasicDecimal = p_magnitudeBasicDecimal
    l_direction = p_direction
    l_otherDirection = p_otherDirection
    l_angle = jm_getAngle_1__hO__xDirection(BasicVelocityProperties__uget_directionUtil(this), l_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_otherAngle = jm_getAngle_1__hO__xDirection(BasicVelocityProperties__uget_directionUtil(this), l_otherDirection)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addVelocityWithBigDecimal_3__hOOO__xBasicDecimal_Angle_Angle(this, l_magnitudeBasicDecimal, l_angle, l_otherAngle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicVelocityProperties__m_addVelocityWithDirection_3__pLOO%(this%, p_magnitude%, p_direction%, p_otherDirection%)
    Local l_magnitude%, l_direction%, l_otherDirection%, l_angle%, l_otherAngle%
    l_magnitude = p_magnitude
    l_direction = p_direction
    l_otherDirection = p_otherDirection
    l_angle = jm_getAngle_1__hO__xDirection(BasicVelocityProperties__uget_directionUtil(this), l_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_otherAngle = jm_getAngle_1__hO__xDirection(BasicVelocityProperties__uget_directionUtil(this), l_otherDirection)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addVelocity_3__hLOO__xlong_Angle_Angle(this, l_magnitude, l_angle, l_otherAngle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicVelocityProperties__m_setVelocityWithBigDecimal_3__pOOO%(this%, p_magnitudeBasicDecimal%, p_angle%, p_otherAngle%)
    Local l_magnitudeBasicDecimal%, l_angle%, l_otherAngle%, l_magnitude%
    l_magnitudeBasicDecimal = p_magnitudeBasicDecimal
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    l_magnitude = jm_getUnscaled_0(l_magnitudeBasicDecimal)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVelocity_3__hLOO__xlong_Angle_Angle(this, l_magnitude, l_angle, l_otherAngle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicVelocityProperties__m_addVelocityWithBigDecimal_3__pOOO%(this%, p_magnitudeBasicDecimal%, p_angle%, p_otherAngle%)
    Local l_magnitudeBasicDecimal%, l_angle%, l_otherAngle%, l_magnitude%
    l_magnitudeBasicDecimal = p_magnitudeBasicDecimal
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    l_magnitude = jm_getUnscaled_0(l_magnitudeBasicDecimal)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addVelocity_3__hLOO__xlong_Angle_Angle(this, l_magnitude, l_angle, l_otherAngle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicVelocityProperties__m_setVelocity_3__pLOO%(this%, p_magnitude%, p_angle%, p_otherAngle%)
    Local l_magnitude%, l_angle%, l_otherAngle%
    l_magnitude = p_magnitude
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    jm_setVelocityi_3__hLII(this, l_magnitude, jm_getValue_0(l_angle), jm_getValue_0(l_otherAngle))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicVelocityProperties__m_addVelocity_3__pLOO%(this%, p_magnitude%, p_angle%, p_otherAngle%)
    Local l_magnitude%, l_angle%, l_otherAngle%
    l_magnitude = p_magnitude
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    jm_addVelocityi_3__hLII(this, l_magnitude, jm_getValue_0(l_angle), jm_getValue_0(l_otherAngle))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicVelocityProperties__m_setVelocityi_3__pLII%(this%, p_magnitude%, p_angle%, p_otherAngle%)
    Local l_magnitude%, l_angle%, l_otherAngle%, l_xVector%, l_yVector%, l_zVector%
    l_magnitude = p_magnitude
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    l_xVector = (jldiv(jm_calculateX_2__hLI(BasicVelocityProperties__uget_axisMathVectorUtil(this), l_magnitude, l_angle), jm_getScaledFactorValue_0(BasicVelocityProperties__uget_velocityXBasicDecimal(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yVector = (jldiv(jm_calculateY_2__hLI(BasicVelocityProperties__uget_axisMathVectorUtil(this), l_magnitude, l_angle), jm_getScaledFactorValue_0(BasicVelocityProperties__uget_velocityYBasicDecimal(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_zVector = (jldiv(jm_calculateZ_2__hLI(BasicVelocityProperties__uget_axisMathVectorUtil(this), l_magnitude, l_otherAngle), jm_getScaledFactorValue_0(BasicVelocityProperties__uget_velocityZBasicDecimal(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setlong_1__hL(BasicVelocityProperties__uget_velocityXBasicDecimal(this), l_xVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setlong_1__hL(BasicVelocityProperties__uget_velocityYBasicDecimal(this), l_yVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setlong_1__hL(BasicVelocityProperties__uget_velocityZBasicDecimal(this), l_zVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicVelocityProperties__m_addVelocityi_3__pLII%(this%, p_magnitude%, p_angle%, p_otherAngle%)
    Local l_magnitude%, l_angle%, l_otherAngle%, l_xVector%, l_yVector%, l_zVector%
    l_magnitude = p_magnitude
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    l_xVector = (jldiv(jm_calculateX_2__hLI(BasicVelocityProperties__uget_axisMathVectorUtil(this), l_magnitude, l_angle), jm_getScaledFactorValue_0(BasicVelocityProperties__uget_velocityXBasicDecimal(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yVector = (jldiv(jm_calculateY_2__hLI(BasicVelocityProperties__uget_axisMathVectorUtil(this), l_magnitude, l_angle), jm_getScaledFactorValue_0(BasicVelocityProperties__uget_velocityYBasicDecimal(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_zVector = (jldiv(jm_calculateZ_2__hLI(BasicVelocityProperties__uget_axisMathVectorUtil(this), l_magnitude, l_otherAngle), jm_getScaledFactorValue_0(BasicVelocityProperties__uget_velocityZBasicDecimal(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addlong_1__hL(BasicVelocityProperties__uget_velocityXBasicDecimal(this), l_xVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addlong_1__hL(BasicVelocityProperties__uget_velocityYBasicDecimal(this), l_yVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addlong_1__hL(BasicVelocityProperties__uget_velocityZBasicDecimal(this), l_zVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicVelocityProperties__m_toString_0%(this%)
    Local l_commonSeps%, l_positionStrings%, l_stringBuffer%, l_stringUtil%
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_positionStrings = PositionStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_3a4010f21e99833f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_X_LABEL(l_positionStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(l_stringUtil, BasicVelocityProperties__uget_velocityXBasicDecimal(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_Y_LABEL(l_positionStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(l_stringUtil, BasicVelocityProperties__uget_velocityYBasicDecimal(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_Z_LABEL(l_positionStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(l_stringUtil, BasicVelocityProperties__uget_velocityZBasicDecimal(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_3a4010f21e99833f "Velocity "

