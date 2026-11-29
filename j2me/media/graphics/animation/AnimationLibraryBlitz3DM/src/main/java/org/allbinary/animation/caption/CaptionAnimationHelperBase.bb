; jpackage org.allbinary.animation.caption
; jclass CaptionAnimationHelperBase extends Animation
Global CaptionAnimationHelperBase__sinit% = 0
Global CaptionAnimationHelperBase__sv_INSTANCE% = 0
Function CaptionAnimationHelperBase__sget_INSTANCE%()
    CaptionAnimationHelperBase__clinit()
    Return CaptionAnimationHelperBase__sv_INSTANCE
    Return 0
End Function
Function CaptionAnimationHelperBase__sset_INSTANCE%(v%)
    CaptionAnimationHelperBase__clinit()
    CaptionAnimationHelperBase__sv_INSTANCE = v
    Return v
    Return 0
End Function
Function CaptionAnimationHelperBase__clinit%()
    If (CaptionAnimationHelperBase__sinit <> 0) Then
        Return 0
    EndIf
    CaptionAnimationHelperBase__sinit = 1
    Animation__clinit()
    CaptionAnimationHelperBase__sv_INSTANCE = CaptionAnimationHelperBase__new_0()
    Return 0
    Return 0
End Function
Function CaptionAnimationHelperBase__initFields%(this%)
    Return 0
    Return 0
End Function
Function CaptionAnimationHelperBase__init_0%(this%)
    Animation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CaptionAnimationHelperBase__initFields(this)
    Return 0
End Function
Function CaptionAnimationHelperBase__new_0%()
    Local this%
    CaptionAnimationHelperBase__clinit()
    this = jnew(jcid_CaptionAnimationHelperBase, jsize_CaptionAnimationHelperBase)
    CaptionAnimationHelperBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CaptionAnimationHelperBase__m_isShowing_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function CaptionAnimationHelperBase__m_tick_0%(this%)
    Return 0
    Return 0
End Function
Function CaptionAnimationHelperBase__m_update_2__pSO%(this%, p_message%, p_basicColor%)
    Local l_message%, l_basicColor%
    l_message = p_message
    l_basicColor = p_basicColor
    Return 0
    Return 0
End Function
Function CaptionAnimationHelperBase__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function

