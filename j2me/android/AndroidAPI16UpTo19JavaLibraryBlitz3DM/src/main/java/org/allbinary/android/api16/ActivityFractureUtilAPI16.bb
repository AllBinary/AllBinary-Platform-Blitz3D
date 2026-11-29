; jpackage org.allbinary.android.api16
; jclass ActivityFractureUtilAPI16 extends ActivityFractureUtilAPI5
Global ActivityFractureUtilAPI16__sinit% = 0
Global ActivityFractureUtilAPI16__sv_instance16% = 0
Function ActivityFractureUtilAPI16__sget_instance16%()
    ActivityFractureUtilAPI16__clinit()
    Return ActivityFractureUtilAPI16__sv_instance16
    Return 0
End Function
Function ActivityFractureUtilAPI16__sset_instance16%(v%)
    ActivityFractureUtilAPI16__clinit()
    ActivityFractureUtilAPI16__sv_instance16 = v
    Return v
    Return 0
End Function
Function ActivityFractureUtilAPI16__clinit%()
    If (ActivityFractureUtilAPI16__sinit <> 0) Then
        Return 0
    EndIf
    ActivityFractureUtilAPI16__sinit = 1
    ActivityFractureUtilAPI5__clinit()
    ActivityFractureUtilAPI16__sv_instance16 = ActivityFractureUtilAPI16__new_0()
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI16__initFields%(this%)
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI16__init_0%(this%)
    ActivityFractureUtilAPI5__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ActivityFractureUtilAPI16__initFields(this)
    Return 0
End Function
Function ActivityFractureUtilAPI16__new_0%()
    Local this%
    ActivityFractureUtilAPI16__clinit()
    this = jnew(jcid_ActivityFractureUtilAPI16, jsize_ActivityFractureUtilAPI16)
    ActivityFractureUtilAPI16__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ActivityFractureUtilAPI16__s_getInstance_0%()
    ActivityFractureUtilAPI16__clinit()
    Return ActivityFractureUtilAPI16__sget_instance16()
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI16__m_setFullScreen_1__pO%(this%, p_activity%)
    Local l_activity%, l_decorView%, l_visibility%
    l_activity = p_activity
    l_decorView = jm_getDecorView_0(jm_getWindow_0(l_activity))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_visibility = ((View__sget_SYSTEM_UI_FLAG_HIDE_NAVIGATION() Or View__sget_SYSTEM_UI_FLAG_FULLSCREEN()))
    jm_setSystemUiVisibility_1__hI(l_decorView, l_visibility)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

