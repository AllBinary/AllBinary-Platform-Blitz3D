; jpackage org.allbinary.game.displayable.canvas
; jclass PreGameLockablePaintable extends LockablePaintable
; jfield PreGameLockablePaintable halfWidth paintableForm
Global PreGameLockablePaintable__sinit% = 0
Function PreGameLockablePaintable__clinit%()
    If (PreGameLockablePaintable__sinit <> 0) Then
        Return 0
    EndIf
    PreGameLockablePaintable__sinit = 1
    LockablePaintable__clinit()
    Return 0
    Return 0
End Function
Function PreGameLockablePaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function PreGameLockablePaintable__init_2%(this%, p_paintableForm%, p_lockedIndex%)
    Local l_paintableForm%, l_lockedIndex%
    l_paintableForm = p_paintableForm
    l_lockedIndex = p_lockedIndex
    LockablePaintable__init_1(this, l_lockedIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreGameLockablePaintable__initFields(this)
    PreGameLockablePaintable__uset_paintableForm(this, l_paintableForm)
    PreGameLockablePaintable__uset_halfWidth(this, jidiv(jm_getWidth_0(jm_getWithKey_1__hS(GameFeatureImageCacheFactory__s_getInstance_0(), jgetf_LOCKED_DEMO_GAME_FEATURE_RESOURCE(LockedResources__s_getInstance_0()))), 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PreGameLockablePaintable__new_2%(p_paintableForm%, p_lockedIndex%)
    Local this%
    PreGameLockablePaintable__clinit()
    this = jnew(jcid_PreGameLockablePaintable, jsize_PreGameLockablePaintable)
    PreGameLockablePaintable__init_2(this, p_paintableForm, p_lockedIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PreGameLockablePaintable__m_paint_4__pOIII%(this%, p_graphics%, p_currentIndex%, p_x%, p_y%)
    Local l_graphics%, l_currentIndex%, l_x%, l_y%, jt_0%
    l_graphics = p_graphics
    l_currentIndex = p_currentIndex
    l_x = p_x
    l_y = p_y
    jt_0 = (jm_isLocked_0(LockedUtil__s_getInstance_0()) <> 0)
    If jt_0 Then
        jt_0 = (jm_getSelectedIndex_0(jm_getPaintableForm_0(this)) >= jm_getLockedIndex_0(this))
    EndIf
    If jt_0 Then
        jm_paintXY_3__hOII__xGraphics_int_int(jm_getAnimation_0(this), l_graphics, (jm_getDx_0(jm_getPaintableForm_0(this)) - PreGameLockablePaintable__uget_halfWidth(this)), (jm_getDy_0(jm_getPaintableForm_0(this)) + 34))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function PreGameLockablePaintable__m_getPaintableForm_0%(this%)
    Return PreGameLockablePaintable__uget_paintableForm(this)
    Return 0
    Return 0
End Function

