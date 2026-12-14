; jpackage org.allbinary.graphics.form
; jclass LockablePaintable extends ItemPaintable
; jfield LockablePaintable animation lockedIndex
Global LockablePaintable__sinit% = 0
Function LockablePaintable__clinit%()
    If (LockablePaintable__sinit <> 0) Then
        Return 0
    EndIf
    LockablePaintable__sinit = 1
    ItemPaintable__clinit()
    Return 0
    Return 0
End Function
Function LockablePaintable__initFields%(this%)
    LockablePaintable__uset_animation(this, jm_getInstance_1__hI(jm_get_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_LOCKED_DEMO_GAME_FEATURE_RESOURCE(LockedResources__s_getInstance_0())), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LockablePaintable__init_1%(this%, p_lockedIndex%)
    Local l_lockedIndex%
    l_lockedIndex = p_lockedIndex
    ItemPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LockablePaintable__initFields(this)
    LockablePaintable__uset_lockedIndex(this, l_lockedIndex)
    Return 0
    Return 0
End Function
Function LockablePaintable__new_1%(p_lockedIndex%)
    Local this%
    LockablePaintable__clinit()
    this = jnew(jcid_LockablePaintable, jsize_LockablePaintable)
    LockablePaintable__init_1(this, p_lockedIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LockablePaintable__m_paint_4__pOIII%(this%, p_graphics%, p_currentIndex%, p_x%, p_y%)
    Local l_graphics%, l_currentIndex%, l_x%, l_y%, jt_0%
    l_graphics = p_graphics
    l_currentIndex = p_currentIndex
    l_x = p_x
    l_y = p_y
    jt_0 = (jm_isLocked_0(LockedUtil__s_getInstance_0()) <> 0)
    If jt_0 Then
        jt_0 = (l_currentIndex >= jm_getLockedIndex_0(this))
    EndIf
    If jt_0 Then
        jm_paintXY_3__hOII__xGraphics_int_int(jm_getAnimation_0(this), l_graphics, l_x, l_y)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function LockablePaintable__m_getLockedIndex_0%(this%)
    Return LockablePaintable__uget_lockedIndex(this)
    Return 0
    Return 0
End Function
Function LockablePaintable__m_getAnimation_0%(this%)
    Return LockablePaintable__uget_animation(this)
    Return 0
    Return 0
End Function

