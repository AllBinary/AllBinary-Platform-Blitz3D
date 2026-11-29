; jpackage org.allbinary.android.api19
; jclass ActivityFractureUtilAPI19 extends ActivityFractureUtilAPI5
Global ActivityFractureUtilAPI19__sinit% = 0
Global ActivityFractureUtilAPI19__sv_instance19% = 0
Function ActivityFractureUtilAPI19__sget_instance19%()
    ActivityFractureUtilAPI19__clinit()
    Return ActivityFractureUtilAPI19__sv_instance19
    Return 0
End Function
Function ActivityFractureUtilAPI19__sset_instance19%(v%)
    ActivityFractureUtilAPI19__clinit()
    ActivityFractureUtilAPI19__sv_instance19 = v
    Return v
    Return 0
End Function
Function ActivityFractureUtilAPI19__clinit%()
    If (ActivityFractureUtilAPI19__sinit <> 0) Then
        Return 0
    EndIf
    ActivityFractureUtilAPI19__sinit = 1
    ActivityFractureUtilAPI5__clinit()
    ActivityFractureUtilAPI19__sv_instance19 = ActivityFractureUtilAPI19__new_0()
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI19__initFields%(this%)
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI19__init_0%(this%)
    ActivityFractureUtilAPI5__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ActivityFractureUtilAPI19__initFields(this)
    Return 0
End Function
Function ActivityFractureUtilAPI19__new_0%()
    Local this%
    ActivityFractureUtilAPI19__clinit()
    this = jnew(jcid_ActivityFractureUtilAPI19, jsize_ActivityFractureUtilAPI19)
    ActivityFractureUtilAPI19__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ActivityFractureUtilAPI19__s_getInstance_0%()
    ActivityFractureUtilAPI19__clinit()
    Return ActivityFractureUtilAPI19__sget_instance19()
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI19__m_setFullScreen_1__pO%(this%, p_activity%)
    Local l_activity%, l_decorView%, l_visibility%
    l_activity = p_activity
    l_decorView = jm_getDecorView_0(jm_getWindow_0(l_activity))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_visibility = ((((View__sget_SYSTEM_UI_FLAG_IMMERSIVE_STICKY() Or View__sget_SYSTEM_UI_FLAG_HIDE_NAVIGATION())) Or View__sget_SYSTEM_UI_FLAG_FULLSCREEN()))
    jm_setSystemUiVisibility_1__hI(l_decorView, l_visibility)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

