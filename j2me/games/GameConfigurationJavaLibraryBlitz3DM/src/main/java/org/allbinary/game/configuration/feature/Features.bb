; jpackage org.allbinary.game.configuration.feature
; jclass Features extends Object
; jfield Features logUtil commonStrings list defaultList
Global Features__sinit% = 0
Global Features__sv_SINGLETON% = 0
Function Features__sget_SINGLETON%()
    Features__clinit()
    Return Features__sv_SINGLETON
    Return 0
End Function
Function Features__sset_SINGLETON%(v%)
    Features__clinit()
    Features__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function Features__clinit%()
    If (Features__sinit <> 0) Then
        Return 0
    EndIf
    Features__sinit = 1
    Object__clinit()
    Features__sv_SINGLETON = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function Features__initFields%(this%)
    Features__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Features__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Features__s_getInstance_0%()
    Features__clinit()
    If (Features__sget_SINGLETON() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        Features__sset_SINGLETON(Features__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return Features__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function Features__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Features__initFields(this)
    Features__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Features__uset_defaultList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Features__new_0%()
    Local this%
    Features__clinit()
    this = jnew(jcid_Features, jsize_Features)
    Features__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Features__m_addDefault_1__pO%(this%, p_gameFeature%)
    Local l_gameFeature%
    l_gameFeature = p_gameFeature
    jm_add_1__hO__xFeature(this, l_gameFeature)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hO__xFeature(Features__uget_defaultList(this), l_gameFeature) = 0) Then
        jm_add_1__hO__xFeature(Features__uget_defaultList(this), l_gameFeature)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function Features__m_add_1__pO%(this%, p_gameFeature%)
    Local l_gameFeature%
    l_gameFeature = p_gameFeature
    If (jm_contains_1__hO__xFeature(Features__uget_list(this), l_gameFeature) = 0) Then
        jm_putF_3__hSOS(Features__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START_LABEL(CommonLabels__s_getInstance_0())), jm_toString_0(l_gameFeature))), this, jgetf_ADD(Features__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO__xFeature(Features__uget_list(this), l_gameFeature)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_fireEvent_1__hO__xGameFeatureEvent(GameFeatureEventHandler__s_getInstance_0(), GameFeatureEvent__new_2(l_gameFeature, jm_toString_0(l_gameFeature)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function Features__m_removeDefault_1__pO%(this%, p_gameFeature%)
    Local l_gameFeature%
    l_gameFeature = p_gameFeature
    jm_putF_3__hSOS(Features__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START_LABEL(CommonLabels__s_getInstance_0())), jm_toString_0(l_gameFeature))), this, jr_str(jls_d1a550e80e06e49f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_remove_1__hO__xFeature(this, l_gameFeature)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_remove_1__hO__xFeature(Features__uget_defaultList(this), l_gameFeature)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Features__m_remove_1__pO%(this%, p_gameFeature%)
    Local l_gameFeature%
    l_gameFeature = p_gameFeature
    If (jm_contains_1__hO__xFeature(Features__uget_list(this), l_gameFeature) <> 0) Then
        jm_putF_3__hSOS(Features__uget_logUtil(this), jgetf_START(Features__uget_commonStrings(this)), this, jgetf_REMOVE(Features__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_remove_1__hO__xFeature(Features__uget_list(this), l_gameFeature)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_fireEvent_1__hO__xGameFeatureEvent(GameFeatureEventHandler__s_getInstance_0(), GameFeatureEvent__new_2(l_gameFeature, jm_toString_0(l_gameFeature)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function Features__m_init_0%(this%)
    Local l_gameFeatureFactory%, l_inputFeatureFactory%, l_sensorFeatureFactory%, l_touchFeatureFactory%
    Local l_operatingSystemInterface%, jt_0%, l_e%
    Repeat
        l_gameFeatureFactory = GameFeatureFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_inputFeatureFactory = InputFeatureFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_sensorFeatureFactory = SensorFeatureFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_touchFeatureFactory = TouchFeatureFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addDefault_1__hU(this, jgetf_ARTIFICIAL_INTELLEGENCE_PROCESSOR(l_gameFeatureFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addDefault_1__hU(this, jgetf_COLLIDABLE_INTERFACE_LAYER_PROCESSOR(l_gameFeatureFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addDefault_1__hU(this, jgetf_GAME_INPUT_LAYER_PROCESSOR(l_gameFeatureFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addDefault_1__hU(this, jgetf_TICKABLE_LAYER_PROCESSOR(l_gameFeatureFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addDefault_1__hU(this, jgetf_MULTI_KEY_PRESS(l_inputFeatureFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addDefault_1__hU(this, jgetf_REMOVE_DUPLICATE_KEY_PRESSES(l_inputFeatureFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addDefault_1__hU(this, jgetf_SCREEN_SHAKE(l_gameFeatureFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addDefault_1__hU(this, jgetf_POST_IMAGE_LOADING_MODIFICATION(l_gameFeatureFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_operatingSystemInterface = jm_getOperatingSystemInstance_0(OperatingSystemFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isOverScan_0(l_operatingSystemInterface) <> 0) Then
            jm_addDefault_1__hU(this, jgetf_NO_ORIENTATION(l_sensorFeatureFactory))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_addDefault_1__hU(this, jgetf_HIDE_SCREEN_BUTTONS(l_touchFeatureFactory))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_addDefault_1__hU(this, jgetf_ORIENTATION_SENSORS(l_sensorFeatureFactory))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_addDefault_1__hU(this, jgetf_AUTO_HIDE_SHOW_SCREEN_BUTTONS(l_touchFeatureFactory))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_addDefault_1__hU(this, jgetf_TOUCH_ENABLED(l_touchFeatureFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addDefault_1__hU(this, jgetf_FULL_SCREEN(MainFeatureFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addDefault_1__hU(this, jgetf_LOAD_ONDEMAND(MainFeatureFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(Features__uget_commonStrings(this)), this, jgetf_INIT(Features__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Features__m_isDefault_1__pO%(this%, p_gameFeature%)
    Local l_gameFeature%
    l_gameFeature = p_gameFeature
    Return jm_contains_1__hO__xFeature(Features__uget_defaultList(this), l_gameFeature)
    Return 0
    Return 0
End Function
Function Features__m_isFeature_1__pO%(this%, p_gameFeature%)
    Local l_gameFeature%
    l_gameFeature = p_gameFeature
    Return jm_contains_1__hO__xFeature(Features__uget_list(this), l_gameFeature)
    Return 0
    Return 0
End Function
Function Features__m_toggle_1__pO%(this%, p_gameFeature%)
    Local l_gameFeature%
    l_gameFeature = p_gameFeature
    If (jm_isFeature_1__hO__xFeature(this, l_gameFeature) <> 0) Then
        jm_remove_1__hO__xFeature(this, l_gameFeature)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_add_1__hO__xFeature(this, l_gameFeature)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_d1a550e80e06e49f "removeDefault"

