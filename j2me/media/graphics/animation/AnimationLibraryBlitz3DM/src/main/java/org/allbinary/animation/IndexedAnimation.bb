; jpackage org.allbinary.animation
; jclass IndexedAnimation extends Animation implements IndexedAnimationInterface
; jfield IndexedAnimation logUtil commonStrings animationBehaviorP
Global IndexedAnimation__sinit% = 0
Function IndexedAnimation__clinit%()
    If (IndexedAnimation__sinit <> 0) Then
        Return 0
    EndIf
    IndexedAnimation__sinit = 1
    Animation__clinit()
    Return 0
    Return 0
End Function
Function IndexedAnimation__initFields%(this%)
    IndexedAnimation__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    IndexedAnimation__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IndexedAnimation__init_1%(this%, p_animationBehavior%)
    Local l_animationBehavior%
    l_animationBehavior = p_animationBehavior
    Animation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    IndexedAnimation__initFields(this)
    IndexedAnimation__uset_animationBehaviorP(this, l_animationBehavior)
    Return 0
    Return 0
End Function
Function IndexedAnimation__new_1%(p_animationBehavior%)
    Local this%
    IndexedAnimation__clinit()
    this = jnew(jcid_IndexedAnimation, jsize_IndexedAnimation)
    IndexedAnimation__init_1(this, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function IndexedAnimation__m_getAnimationBehavior_0%(this%)
    Return IndexedAnimation__uget_animationBehaviorP(this)
    Return 0
    Return 0
End Function
Function IndexedAnimation__m_reset_0%(this%)
    jm_reset_0(IndexedAnimation__uget_animationBehaviorP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFrame_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IndexedAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return 0
    Return 0
End Function
Function IndexedAnimation__m_getFrame_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function IndexedAnimation__m_getAnimationSize_0%(this%)
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(IndexedAnimation__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IndexedAnimation__m_getSize_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function IndexedAnimation__m_previousFrame_0%(this%)
    Return 0
    Return 0
End Function
Function IndexedAnimation__m_isLastFrame_0%(this%)
    If (jm_getFrame_0(this) = (jm_getSize_0(this) - 1)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IndexedAnimation__m_setSequence_1__pA%(this%, p_sequence%)
    Local l_sequence%
    l_sequence = p_sequence
    Return 0
    Return 0
End Function
Function IndexedAnimation__m_getSequence_0%(this%)
    Return PrimitiveIntUtil__s_getArrayInstance_0()
    Return 0
    Return 0
End Function
Function IndexedAnimation__m_setState_1__pO%(this%, p_indexedAnimation%)
    Local l_indexedAnimation%
    l_indexedAnimation = p_indexedAnimation
    jm_setFrame_1__hI(this, jm_getFrame_0(l_indexedAnimation))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setDx_1__hI(this, jm_getDx_0(l_indexedAnimation))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setDy_1__hI(this, jm_getDy_0(l_indexedAnimation))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IndexedAnimation__m_getWidth_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function IndexedAnimation__m_getHeight_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

