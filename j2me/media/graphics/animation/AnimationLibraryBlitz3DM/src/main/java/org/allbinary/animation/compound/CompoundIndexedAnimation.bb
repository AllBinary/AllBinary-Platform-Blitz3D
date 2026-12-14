; jpackage org.allbinary.animation.compound
; jclass CompoundIndexedAnimation extends IndexedAnimation implements CompoundAnimationInterface
; jfield CompoundIndexedAnimation circularIndexUtil animationInterfaceArray
Global CompoundIndexedAnimation__sinit% = 0
Function CompoundIndexedAnimation__clinit%()
    If (CompoundIndexedAnimation__sinit <> 0) Then
        Return 0
    EndIf
    CompoundIndexedAnimation__sinit = 1
    IndexedAnimation__clinit()
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimation__init_2%(this%, p_animationInterfaceArray%, p_animationBehavior%)
    Local l_animationInterfaceArray%, l_animationBehavior%
    l_animationInterfaceArray = p_animationInterfaceArray
    l_animationBehavior = p_animationBehavior
    IndexedAnimation__init_1(this, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompoundIndexedAnimation__initFields(this)
    CompoundIndexedAnimation__uset_animationInterfaceArray(this, l_animationInterfaceArray)
    CompoundIndexedAnimation__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(jr_alen(CompoundIndexedAnimation__uget_animationInterfaceArray(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimation__new_2%(p_animationInterfaceArray%, p_animationBehavior%)
    Local this%
    CompoundIndexedAnimation__clinit()
    this = jnew(jcid_CompoundIndexedAnimation, jsize_CompoundIndexedAnimation)
    CompoundIndexedAnimation__init_2(this, p_animationInterfaceArray, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CompoundIndexedAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%, l_indexedAnimation%
    l_index = p_index
    l_indexedAnimation = jr_aget(CompoundIndexedAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(CompoundIndexedAnimation__uget_circularIndexUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFrame_1__hI(l_indexedAnimation, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimation__m_getFrame_0%(this%)
    Local l_indexedAnimation%
    l_indexedAnimation = jr_aget(CompoundIndexedAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(CompoundIndexedAnimation__uget_circularIndexUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getFrame_0(l_indexedAnimation)
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimation__m_getSize_0%(this%)
    Local l_indexedAnimation%
    l_indexedAnimation = jr_aget(CompoundIndexedAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(CompoundIndexedAnimation__uget_circularIndexUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getSize_0(l_indexedAnimation)
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimation__m_previousFrame_0%(this%)
    Local l_indexedAnimation%
    l_indexedAnimation = jr_aget(CompoundIndexedAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(CompoundIndexedAnimation__uget_circularIndexUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_previousFrame_0(l_indexedAnimation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimation__m_setSequence_1__pA%(this%, p_sequence%)
    Local l_sequence%
    l_sequence = p_sequence
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimation__m_getSequence_0%(this%)
    Return PrimitiveIntUtil__s_getArrayInstance_0()
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimation__m_nextFrame_0%(this%)
    jm_nextFrame_0(jr_aget(CompoundIndexedAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(CompoundIndexedAnimation__uget_circularIndexUtil(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_paintXY_3__hOII__xGraphics_int_int(jr_aget(CompoundIndexedAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(CompoundIndexedAnimation__uget_circularIndexUtil(this))), l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimation__m_paintThreedXYZ_4__pOIII%(this%, p_graphics%, p_x%, p_y%, p_z%)
    Local l_graphics%, l_x%, l_y%, l_z%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    l_z = p_z
    jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int(jr_aget(CompoundIndexedAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(CompoundIndexedAnimation__uget_circularIndexUtil(this))), l_graphics, l_x, l_y, l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimation__m_getCurrentAnimation_0%(this%)
    Return jr_aget(CompoundIndexedAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(CompoundIndexedAnimation__uget_circularIndexUtil(this)))
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimation__m_nextAnimation_0%(this%)
    Local l_frame%
    l_frame = jm_getFrame_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_next_0(CompoundIndexedAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFrame_1__hI(this, l_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimation__m_previousAnimation_0%(this%)
    Local l_frame%
    l_frame = jm_getFrame_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_previous_0(CompoundIndexedAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFrame_1__hI(this, l_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimation__m_setAnimation_1__pI%(this%, p_index%)
    Local l_index%, l_frame%
    l_index = p_index
    l_frame = jm_getFrame_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setIndex_1__hI(CompoundIndexedAnimation__uget_circularIndexUtil(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFrame_1__hI(this, l_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimation__m_getAnimationInterfaceArray_0%(this%)
    Return CompoundIndexedAnimation__uget_animationInterfaceArray(this)
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimation__m_setAnimationInterfaceArray_1__pA%(this%, p_animationInterfaceArray%)
    Local l_animationInterfaceArray%
    l_animationInterfaceArray = p_animationInterfaceArray
    CompoundIndexedAnimation__uset_animationInterfaceArray(this, l_animationInterfaceArray)
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimation__m_set_1__pO%(this%, p_gl%)
    Local l_gl%, l_index%, jfirst_N70214%
    l_gl = p_gl
    l_index = jr_alen(CompoundIndexedAnimation__uget_animationInterfaceArray(this))
    jfirst_N70214 = 1
    Repeat
        jfirst_N70214 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_set_1__hO__xGL(jr_aget(CompoundIndexedAnimation__uget_animationInterfaceArray(this), l_index), l_gl)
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

