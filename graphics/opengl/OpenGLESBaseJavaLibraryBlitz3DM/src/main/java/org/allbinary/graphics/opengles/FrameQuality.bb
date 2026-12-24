; jpackage org.allbinary.graphics.opengles
; jclass FrameQuality extends Object
; jfield FrameQuality scene previous readyAt elapsed count late slowWindows averageMs latePercent
Global FrameQuality__sinit% = 0
Global FrameQuality__sv_LEGACY% = 0
Function FrameQuality__sget_LEGACY%()
    FrameQuality__clinit()
    Return FrameQuality__sv_LEGACY
    Return 0
End Function
Function FrameQuality__sset_LEGACY%(v%)
    FrameQuality__clinit()
    FrameQuality__sv_LEGACY = v
    Return v
    Return 0
End Function
Global FrameQuality__sv_LOW% = 0
Function FrameQuality__sget_LOW%()
    FrameQuality__clinit()
    Return FrameQuality__sv_LOW
    Return 0
End Function
Function FrameQuality__sset_LOW%(v%)
    FrameQuality__clinit()
    FrameQuality__sv_LOW = v
    Return v
    Return 0
End Function
Global FrameQuality__sv_MEDIUM% = 0
Function FrameQuality__sget_MEDIUM%()
    FrameQuality__clinit()
    Return FrameQuality__sv_MEDIUM
    Return 0
End Function
Function FrameQuality__sset_MEDIUM%(v%)
    FrameQuality__clinit()
    FrameQuality__sv_MEDIUM = v
    Return v
    Return 0
End Function
Global FrameQuality__sv_HIGH% = 0
Function FrameQuality__sget_HIGH%()
    FrameQuality__clinit()
    Return FrameQuality__sv_HIGH
    Return 0
End Function
Function FrameQuality__sset_HIGH%(v%)
    FrameQuality__clinit()
    FrameQuality__sv_HIGH = v
    Return v
    Return 0
End Function
Global FrameQuality__sv_ULTRA% = 0
Function FrameQuality__sget_ULTRA%()
    FrameQuality__clinit()
    Return FrameQuality__sv_ULTRA
    Return 0
End Function
Function FrameQuality__sset_ULTRA%(v%)
    FrameQuality__clinit()
    FrameQuality__sv_ULTRA = v
    Return v
    Return 0
End Function
Global FrameQuality__sv_NONE% = 0
Function FrameQuality__sget_NONE%()
    FrameQuality__clinit()
    Return FrameQuality__sv_NONE
    Return 0
End Function
Function FrameQuality__sset_NONE%(v%)
    FrameQuality__clinit()
    FrameQuality__sv_NONE = v
    Return v
    Return 0
End Function
Global FrameQuality__sv_DEMO% = 0
Function FrameQuality__sget_DEMO%()
    FrameQuality__clinit()
    Return FrameQuality__sv_DEMO
    Return 0
End Function
Function FrameQuality__sset_DEMO%(v%)
    FrameQuality__clinit()
    FrameQuality__sv_DEMO = v
    Return v
    Return 0
End Function
Global FrameQuality__sv_GAME_START% = 0
Function FrameQuality__sget_GAME_START%()
    FrameQuality__clinit()
    Return FrameQuality__sv_GAME_START
    Return 0
End Function
Function FrameQuality__sset_GAME_START%(v%)
    FrameQuality__clinit()
    FrameQuality__sv_GAME_START = v
    Return v
    Return 0
End Function
Global FrameQuality__sv_NAMES% = 0
Function FrameQuality__sget_NAMES%()
    FrameQuality__clinit()
    Return FrameQuality__sv_NAMES
    Return 0
End Function
Function FrameQuality__sset_NAMES%(v%)
    FrameQuality__clinit()
    FrameQuality__sv_NAMES = v
    Return v
    Return 0
End Function
Global FrameQuality__sv_WINDOW_MS% = 0
Function FrameQuality__sget_WINDOW_MS%()
    FrameQuality__clinit()
    Return FrameQuality__sv_WINDOW_MS
    Return 0
End Function
Function FrameQuality__sset_WINDOW_MS%(v%)
    FrameQuality__clinit()
    FrameQuality__sv_WINDOW_MS = v
    Return v
    Return 0
End Function
Global FrameQuality__sv_CLOCK_TOLERANCE_MS% = 0
Function FrameQuality__sget_CLOCK_TOLERANCE_MS%()
    FrameQuality__clinit()
    Return FrameQuality__sv_CLOCK_TOLERANCE_MS
    Return 0
End Function
Function FrameQuality__sset_CLOCK_TOLERANCE_MS%(v%)
    FrameQuality__clinit()
    FrameQuality__sv_CLOCK_TOLERANCE_MS = v
    Return v
    Return 0
End Function
Global FrameQuality__sv_LATE_LIMIT_PERCENT% = 0
Function FrameQuality__sget_LATE_LIMIT_PERCENT%()
    FrameQuality__clinit()
    Return FrameQuality__sv_LATE_LIMIT_PERCENT
    Return 0
End Function
Function FrameQuality__sset_LATE_LIMIT_PERCENT%(v%)
    FrameQuality__clinit()
    FrameQuality__sv_LATE_LIMIT_PERCENT = v
    Return v
    Return 0
End Function
Function FrameQuality__clinit%()
    Local jt_0%
    If (FrameQuality__sinit <> 0) Then
        Return 0
    EndIf
    FrameQuality__sinit = 1
    Object__clinit()
    FrameQuality__sv_LEGACY = 0
    FrameQuality__sv_LOW = 1
    FrameQuality__sv_MEDIUM = 2
    FrameQuality__sv_HIGH = 3
    FrameQuality__sv_ULTRA = 4
    FrameQuality__sv_NONE = 0
    FrameQuality__sv_DEMO = 1
    FrameQuality__sv_GAME_START = 2
    jt_0 = jr_newArray(5)
    jr_aput(jt_0, 0, jr_str(jls_0cc0a0507cf3d31e))
    jr_aput(jt_0, 1, jr_str(jls_28d0edd045e05cf5))
    jr_aput(jt_0, 2, jr_str(jls_87f8a6ab85c9ced3))
    jr_aput(jt_0, 3, jr_str(jls_655d20c1ca69519c))
    jr_aput(jt_0, 4, jr_str(jls_7057376a419b3334))
    FrameQuality__sv_NAMES = jt_0
    FrameQuality__sv_WINDOW_MS = 3000
    FrameQuality__sv_CLOCK_TOLERANCE_MS = 1
    FrameQuality__sv_LATE_LIMIT_PERCENT = 20
    Return 0
    Return 0
End Function
Function FrameQuality__initFields%(this%)
    Return 0
    Return 0
End Function
Function FrameQuality__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return FrameQuality__initFields(this)
    Return 0
End Function
Function FrameQuality__new_0%()
    Local this%
    FrameQuality__clinit()
    this = jnew(jcid_FrameQuality, jsize_FrameQuality)
    FrameQuality__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FrameQuality__m_averageMs_0%(this%)
    Return FrameQuality__uget_averageMs(this)
    Return 0
    Return 0
End Function
Function FrameQuality__m_latePercent_0%(this%)
    Return FrameQuality__uget_latePercent(this)
    Return 0
    Return 0
End Function
Function FrameQuality__s_name_1__pI%(p_level%)
    Local l_level%
    FrameQuality__clinit()
    l_level = p_level
    Return jr_aget(FrameQuality__sget_NAMES(), l_level)
    Return 0
    Return 0
End Function
Function FrameQuality__m_reset_0%(this%)
    FrameQuality__uset_scene(this, FrameQuality__sget_NONE())
    FrameQuality__uset_slowWindows(this, 0)
    Return 0
    Return 0
End Function
Function FrameQuality__m_sample_4__pLIII%(this%, p_now%, p_currentScene%, p_targetMs%, p_level%)
    Local l_now%, l_currentScene%, l_targetMs%, l_level%, l_delta%, jt_0%, jt_1%, jt_2%, l_slow%
    Local jt_3%
    l_now = p_now
    l_currentScene = p_currentScene
    l_targetMs = p_targetMs
    l_level = p_level
    l_delta = (l_now - FrameQuality__uget_previous(this))
    FrameQuality__uset_previous(this, l_now)
    jt_0 = (l_currentScene <> FrameQuality__sget_DEMO())
    If Not jt_0 Then
        jt_0 = (l_currentScene <> FrameQuality__uget_scene(this))
    EndIf
    If ((jt_0 Or (l_delta <= 0)) Or (l_delta > 500)) Then
        FrameQuality__uset_scene(this, l_currentScene)
        FrameQuality__uset_readyAt(this, (l_now + FrameQuality__sget_WINDOW_MS()))
        FrameQuality__uset_elapsed(this, 0)
        FrameQuality__uset_count(this, 0)
        FrameQuality__uset_late(this, 0)
        FrameQuality__uset_slowWindows(this, 0)
        Return ($FFFFFFFF)
    EndIf
    If (l_now < FrameQuality__uget_readyAt(this)) Then
        Return ($FFFFFFFF)
    EndIf
    FrameQuality__uset_elapsed(this, (FrameQuality__uget_elapsed(this) + l_delta))
    FrameQuality__uset_count(this, (FrameQuality__uget_count(this) + 1))
    If (l_delta > (l_targetMs + FrameQuality__sget_CLOCK_TOLERANCE_MS())) Then
        FrameQuality__uset_late(this, (FrameQuality__uget_late(this) + 1))
    EndIf
    If (FrameQuality__uget_elapsed(this) < FrameQuality__sget_WINDOW_MS()) Then
        Return ($FFFFFFFF)
    EndIf
    FrameQuality__uset_averageMs(this, (jldiv(((FrameQuality__uget_elapsed(this) + jidiv(FrameQuality__uget_count(this), 2))), FrameQuality__uget_count(this))))
    FrameQuality__uset_latePercent(this, jidiv((FrameQuality__uget_late(this) * 100), FrameQuality__uget_count(this)))
    jt_2 = (FrameQuality__uget_latePercent(this) >= FrameQuality__sget_LATE_LIMIT_PERCENT())
    If Not jt_2 Then
        jt_1 = (FrameQuality__uget_latePercent(this) >= 10)
        If jt_1 Then
            jt_1 = (FrameQuality__uget_averageMs(this) > (l_targetMs + FrameQuality__sget_CLOCK_TOLERANCE_MS()))
        EndIf
        jt_2 = (jt_1)
    EndIf
    l_slow = jt_2
    FrameQuality__uset_elapsed(this, 0)
    FrameQuality__uset_count(this, 0)
    FrameQuality__uset_late(this, 0)
    If (l_slow = 0) Then
        FrameQuality__uset_slowWindows(this, 0)
        Return l_level
    EndIf
    FrameQuality__uset_slowWindows(this, (FrameQuality__uget_slowWindows(this) + 1))
    jt_3 = (FrameQuality__uget_slowWindows(this) < 2)
    If jt_3 Then
        jt_3 = (FrameQuality__uget_averageMs(this) < jidiv((l_targetMs * 3), 2))
    EndIf
    If jt_3 Then
        Return ($FFFFFFFF)
    EndIf
    FrameQuality__uset_slowWindows(this, 0)
    FrameQuality__uset_readyAt(this, (l_now + 750))
    Return jr_lmax(FrameQuality__sget_LEGACY(), (l_level - 1))
    Return 0
    Return 0
End Function
; jstr jls_0cc0a0507cf3d31e "Legacy"
; jstr jls_28d0edd045e05cf5 "Low"
; jstr jls_655d20c1ca69519c "High"
; jstr jls_7057376a419b3334 "Ultra"
; jstr jls_87f8a6ab85c9ced3 "Medium"

