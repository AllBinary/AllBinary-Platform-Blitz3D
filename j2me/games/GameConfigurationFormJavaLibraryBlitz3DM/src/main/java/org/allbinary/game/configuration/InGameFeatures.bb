; jpackage org.allbinary.game.configuration
; jclass InGameFeatures extends Init
Global InGameFeatures__sinit% = 0
Function InGameFeatures__clinit%()
    If (InGameFeatures__sinit <> 0) Then
        Return 0
    EndIf
    InGameFeatures__sinit = 1
    Init__clinit()
    Return 0
    Return 0
End Function
Function InGameFeatures__initFields%(this%)
    Return 0
    Return 0
End Function
Function InGameFeatures__init_0%(this%)
    Init__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InGameFeatures__initFields(this)
    Return 0
End Function
Function InGameFeatures__new_0%()
    Local this%
    InGameFeatures__clinit()
    this = jnew(jcid_InGameFeatures, jsize_InGameFeatures)
    InGameFeatures__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InGameFeatures__m_init_0%(this%)
    Local l_LABEL%, l_orientationData%, l_exclusiveOrientationSensorVector%, l_inGameFeatureChoiceGroups%
    Local l_inGameExclusiveOrientationSensorVectorCanBeNull%, l_inGameExclusiveOrientationSensorVector%
    Local l_features%, jt_0%, jt_1%, l_exclusiveScreenButtonsVector%, l_touchFeatureFactory%
    l_LABEL = jr_str(jls_668312d81a210db6)
    l_orientationData = OrientationData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_exclusiveOrientationSensorVector = jm_get_1__hO__xAny(jm_get_0(GameFeatureChoiceGroups__s_getExclusiveInstance_0()), jgetf_ORIENTATION_SENSOR_INPUT(l_orientationData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inGameFeatureChoiceGroups = InGameFeatureChoiceGroups__s_getExclusiveInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_exclusiveOrientationSensorVector <> 0) Then
        l_inGameExclusiveOrientationSensorVectorCanBeNull = jm_get_1__hO__xAny(jm_get_0(l_inGameFeatureChoiceGroups), jgetf_ORIENTATION_SENSOR_INPUT(l_orientationData))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_inGameExclusiveOrientationSensorVectorCanBeNull = 0) Then
            jm_addToInGameMenu_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            l_inGameExclusiveOrientationSensorVector = l_inGameExclusiveOrientationSensorVectorCanBeNull
            If (jm_size_0(l_inGameExclusiveOrientationSensorVector) = 0) Then
                jm_addToInGameMenu_0(this)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isFeature_1__hU(l_features, jgetf_SHOW_SCREEN_BUTTONS(TouchFeatureFactory__s_getInstance_0())) <> 0)
    If Not jt_0 Then
        jt_0 = (jm_isFeature_1__hU(l_features, jgetf_AUTO_HIDE_SHOW_SCREEN_BUTTONS(TouchFeatureFactory__s_getInstance_0())) <> 0)
    EndIf
    jt_1 = jt_0
    If Not jt_1 Then
        jt_1 = (jm_isFeature_1__hU(l_features, jgetf_HIDE_SCREEN_BUTTONS(TouchFeatureFactory__s_getInstance_0())) <> 0)
    EndIf
    If jt_1 Then
        l_exclusiveScreenButtonsVector = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_touchFeatureFactory = TouchFeatureFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_exclusiveScreenButtonsVector, jgetf_AUTO_HIDE_SHOW_SCREEN_BUTTONS(l_touchFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_exclusiveScreenButtonsVector, jgetf_SHOW_SCREEN_BUTTONS(l_touchFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_exclusiveScreenButtonsVector, jgetf_HIDE_SCREEN_BUTTONS(l_touchFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_2__hSO__xString_BasicArrayList(l_inGameFeatureChoiceGroups, l_LABEL, l_exclusiveScreenButtonsVector)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function InGameFeatures__m_addToInGameMenu_0%(this%)
    Local l_orientationData%, l_inGameExclusiveOrientationSensorVector%
    l_orientationData = OrientationData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inGameExclusiveOrientationSensorVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(l_inGameExclusiveOrientationSensorVector, jgetf_ORIENTATION_SENSORS(SensorFeatureFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(l_inGameExclusiveOrientationSensorVector, jgetf_NO_ORIENTATION(SensorFeatureFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSO__xString_BasicArrayList(InGameFeatureChoiceGroups__s_getExclusiveInstance_0(), jgetf_ORIENTATION_SENSOR_INPUT(l_orientationData), l_inGameExclusiveOrientationSensorVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InGameFeatures__m_isAny_0%(this%)
    Local l_features%, l_touchFeatureFactory%, jt_0%, jt_1%, l_exclusiveOrientationSensorVector%
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchFeatureFactory = TouchFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isFeature_1__hU(l_features, jgetf_SHOW_SCREEN_BUTTONS(l_touchFeatureFactory)) <> 0)
    If Not jt_0 Then
        jt_0 = (jm_isFeature_1__hU(l_features, jgetf_AUTO_HIDE_SHOW_SCREEN_BUTTONS(l_touchFeatureFactory)) <> 0)
    EndIf
    jt_1 = jt_0
    If Not jt_1 Then
        jt_1 = (jm_isFeature_1__hU(l_features, jgetf_HIDE_SCREEN_BUTTONS(l_touchFeatureFactory)) <> 0)
    EndIf
    If jt_1 Then
        Return 1
    EndIf
    l_exclusiveOrientationSensorVector = jm_get_1__hO__xAny(jm_get_0(GameFeatureChoiceGroups__s_getExclusiveInstance_0()), jgetf_ORIENTATION_SENSOR_INPUT(OrientationData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_exclusiveOrientationSensorVector <> 0) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_668312d81a210db6 "Screen Buttons"

