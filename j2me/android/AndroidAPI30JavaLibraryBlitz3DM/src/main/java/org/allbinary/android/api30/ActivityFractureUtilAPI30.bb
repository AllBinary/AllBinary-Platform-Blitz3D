; jpackage org.allbinary.android.api30
; jclass ActivityFractureUtilAPI30 extends ActivityFractureUtilAPI5
Global ActivityFractureUtilAPI30__sinit% = 0
Global ActivityFractureUtilAPI30__sv_instance30% = 0
Function ActivityFractureUtilAPI30__sget_instance30%()
    ActivityFractureUtilAPI30__clinit()
    Return ActivityFractureUtilAPI30__sv_instance30
    Return 0
End Function
Function ActivityFractureUtilAPI30__sset_instance30%(v%)
    ActivityFractureUtilAPI30__clinit()
    ActivityFractureUtilAPI30__sv_instance30 = v
    Return v
    Return 0
End Function
Function ActivityFractureUtilAPI30__clinit%()
    If (ActivityFractureUtilAPI30__sinit <> 0) Then
        Return 0
    EndIf
    ActivityFractureUtilAPI30__sinit = 1
    ActivityFractureUtilAPI5__clinit()
    ActivityFractureUtilAPI30__sv_instance30 = ActivityFractureUtilAPI30__new_0()
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI30__initFields%(this%)
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI30__init_0%(this%)
    ActivityFractureUtilAPI5__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ActivityFractureUtilAPI30__initFields(this)
    Return 0
End Function
Function ActivityFractureUtilAPI30__new_0%()
    Local this%
    ActivityFractureUtilAPI30__clinit()
    this = jnew(jcid_ActivityFractureUtilAPI30, jsize_ActivityFractureUtilAPI30)
    ActivityFractureUtilAPI30__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ActivityFractureUtilAPI30__s_getInstance_0%()
    ActivityFractureUtilAPI30__clinit()
    Return ActivityFractureUtilAPI30__sget_instance30()
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI30__m_setFullScreen_1__pO%(this%, p_activity%)
    Local l_activity%, l_window%, l_windowInsetsController%
    l_activity = p_activity
    l_window = jm_getWindow_0(l_activity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_windowInsetsController = WindowCompat__s_getInsetsController_2__hOU(l_window, jm_getDecorView_0(l_window))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_hide_1__hU(l_windowInsetsController, jm_systemBars_0(WindowInsetsCompat__sget_Type()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSystemBarsBehavior_1__hU(l_windowInsetsController, WindowInsetsControllerCompat__sget_BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

