; jpackage org.allbinary.animation.caption
; jclass CaptionIndexedAnimation extends IndexedAnimation
; jfield CaptionIndexedAnimation animationInterface movieIndexedAnimationInterface captionDx captionDy dx dy time END_EVENT timeDelayHelper player
Global CaptionIndexedAnimation__sinit% = 0
Function CaptionIndexedAnimation__clinit%()
    If (CaptionIndexedAnimation__sinit <> 0) Then
        Return 0
    EndIf
    CaptionIndexedAnimation__sinit = 1
    IndexedAnimation__clinit()
    Return 0
    Return 0
End Function
Function CaptionIndexedAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function CaptionIndexedAnimation__init_9%(this%, p_animationInterface%, p_movieIndexedAnimationInterface%, p_player%, p_captionDx%, p_captionDy%, p_dx%, p_dy%, p_time%, p_animationBehavior%)
    Local l_animationInterface%, l_movieIndexedAnimationInterface%, l_player%, l_captionDx%
    Local l_captionDy%, l_dx%, l_dy%, l_time%, l_animationBehavior%, l_timePerFrame%
    l_animationInterface = p_animationInterface
    l_movieIndexedAnimationInterface = p_movieIndexedAnimationInterface
    l_player = p_player
    l_captionDx = p_captionDx
    l_captionDy = p_captionDy
    l_dx = p_dx
    l_dy = p_dy
    l_time = p_time
    l_animationBehavior = p_animationBehavior
    IndexedAnimation__init_1(this, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CaptionIndexedAnimation__initFields(this)
    CaptionIndexedAnimation__uset_animationInterface(this, l_animationInterface)
    CaptionIndexedAnimation__uset_movieIndexedAnimationInterface(this, l_movieIndexedAnimationInterface)
    CaptionIndexedAnimation__uset_captionDx(this, l_captionDx)
    CaptionIndexedAnimation__uset_captionDy(this, l_captionDy)
    CaptionIndexedAnimation__uset_dx(this, l_dx)
    CaptionIndexedAnimation__uset_dy(this, l_dy)
    CaptionIndexedAnimation__uset_time(this, l_time)
    CaptionIndexedAnimation__uset_END_EVENT(this, AllBinaryEventObject__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_timePerFrame = jidiv(CaptionIndexedAnimation__uget_time(this), jm_getSize_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CaptionIndexedAnimation__uset_timeDelayHelper(this, TimeDelayHelper__new_1(l_timePerFrame))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CaptionIndexedAnimation__uset_player(this, l_player)
    jm_start_0(CaptionIndexedAnimation__uget_player(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CaptionIndexedAnimation__new_9%(p_animationInterface%, p_movieIndexedAnimationInterface%, p_player%, p_captionDx%, p_captionDy%, p_dx%, p_dy%, p_time%, p_animationBehavior%)
    Local this%
    CaptionIndexedAnimation__clinit()
    this = jnew(jcid_CaptionIndexedAnimation, jsize_CaptionIndexedAnimation)
    CaptionIndexedAnimation__init_9(this, p_animationInterface, p_movieIndexedAnimationInterface, p_player, p_captionDx, p_captionDy, p_dx, p_dy, p_time, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CaptionIndexedAnimation__m_nextFrame_0%(this%)
    If (jm_isTime_1__hL(CaptionIndexedAnimation__uget_timeDelayHelper(this), jgetf_startTime(GameTickTimeDelayHelperFactory__s_getInstance_0())) <> 0) Then
        jm_nextFrame_0(CaptionIndexedAnimation__uget_movieIndexedAnimationInterface(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isLastFrame_0(this) <> 0) Then
        jm_fireEvent_1__hO(AnimationEventHandler__s_getInstance_0(), CaptionIndexedAnimation__uget_END_EVENT(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CaptionIndexedAnimation__m_isLastFrame_0%(this%)
    If (jm_getFrame_0(CaptionIndexedAnimation__uget_movieIndexedAnimationInterface(this)) = (jm_getSize_0(this) - 1)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CaptionIndexedAnimation__m_previousFrame_0%(this%)
    jm_previousFrame_0(CaptionIndexedAnimation__uget_movieIndexedAnimationInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CaptionIndexedAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jm_setFrame_1__hI(CaptionIndexedAnimation__uget_movieIndexedAnimationInterface(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CaptionIndexedAnimation__m_getFrame_0%(this%)
    Return jm_getFrame_0(CaptionIndexedAnimation__uget_movieIndexedAnimationInterface(this))
    Return 0
    Return 0
End Function
Function CaptionIndexedAnimation__m_getSize_0%(this%)
    Return jm_getSize_0(CaptionIndexedAnimation__uget_movieIndexedAnimationInterface(this))
    Return 0
    Return 0
End Function
Function CaptionIndexedAnimation__m_setSequence_1__pA%(this%, p_sequence%)
    Local l_sequence%
    l_sequence = p_sequence
    Return 0
    Return 0
End Function
Function CaptionIndexedAnimation__m_getSequence_0%(this%)
    Return PrimitiveIntUtil__s_getArrayInstance_0()
    Return 0
    Return 0
End Function
Function CaptionIndexedAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_paintXY_3__hOII__xGraphics_int_int(CaptionIndexedAnimation__uget_animationInterface(this), l_graphics, (l_x + CaptionIndexedAnimation__uget_captionDx(this)), (l_y + CaptionIndexedAnimation__uget_captionDy(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintXY_3__hOII__xGraphics_int_int(CaptionIndexedAnimation__uget_movieIndexedAnimationInterface(this), l_graphics, ((l_x + CaptionIndexedAnimation__uget_captionDx(this)) + CaptionIndexedAnimation__uget_dx(this)), ((l_y + CaptionIndexedAnimation__uget_captionDy(this)) + CaptionIndexedAnimation__uget_dy(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CaptionIndexedAnimation__m_paintThreedXYZ_4__pOIII%(this%, p_graphics%, p_x%, p_y%, p_z%)
    Local l_graphics%, l_x%, l_y%, l_z%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    l_z = p_z
    jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int(CaptionIndexedAnimation__uget_animationInterface(this), l_graphics, (l_x + CaptionIndexedAnimation__uget_captionDx(this)), (l_y + CaptionIndexedAnimation__uget_captionDy(this)), l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int(CaptionIndexedAnimation__uget_movieIndexedAnimationInterface(this), l_graphics, ((l_x + CaptionIndexedAnimation__uget_captionDx(this)) + CaptionIndexedAnimation__uget_dx(this)), ((l_y + CaptionIndexedAnimation__uget_captionDy(this)) + CaptionIndexedAnimation__uget_dy(this)), l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

