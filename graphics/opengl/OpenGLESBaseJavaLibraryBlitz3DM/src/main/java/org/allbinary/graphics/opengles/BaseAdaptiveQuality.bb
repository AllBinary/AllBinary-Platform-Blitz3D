; jpackage org.allbinary.graphics.opengles
; jclass BaseAdaptiveQuality extends Object
; jfield BaseAdaptiveQuality QUALITY CACHED START_METHOD MEASURED SCENE DEMO AVERAGE_MS TARGET_MS LATE_PERCENT STABLE NEXT_LAUNCH MEASURE_METHOD sampler source tag saved qualityLevel reportedStable lastScene pendingLegacy
Global BaseAdaptiveQuality__sinit% = 0
Function BaseAdaptiveQuality__clinit%()
    If (BaseAdaptiveQuality__sinit <> 0) Then
        Return 0
    EndIf
    BaseAdaptiveQuality__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BaseAdaptiveQuality__initFields%(this%)
    BaseAdaptiveQuality__uset_QUALITY(this, jr_str(jls_2ed57f5262f0ecf7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseAdaptiveQuality__uset_CACHED(this, jr_str(jls_04778e62a0edddff))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseAdaptiveQuality__uset_START_METHOD(this, jr_str(jls_ea2b2676c28c0db2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseAdaptiveQuality__uset_MEASURED(this, jr_str(jls_5b15c9c40d5b13d1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseAdaptiveQuality__uset_SCENE(this, jr_str(jls_77f5a889f23e996c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseAdaptiveQuality__uset_DEMO(this, jr_str(jls_fe01ce2a7fbac8fa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseAdaptiveQuality__uset_AVERAGE_MS(this, jr_str(jls_a70b0cbb0e264932))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseAdaptiveQuality__uset_TARGET_MS(this, jr_str(jls_a2c3353cb5cd33e5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseAdaptiveQuality__uset_LATE_PERCENT(this, jr_str(jls_b643706ef37d5e08))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseAdaptiveQuality__uset_STABLE(this, jr_str(jls_e02114731b6e5309))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseAdaptiveQuality__uset_NEXT_LAUNCH(this, jr_str(jls_267ddd26a9e456ee))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseAdaptiveQuality__uset_MEASURE_METHOD(this, jr_str(jls_2925f77709f2db1f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseAdaptiveQuality__uset_sampler(this, FrameQuality__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseAdaptiveQuality__init_2%(this%, p_source%, p_tag%)
    Local l_source%, l_tag%
    l_source = p_source
    l_tag = p_tag
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseAdaptiveQuality__initFields(this)
    BaseAdaptiveQuality__uset_source(this, l_source)
    BaseAdaptiveQuality__uset_tag(this, l_tag)
    Return 0
    Return 0
End Function
Function BaseAdaptiveQuality__new_2%(p_source%, p_tag%)
    Local this%
    BaseAdaptiveQuality__clinit()
    this = jnew(jcid_BaseAdaptiveQuality, jsize_BaseAdaptiveQuality)
    BaseAdaptiveQuality__init_2(this, p_source, p_tag)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseAdaptiveQuality__m_restore_1__pI%(this%, p_saved%)
    Local l_saved%, jt_0%, jt_1%, jt_2%
    l_saved = p_saved
    BaseAdaptiveQuality__uset_saved(this, l_saved)
    jt_2 = this
    jt_0 = (l_saved >= FrameQuality__sget_LEGACY())
    If jt_0 Then
        jt_0 = (l_saved <= FrameQuality__sget_ULTRA())
    EndIf
    If jt_0 Then
        jt_1 = l_saved
    Else
        jt_1 = FrameQuality__sget_ULTRA()
    EndIf
    BaseAdaptiveQuality__uset_qualityLevel(jt_2, jt_1)
    Return 0
    Return 0
End Function
Function BaseAdaptiveQuality__m_save_1__pI%(this%, p_level%)
    Local l_level%
    l_level = p_level
    Return 0
    Return 0
End Function
Function BaseAdaptiveQuality__m_qualityLevel_0%(this%)
    Return BaseAdaptiveQuality__uget_qualityLevel(this)
    Return 0
    Return 0
End Function
Function BaseAdaptiveQuality__m_legacy_0%(this%)
    Return (BaseAdaptiveQuality__uget_qualityLevel(this) = FrameQuality__sget_LEGACY())
    Return 0
    Return 0
End Function
Function BaseAdaptiveQuality__m_start_1__pI%(this%, p_maximum%)
    Local l_maximum%
    l_maximum = p_maximum
    BaseAdaptiveQuality__uset_qualityLevel(this, jr_lmin(l_maximum, BaseAdaptiveQuality__uget_qualityLevel(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_reset_0(BaseAdaptiveQuality__uget_sampler(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseAdaptiveQuality__uset_lastScene(this, FrameQuality__sget_NONE())
    BaseAdaptiveQuality__uset_reportedStable(this, 0)
    jm_putF_3__hSOS(LogUtil__s_getInstance_0(), jm_toString_0(jm_appendboolean_1__hZ(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), BaseAdaptiveQuality__uget_tag(this)), BaseAdaptiveQuality__uget_QUALITY(this)), FrameQuality__s_name_1__hI(BaseAdaptiveQuality__uget_qualityLevel(this))), BaseAdaptiveQuality__uget_CACHED(this)), (BaseAdaptiveQuality__uget_saved(this) = BaseAdaptiveQuality__uget_qualityLevel(this)))), this, BaseAdaptiveQuality__uget_START_METHOD(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseAdaptiveQuality__m_samplingDemo_0%(this%)
    If (jm_scene_0(BaseAdaptiveQuality__uget_source(this)) = FrameQuality__sget_DEMO()) Then
        Return 1
    EndIf
    If (BaseAdaptiveQuality__uget_lastScene(this) <> FrameQuality__sget_NONE()) Then
        BaseAdaptiveQuality__uset_lastScene(this, FrameQuality__sget_NONE())
        jm_reset_0(BaseAdaptiveQuality__uget_sampler(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        BaseAdaptiveQuality__uset_reportedStable(this, 0)
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function BaseAdaptiveQuality__m_measure_3__pLZZ%(this%, p_now%, p_drewScene%, p_canRestartDemo%)
    Local l_now%, l_drewScene%, l_canRestartDemo%, jt_0%, jt_1%, l_scene%, l_target%, l_result%
    Local l_stable%, jt_2%, jt_3%
    l_now = p_now
    l_drewScene = p_drewScene
    l_canRestartDemo = p_canRestartDemo
    jt_0 = (jm_legacy_0(this) <> 0)
    If Not jt_0 Then
        jt_0 = (BaseAdaptiveQuality__uget_pendingLegacy(this) <> 0)
    EndIf
    If jt_0 Then
        Return 0
    EndIf
    If (l_drewScene <> 0) Then
        jt_1 = jm_scene_0(BaseAdaptiveQuality__uget_source(this))
    Else
        jt_1 = FrameQuality__sget_NONE()
    EndIf
    l_scene = jt_1
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_scene <> BaseAdaptiveQuality__uget_lastScene(this)) Then
        BaseAdaptiveQuality__uset_lastScene(this, l_scene)
        BaseAdaptiveQuality__uset_reportedStable(this, 0)
        jm_reset_0(BaseAdaptiveQuality__uget_sampler(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_scene <> FrameQuality__sget_DEMO()) Then
        Return 0
    EndIf
    l_target = jm_targetMs_0(BaseAdaptiveQuality__uget_source(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = jm_sample_4__hLIII(BaseAdaptiveQuality__uget_sampler(this), l_now, l_scene, l_target, BaseAdaptiveQuality__uget_qualityLevel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_result < 0) Then
        Return 0
    EndIf
    l_stable = (l_result = BaseAdaptiveQuality__uget_qualityLevel(this))
    jt_2 = (l_stable <> 0)
    If jt_2 Then
        jt_2 = (BaseAdaptiveQuality__uget_reportedStable(this) <> 0)
    EndIf
    If jt_2 Then
        Return 0
    EndIf
    BaseAdaptiveQuality__uset_reportedStable(this, l_stable)
    BaseAdaptiveQuality__uset_pendingLegacy(this, ((l_result = FrameQuality__sget_LEGACY()) And (l_canRestartDemo = 0)))
    jm_putF_3__hSOS(LogUtil__s_getInstance_0(), jm_toString_0(jm_appendboolean_1__hZ(jm_append_1__hS(jm_appendboolean_1__hZ(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), BaseAdaptiveQuality__uget_tag(this)), BaseAdaptiveQuality__uget_MEASURED(this)), FrameQuality__s_name_1__hI(BaseAdaptiveQuality__uget_qualityLevel(this))), BaseAdaptiveQuality__uget_SCENE(this)), BaseAdaptiveQuality__uget_DEMO(this)), BaseAdaptiveQuality__uget_AVERAGE_MS(this)), jm_averageMs_0(BaseAdaptiveQuality__uget_sampler(this))), BaseAdaptiveQuality__uget_TARGET_MS(this)), l_target), BaseAdaptiveQuality__uget_LATE_PERCENT(this)), jm_latePercent_0(BaseAdaptiveQuality__uget_sampler(this))), BaseAdaptiveQuality__uget_QUALITY(this)), FrameQuality__s_name_1__hI(l_result)), BaseAdaptiveQuality__uget_STABLE(this)), l_stable), BaseAdaptiveQuality__uget_NEXT_LAUNCH(this)), BaseAdaptiveQuality__uget_pendingLegacy(this))), this, BaseAdaptiveQuality__uget_MEASURE_METHOD(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_result <> BaseAdaptiveQuality__uget_saved(this)) Then
        jm_save_1__hI(this, l_result)
        If (jexc <> 0) Then
            Return 0
        EndIf
        BaseAdaptiveQuality__uset_saved(this, l_result)
    EndIf
    jt_3 = (l_stable <> 0)
    If Not jt_3 Then
        jt_3 = (BaseAdaptiveQuality__uget_pendingLegacy(this) <> 0)
    EndIf
    If jt_3 Then
        Return 0
    EndIf
    BaseAdaptiveQuality__uset_qualityLevel(this, l_result)
    Return 1
    Return 0
    Return 0
End Function
Function BaseAdaptiveQuality__s_scaledSize_2__pII%(p_size%, p_level%)
    Local l_size%, l_level%, jt_0%, jt_1%, jt_2%
    BaseAdaptiveQuality__clinit()
    l_size = p_size
    l_level = p_level
    jt_0 = (l_level = FrameQuality__sget_LOW())
    If Not jt_0 Then
        jt_0 = (l_level = FrameQuality__sget_MEDIUM())
    EndIf
    If jt_0 Then
        jt_2 = l_size
        If (l_level = FrameQuality__sget_MEDIUM()) Then
            jt_1 = 3
        Else
            jt_1 = 2
        EndIf
        Return jr_lmax(1, jidiv((jt_2 * (jt_1)), 4))
    EndIf
    Return l_size
    Return 0
    Return 0
End Function
; jstr jls_04778e62a0edddff " cached="
; jstr jls_267ddd26a9e456ee " nextLaunch="
; jstr jls_2925f77709f2db1f "measure"
; jstr jls_2ed57f5262f0ecf7 " quality="
; jstr jls_5b15c9c40d5b13d1 " measured="
; jstr jls_77f5a889f23e996c " scene="
; jstr jls_a2c3353cb5cd33e5 " targetMs="
; jstr jls_a70b0cbb0e264932 " averageMs="
; jstr jls_b643706ef37d5e08 " latePercent="
; jstr jls_e02114731b6e5309 " stable="
; jstr jls_ea2b2676c28c0db2 "start"
; jstr jls_fe01ce2a7fbac8fa "demo"

