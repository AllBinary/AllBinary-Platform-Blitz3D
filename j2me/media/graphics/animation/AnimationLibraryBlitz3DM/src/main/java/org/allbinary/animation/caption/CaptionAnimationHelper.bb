; jpackage org.allbinary.animation.caption
; jclass CaptionAnimationHelper extends CaptionAnimationHelperBase
; jfield CaptionAnimationHelper timeHelper textAnimation captionAnimation animation
Global CaptionAnimationHelper__sinit% = 0
Function CaptionAnimationHelper__clinit%()
    If (CaptionAnimationHelper__sinit <> 0) Then
        Return 0
    EndIf
    CaptionAnimationHelper__sinit = 1
    CaptionAnimationHelperBase__clinit()
    Return 0
    Return 0
End Function
Function CaptionAnimationHelper__initFields%(this%)
    CaptionAnimationHelper__uset_timeHelper(this, TimeDelayHelper__new_1(620))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CaptionAnimationHelper__uset_textAnimation(this, TextAnimation__new_2(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), AnimationBehavior__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CaptionAnimationHelper__uset_animation(this, jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CaptionAnimationHelper__init_5%(this%, p_captionAnimation%, p_captionDx%, p_captionDy%, p_dx%, p_dy%)
    Local l_captionAnimation%, l_captionDx%, l_captionDy%, l_dx%, l_dy%
    l_captionAnimation = p_captionAnimation
    l_captionDx = p_captionDx
    l_captionDy = p_captionDy
    l_dx = p_dx
    l_dy = p_dy
    CaptionAnimationHelperBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CaptionAnimationHelper__initFields(this)
    CaptionAnimationHelper__uset_captionAnimation(this, CaptionAnimation__new_6(l_captionAnimation, CaptionAnimationHelper__uget_textAnimation(this), l_captionDx, l_captionDy, l_dx, l_dy))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CaptionAnimationHelper__new_5%(p_captionAnimation%, p_captionDx%, p_captionDy%, p_dx%, p_dy%)
    Local this%
    CaptionAnimationHelper__clinit()
    this = jnew(jcid_CaptionAnimationHelper, jsize_CaptionAnimationHelper)
    CaptionAnimationHelper__init_5(this, p_captionAnimation, p_captionDx, p_captionDy, p_dx, p_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CaptionAnimationHelper__m_isShowing_0%(this%)
    If (CaptionAnimationHelper__uget_animation(this) = CaptionAnimationHelper__uget_captionAnimation(this)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CaptionAnimationHelper__m_tick_0%(this%)
    If (jm_isTime_1__hL(CaptionAnimationHelper__uget_timeHelper(this), jgetf_startTime(GameTickTimeDelayHelperFactory__s_getInstance_0())) <> 0) Then
        CaptionAnimationHelper__uset_animation(this, jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CaptionAnimationHelper__m_update_2__pSO%(this%, p_message%, p_basicColor%)
    Local l_message%, l_basicColor%
    l_message = p_message
    l_basicColor = p_basicColor
    jm_setBasicColorP_1__hO__xBasicColor(CaptionAnimationHelper__uget_textAnimation(this), l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(CaptionAnimationHelper__uget_textAnimation(this), l_message)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CaptionAnimationHelper__uset_animation(this, CaptionAnimationHelper__uget_captionAnimation(this))
    jm_setStartTimeTNT_0(CaptionAnimationHelper__uget_timeHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CaptionAnimationHelper__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_paintXY_3__hOII__xGraphics_int_int(CaptionAnimationHelper__uget_animation(this), l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

