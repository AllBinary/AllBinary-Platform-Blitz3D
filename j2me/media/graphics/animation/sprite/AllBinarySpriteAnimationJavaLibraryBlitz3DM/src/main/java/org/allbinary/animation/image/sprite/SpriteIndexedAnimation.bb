; jpackage org.allbinary.animation.image.sprite
; jclass SpriteIndexedAnimation extends IndexedAnimation implements ColorCompositeInterface
; jfield SpriteIndexedAnimation sprite image basicColorArray
Global SpriteIndexedAnimation__sinit% = 0
Function SpriteIndexedAnimation__clinit%()
    If (SpriteIndexedAnimation__sinit <> 0) Then
        Return 0
    EndIf
    SpriteIndexedAnimation__sinit = 1
    IndexedAnimation__clinit()
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__init_4%(this%, p_sprite%, p_image%, p_basicColorArray%, p_animationBehavior%)
    Local l_sprite%, l_image%, l_basicColorArray%, l_animationBehavior%, jt_0%
    l_sprite = p_sprite
    l_image = p_image
    l_basicColorArray = p_basicColorArray
    l_animationBehavior = p_animationBehavior
    IndexedAnimation__init_1(this, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpriteIndexedAnimation__initFields(this)
    SpriteIndexedAnimation__uset_sprite(this, l_sprite)
    SpriteIndexedAnimation__uset_image(this, l_image)
    SpriteIndexedAnimation__uset_basicColorArray(this, l_basicColorArray)
    jt_0 = (jr_alen(SpriteIndexedAnimation__uget_basicColorArray(this)) <> 0)
    If jt_0 Then
        jt_0 = (jm_getSize_0(this) <> jr_alen(SpriteIndexedAnimation__uget_basicColorArray(this)))
    EndIf
    If jt_0 Then
        jthrow(Exception__new_1(jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_TOTAL_LABEL(CommonLabels__s_getInstance_0())), jm_getSize_0(this)), jr_str(jls_de0219f9333d57ea)), jr_alen(SpriteIndexedAnimation__uget_basicColorArray(this))))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__new_4%(p_sprite%, p_image%, p_basicColorArray%, p_animationBehavior%)
    Local this%
    SpriteIndexedAnimation__clinit()
    this = jnew(jcid_SpriteIndexedAnimation, jsize_SpriteIndexedAnimation)
    SpriteIndexedAnimation__init_4(this, p_sprite, p_image, p_basicColorArray, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpriteIndexedAnimation__m_getAnimationSize_0%(this%)
    Return jm_getSize_0(this)
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%, l_index%, jfirst_N73789%
    l_basicColor = p_basicColor
    l_index = 0
    jfirst_N73789 = 1
    Repeat
        If (Not jfirst_N73789) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73789 = 0
        If (Not (l_index < jr_alen(SpriteIndexedAnimation__uget_basicColorArray(this)))) Then
            Exit
        EndIf
        If (l_basicColor = jr_aget(SpriteIndexedAnimation__uget_basicColorArray(this), l_index)) Then
            jm_setFrame_1__hI(this, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__m_getBasicColorP_0%(this%)
    If (jr_alen(SpriteIndexedAnimation__uget_basicColorArray(this)) < jm_getFrame_0(this)) Then
        Return jr_aget(SpriteIndexedAnimation__uget_basicColorArray(this), jm_getFrame_0(this))
    Else
        Return jgetf_WHITE(BasicColorFactory__s_getInstance_0())
    EndIf
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__m_paintFrame_4__pOIII%(this%, p_graphics%, p_frame%, p_x%, p_y%)
    Local l_graphics%, l_frame%, l_x%, l_y%
    l_graphics = p_graphics
    l_frame = p_frame
    l_x = p_x
    l_y = p_y
    jm_setFrame_1__hI(this, l_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPosition_2__hII(SpriteIndexedAnimation__uget_sprite(this), l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(SpriteIndexedAnimation__uget_sprite(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_setPosition_2__hII(SpriteIndexedAnimation__uget_sprite(this), l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(SpriteIndexedAnimation__uget_sprite(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paint_1__hO__xGraphics(SpriteIndexedAnimation__uget_sprite(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__m_nextFrame_0%(this%)
    jm_nextFrame_0(SpriteIndexedAnimation__uget_sprite(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__m_previousFrame_0%(this%)
    jm_prevFrame_0(SpriteIndexedAnimation__uget_sprite(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__m_getSize_0%(this%)
    Return jm_getRawFrameCount_0(SpriteIndexedAnimation__uget_sprite(this))
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__m_setFrame_1__pI%(this%, p_frame%)
    Local l_frame%
    l_frame = p_frame
    jm_setFrame_1__hI(SpriteIndexedAnimation__uget_sprite(this), l_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__m_getFrame_0%(this%)
    Return jm_getFrame_0(SpriteIndexedAnimation__uget_sprite(this))
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__m_isLastFrame_0%(this%)
    If (jm_getFrame_0(SpriteIndexedAnimation__uget_sprite(this)) = (jm_getSize_0(this) - 1)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__m_getLastFrame_0%(this%)
    Return jm_getSize_0(this)
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__m_setSequence_1__pA%(this%, p_sequence%)
    Local l_sequence%
    l_sequence = p_sequence
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__m_getSequence_0%(this%)
    Return PrimitiveIntUtil__s_getArrayInstance_0()
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__m_close_0%(this%)
    Return 0
    Return 0
End Function
Function SpriteIndexedAnimation__m_finalize_0%(this%)
    Return 0
    Return 0
End Function
; jstr jls_de0219f9333d57ea "!="

