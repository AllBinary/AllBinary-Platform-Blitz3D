; jpackage org.allbinary.animation.caption
; jclass CaptionAnimation extends Animation
; jfield CaptionAnimation animationInterface overlayAnimationInterface captionDx captionDy dx dy
Global CaptionAnimation__sinit% = 0
Function CaptionAnimation__clinit%()
    If (CaptionAnimation__sinit <> 0) Then
        Return 0
    EndIf
    CaptionAnimation__sinit = 1
    Animation__clinit()
    Return 0
    Return 0
End Function
Function CaptionAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function CaptionAnimation__init_6%(this%, p_animationInterface%, p_overlayAnimationInterface%, p_captionDx%, p_captionDy%, p_dx%, p_dy%)
    Local l_animationInterface%, l_overlayAnimationInterface%, l_captionDx%, l_captionDy%, l_dx%
    Local l_dy%
    l_animationInterface = p_animationInterface
    l_overlayAnimationInterface = p_overlayAnimationInterface
    l_captionDx = p_captionDx
    l_captionDy = p_captionDy
    l_dx = p_dx
    l_dy = p_dy
    Animation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CaptionAnimation__initFields(this)
    CaptionAnimation__uset_animationInterface(this, l_animationInterface)
    CaptionAnimation__uset_overlayAnimationInterface(this, l_overlayAnimationInterface)
    CaptionAnimation__uset_captionDx(this, l_captionDx)
    CaptionAnimation__uset_captionDy(this, l_captionDy)
    CaptionAnimation__uset_dx(this, l_dx)
    CaptionAnimation__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function CaptionAnimation__new_6%(p_animationInterface%, p_overlayAnimationInterface%, p_captionDx%, p_captionDy%, p_dx%, p_dy%)
    Local this%
    CaptionAnimation__clinit()
    this = jnew(jcid_CaptionAnimation, jsize_CaptionAnimation)
    CaptionAnimation__init_6(this, p_animationInterface, p_overlayAnimationInterface, p_captionDx, p_captionDy, p_dx, p_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CaptionAnimation__m_nextFrame_0%(this%)
    Return 0
    Return 0
End Function
Function CaptionAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_paintXY_3__hOII__xGraphics_int_int(CaptionAnimation__uget_animationInterface(this), l_graphics, (l_x + CaptionAnimation__uget_captionDx(this)), (l_y + CaptionAnimation__uget_captionDy(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintXY_3__hOII__xGraphics_int_int(CaptionAnimation__uget_overlayAnimationInterface(this), l_graphics, ((l_x + CaptionAnimation__uget_captionDx(this)) + CaptionAnimation__uget_dx(this)), ((l_y + CaptionAnimation__uget_captionDy(this)) + CaptionAnimation__uget_dy(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CaptionAnimation__m_paintThreedXYZ_4__pOIII%(this%, p_graphics%, p_x%, p_y%, p_z%)
    Local l_graphics%, l_x%, l_y%, l_z%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    l_z = p_z
    jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int(CaptionAnimation__uget_animationInterface(this), l_graphics, (l_x + CaptionAnimation__uget_captionDx(this)), (l_y + CaptionAnimation__uget_captionDy(this)), l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int(CaptionAnimation__uget_overlayAnimationInterface(this), l_graphics, ((l_x + CaptionAnimation__uget_captionDx(this)) + CaptionAnimation__uget_dx(this)), ((l_y + CaptionAnimation__uget_captionDy(this)) + CaptionAnimation__uget_dy(this)), l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

