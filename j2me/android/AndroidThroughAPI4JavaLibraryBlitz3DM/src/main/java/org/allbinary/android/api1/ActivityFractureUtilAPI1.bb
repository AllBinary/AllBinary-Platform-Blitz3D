; jpackage org.allbinary.android.api1
; jclass ActivityFractureUtilAPI1 extends ActivityFractureUtil
Global ActivityFractureUtilAPI1__sinit% = 0
Global ActivityFractureUtilAPI1__sv_instance% = 0
Function ActivityFractureUtilAPI1__sget_instance%()
    ActivityFractureUtilAPI1__clinit()
    Return ActivityFractureUtilAPI1__sv_instance
    Return 0
End Function
Function ActivityFractureUtilAPI1__sset_instance%(v%)
    ActivityFractureUtilAPI1__clinit()
    ActivityFractureUtilAPI1__sv_instance = v
    Return v
    Return 0
End Function
Function ActivityFractureUtilAPI1__clinit%()
    If (ActivityFractureUtilAPI1__sinit <> 0) Then
        Return 0
    EndIf
    ActivityFractureUtilAPI1__sinit = 1
    ActivityFractureUtil__clinit()
    ActivityFractureUtilAPI1__sv_instance = ActivityFractureUtilAPI1__new_0()
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI1__initFields%(this%)
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI1__init_0%(this%)
    ActivityFractureUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ActivityFractureUtilAPI1__initFields(this)
    Return 0
End Function
Function ActivityFractureUtilAPI1__new_0%()
    Local this%
    ActivityFractureUtilAPI1__clinit()
    this = jnew(jcid_ActivityFractureUtilAPI1, jsize_ActivityFractureUtilAPI1)
    ActivityFractureUtilAPI1__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ActivityFractureUtilAPI1__s_getInstance_0%()
    ActivityFractureUtilAPI1__clinit()
    Return ActivityFractureUtilAPI1__sget_instance()
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI1__m_process_1__pO%(this%, p_activity%)
    Local l_activity%
    l_activity = p_activity
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI1__m_setFullScreen_1__pO%(this%, p_activity%)
    Local l_activity%
    l_activity = p_activity
    jm_setFlags_2__hUU(jm_getWindow_0(l_activity), jgetf_FLAG_FULLSCREEN(WindowManager__sget_LayoutParams()), jgetf_FLAG_FULLSCREEN(WindowManager__sget_LayoutParams()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

