; jpackage org.allbinary.graphics.paint
; jclass AnimationCompositePaintable extends InitUpdatePaintable
; jfield AnimationCompositePaintable animationInterface
Global AnimationCompositePaintable__sinit% = 0
Function AnimationCompositePaintable__clinit%()
    If (AnimationCompositePaintable__sinit <> 0) Then
        Return 0
    EndIf
    AnimationCompositePaintable__sinit = 1
    InitUpdatePaintable__clinit()
    Return 0
    Return 0
End Function
Function AnimationCompositePaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function AnimationCompositePaintable__init_1%(this%, p_animationInterface%)
    Local l_animationInterface%
    l_animationInterface = p_animationInterface
    InitUpdatePaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnimationCompositePaintable__initFields(this)
    AnimationCompositePaintable__uset_animationInterface(this, l_animationInterface)
    Return 0
    Return 0
End Function
Function AnimationCompositePaintable__new_1%(p_animationInterface%)
    Local this%
    AnimationCompositePaintable__clinit()
    this = jnew(jcid_AnimationCompositePaintable, jsize_AnimationCompositePaintable)
    AnimationCompositePaintable__init_1(this, p_animationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AnimationCompositePaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paintXY_3__hOII__xGraphics_int_int(AnimationCompositePaintable__uget_animationInterface(this), l_graphics, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AnimationCompositePaintable__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int(AnimationCompositePaintable__uget_animationInterface(this), l_graphics, 0, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

