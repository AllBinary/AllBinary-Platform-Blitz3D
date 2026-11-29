; jpackage org.allbinary.animation.image
; jclass ImageArrayRotationAnimationInfo extends Object
; jfield ImageArrayRotationAnimationInfo imageArray angleIncrement totalAngle dx dy
Global ImageArrayRotationAnimationInfo__sinit% = 0
Function ImageArrayRotationAnimationInfo__clinit%()
    If (ImageArrayRotationAnimationInfo__sinit <> 0) Then
        Return 0
    EndIf
    ImageArrayRotationAnimationInfo__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationInfo__init_5%(this%, p_imageArray%, p_angleIncrement%, p_totalAngle%, p_dx%, p_dy%)
    Local l_imageArray%, l_angleIncrement%, l_totalAngle%, l_dx%, l_dy%
    l_imageArray = p_imageArray
    l_angleIncrement = p_angleIncrement
    l_totalAngle = p_totalAngle
    l_dx = p_dx
    l_dy = p_dy
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArrayRotationAnimationInfo__initFields(this)
    ImageArrayRotationAnimationInfo__uset_imageArray(this, l_imageArray)
    ImageArrayRotationAnimationInfo__uset_angleIncrement(this, l_angleIncrement)
    ImageArrayRotationAnimationInfo__uset_totalAngle(this, l_totalAngle)
    ImageArrayRotationAnimationInfo__uset_dx(this, l_dx)
    ImageArrayRotationAnimationInfo__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationInfo__new_5%(p_imageArray%, p_angleIncrement%, p_totalAngle%, p_dx%, p_dy%)
    Local this%
    ImageArrayRotationAnimationInfo__clinit()
    this = jnew(jcid_ImageArrayRotationAnimationInfo, jsize_ImageArrayRotationAnimationInfo)
    ImageArrayRotationAnimationInfo__init_5(this, p_imageArray, p_angleIncrement, p_totalAngle, p_dx, p_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageArrayRotationAnimationInfo__m_setImageArray_1__pA%(this%, p_imageArray%)
    Local l_imageArray%
    l_imageArray = p_imageArray
    ImageArrayRotationAnimationInfo__uset_imageArray(this, l_imageArray)
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationInfo__m_getImageArray_0%(this%)
    Return ImageArrayRotationAnimationInfo__uget_imageArray(this)
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationInfo__m_getAngleInfoP_0%(this%)
    Return AngleInfo__s_getInstance_1__hI(jr_i16(ImageArrayRotationAnimationInfo__uget_angleIncrement(this)))
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationInfo__m_setTotalAngle_1__pI%(this%, p_totalAngle%)
    Local l_totalAngle%
    l_totalAngle = p_totalAngle
    ImageArrayRotationAnimationInfo__uset_totalAngle(this, l_totalAngle)
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationInfo__m_getTotalAngle_0%(this%)
    Return ImageArrayRotationAnimationInfo__uget_totalAngle(this)
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationInfo__m_setDx_1__pI%(this%, p_dx%)
    Local l_dx%
    l_dx = p_dx
    ImageArrayRotationAnimationInfo__uset_dx(this, l_dx)
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationInfo__m_getDx_0%(this%)
    Return ImageArrayRotationAnimationInfo__uget_dx(this)
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationInfo__m_setDy_1__pI%(this%, p_dy%)
    Local l_dy%
    l_dy = p_dy
    ImageArrayRotationAnimationInfo__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationInfo__m_getDy_0%(this%)
    Return ImageArrayRotationAnimationInfo__uget_dy(this)
    Return 0
    Return 0
End Function

