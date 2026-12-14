; jpackage org.allbinary.animation.compound
; jclass SimultaneousCompoundIndexedAnimation extends IndexedAnimation
; jfield SimultaneousCompoundIndexedAnimation animationInterfaceArray
Global SimultaneousCompoundIndexedAnimation__sinit% = 0
Function SimultaneousCompoundIndexedAnimation__clinit%()
    If (SimultaneousCompoundIndexedAnimation__sinit <> 0) Then
        Return 0
    EndIf
    SimultaneousCompoundIndexedAnimation__sinit = 1
    IndexedAnimation__clinit()
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimation__init_2%(this%, p_animationInterfaceArray%, p_animationBehavior%)
    Local l_animationInterfaceArray%, l_animationBehavior%
    l_animationInterfaceArray = p_animationInterfaceArray
    l_animationBehavior = p_animationBehavior
    IndexedAnimation__init_1(this, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimultaneousCompoundIndexedAnimation__initFields(this)
    SimultaneousCompoundIndexedAnimation__uset_animationInterfaceArray(this, l_animationInterfaceArray)
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimation__new_2%(p_animationInterfaceArray%, p_animationBehavior%)
    Local this%
    SimultaneousCompoundIndexedAnimation__clinit()
    this = jnew(jcid_SimultaneousCompoundIndexedAnimation, jsize_SimultaneousCompoundIndexedAnimation)
    SimultaneousCompoundIndexedAnimation__init_2(this, p_animationInterfaceArray, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimation__m_setFrame_1__pI%(this%, p_frameIndex%)
    Local l_frameIndex%, l_indexedAnimation%, l_index%, jfirst_N68138%
    l_frameIndex = p_frameIndex
    l_indexedAnimation = 0
    l_index = jr_alen(SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray(this))
    jfirst_N68138 = 1
    Repeat
        jfirst_N68138 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_indexedAnimation = jr_aget(SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setFrame_1__hI(l_indexedAnimation, l_frameIndex)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimation__m_getFrame_0%(this%)
    Local l_indexedAnimation%
    l_indexedAnimation = jr_aget(SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getFrame_0(l_indexedAnimation)
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimation__m_getSize_0%(this%)
    Local l_indexedAnimation%
    l_indexedAnimation = jr_aget(SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getSize_0(l_indexedAnimation)
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimation__m_previousFrame_0%(this%)
    Local l_indexedAnimation%, l_index%, jfirst_N68625%
    l_indexedAnimation = 0
    l_index = jr_alen(SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray(this))
    jfirst_N68625 = 1
    Repeat
        jfirst_N68625 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_indexedAnimation = jr_aget(SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_previousFrame_0(l_indexedAnimation)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimation__m_setSequence_1__pA%(this%, p_sequence%)
    Local l_sequence%
    l_sequence = p_sequence
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimation__m_getSequence_0%(this%)
    Return PrimitiveIntUtil__s_getArrayInstance_0()
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimation__m_nextFrame_0%(this%)
    Local l_index%, jfirst_N68929%
    l_index = jr_alen(SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray(this))
    jfirst_N68929 = 1
    Repeat
        jfirst_N68929 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_nextFrame_0(jr_aget(SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray(this), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%, l_size%, l_index%, jfirst_N69127%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    l_size = jr_alen(SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray(this))
    l_index = 0
    jfirst_N69127 = 1
    Repeat
        If (Not jfirst_N69127) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69127 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_paintXY_3__hOII__xGraphics_int_int(jr_aget(SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray(this), l_index), l_graphics, l_x, l_y)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimation__m_paintThreedXYZ_4__pOIII%(this%, p_graphics%, p_x%, p_y%, p_z%)
    Local l_graphics%, l_x%, l_y%, l_z%, l_size%, l_index%, jfirst_N69408%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    l_z = p_z
    l_size = jr_alen(SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray(this))
    l_index = 0
    jfirst_N69408 = 1
    Repeat
        If (Not jfirst_N69408) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69408 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int(jr_aget(SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray(this), l_index), l_graphics, l_x, l_y, l_z)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimation__m_getAnimationInterfaceArray_0%(this%)
    Return SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray(this)
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimation__m_setAnimationInterfaceArray_1__pA%(this%, p_animationInterfaceArray%)
    Local l_animationInterfaceArray%
    l_animationInterfaceArray = p_animationInterfaceArray
    SimultaneousCompoundIndexedAnimation__uset_animationInterfaceArray(this, l_animationInterfaceArray)
    Return 0
    Return 0
End Function

