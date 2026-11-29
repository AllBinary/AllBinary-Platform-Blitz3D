; jpackage org.allbinary.android.api5
; jclass ActivityFractureUtilAPI5 extends ActivityFractureUtilAPI1
; jfield ActivityFractureUtilAPI5 FEATURE_TOUCHSCREEN_MULTITOUCH FEATURE_TOUCHSCREEN FEATURE_TOUCHSCREEN_MULTITOUCH_DISTINCT
Global ActivityFractureUtilAPI5__sinit% = 0
Global ActivityFractureUtilAPI5__sv_instance5% = 0
Function ActivityFractureUtilAPI5__sget_instance5%()
    ActivityFractureUtilAPI5__clinit()
    Return ActivityFractureUtilAPI5__sv_instance5
    Return 0
End Function
Function ActivityFractureUtilAPI5__sset_instance5%(v%)
    ActivityFractureUtilAPI5__clinit()
    ActivityFractureUtilAPI5__sv_instance5 = v
    Return v
    Return 0
End Function
Function ActivityFractureUtilAPI5__clinit%()
    If (ActivityFractureUtilAPI5__sinit <> 0) Then
        Return 0
    EndIf
    ActivityFractureUtilAPI5__sinit = 1
    ActivityFractureUtilAPI1__clinit()
    ActivityFractureUtilAPI5__sv_instance5 = ActivityFractureUtilAPI5__new_0()
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI5__initFields%(this%)
    ActivityFractureUtilAPI5__uset_FEATURE_TOUCHSCREEN_MULTITOUCH(this, jr_str(jls_3922c2ba0e9220ad))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ActivityFractureUtilAPI5__uset_FEATURE_TOUCHSCREEN(this, jr_str(jls_a229dba2116bc673))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ActivityFractureUtilAPI5__uset_FEATURE_TOUCHSCREEN_MULTITOUCH_DISTINCT(this, jr_str(jls_6cf16375faebc915))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI5__init_0%(this%)
    ActivityFractureUtilAPI1__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ActivityFractureUtilAPI5__initFields(this)
    Return 0
End Function
Function ActivityFractureUtilAPI5__new_0%()
    Local this%
    ActivityFractureUtilAPI5__clinit()
    this = jnew(jcid_ActivityFractureUtilAPI5, jsize_ActivityFractureUtilAPI5)
    ActivityFractureUtilAPI5__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ActivityFractureUtilAPI5__s_getInstance_0%()
    ActivityFractureUtilAPI5__clinit()
    Return ActivityFractureUtilAPI5__sget_instance5()
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI5__m_process_1__pO%(this%, p_activity%)
    Local l_activity%, l_touchScreenFactory%, l_touchScreenTypeFactory%, l_commonStrings%
    l_activity = p_activity
    l_touchScreenFactory = TouchScreenFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchScreenTypeFactory = TouchScreenTypeFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTouch_1__hZ(l_touchScreenFactory, jm_isTouch_1__hO(this, l_activity))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMultiTouch_1__hZ(l_touchScreenFactory, jm_isMultiTouch_1__hO(this, l_activity))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMultiTouchDistinct_1__hZ(l_touchScreenFactory, jm_isMultiTouchDistinct_1__hO(this, l_activity))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_1__hO(l_touchScreenTypeFactory, l_activity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreLogUtil__s_put_3__hSOS(jm_toString_0(l_touchScreenFactory), this, jgetf_PROCESS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI5__m_isTouch_1__pO%(this%, p_activity%)
    Local l_activity%
    l_activity = p_activity
    Return jm_isFeature_2__hOS(this, l_activity, ActivityFractureUtilAPI5__uget_FEATURE_TOUCHSCREEN(this))
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI5__m_isMultiTouch_1__pO%(this%, p_activity%)
    Local l_activity%
    l_activity = p_activity
    Return jm_isFeature_2__hOS(this, l_activity, ActivityFractureUtilAPI5__uget_FEATURE_TOUCHSCREEN_MULTITOUCH(this))
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI5__m_isMultiTouchDistinct_1__pO%(this%, p_activity%)
    Local l_activity%
    l_activity = p_activity
    Return jm_isFeature_2__hOS(this, l_activity, ActivityFractureUtilAPI5__uget_FEATURE_TOUCHSCREEN_MULTITOUCH_DISTINCT(this))
    Return 0
    Return 0
End Function
Function ActivityFractureUtilAPI5__m_isFeature_2__pOS%(this%, p_activity%, p_property%)
    Local l_activity%, l_property%
    l_activity = p_activity
    l_property = p_property
    Return jm_hasSystemFeature_1__hS(jm_getPackageManager_0(l_activity), l_property)
    Return 0
    Return 0
End Function
; jstr jls_3922c2ba0e9220ad "android.hardware.touchscreen.multitouch"
; jstr jls_6cf16375faebc915 "android.hardware.touchscreen.multitouch.distinct"
; jstr jls_a229dba2116bc673 "android.hardware.touchscreen"

