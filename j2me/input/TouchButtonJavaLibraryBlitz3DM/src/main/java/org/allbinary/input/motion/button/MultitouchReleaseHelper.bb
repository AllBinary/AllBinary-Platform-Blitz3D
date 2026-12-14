; jpackage org.allbinary.input.motion.button
; jclass MultitouchReleaseHelper extends ReleaseHelper
Global MultitouchReleaseHelper__sinit% = 0
Function MultitouchReleaseHelper__clinit%()
    If (MultitouchReleaseHelper__sinit <> 0) Then
        Return 0
    EndIf
    MultitouchReleaseHelper__sinit = 1
    ReleaseHelper__clinit()
    Return 0
    Return 0
End Function
Function MultitouchReleaseHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function MultitouchReleaseHelper__init_1%(this%, p_touchButtonRecognizer%)
    Local l_touchButtonRecognizer%
    l_touchButtonRecognizer = p_touchButtonRecognizer
    ReleaseHelper__init_1(this, l_touchButtonRecognizer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultitouchReleaseHelper__initFields(this)
    Return 0
    Return 0
End Function
Function MultitouchReleaseHelper__new_1%(p_touchButtonRecognizer%)
    Local this%
    MultitouchReleaseHelper__clinit()
    this = jnew(jcid_MultitouchReleaseHelper, jsize_MultitouchReleaseHelper)
    MultitouchReleaseHelper__init_1(this, p_touchButtonRecognizer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultitouchReleaseHelper__m_release_2__pOI%(this%, p_touchButtonInput%, p_deviceId%)
    Local l_touchButtonInput%, l_deviceId%, l_cancelTouchButtonInput%, l_nextTouchButtonInput%
    Local l_gameKeyEvent%, l_index%, jfirst_N67291%
    l_touchButtonInput = p_touchButtonInput
    l_deviceId = p_deviceId
    l_cancelTouchButtonInput = jm_getCancel_1__hO__xTouchButtonInput(CancelTouchButtonInputFactory__s_getInstance_0(), l_touchButtonInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nextTouchButtonInput = 0
    l_gameKeyEvent = 0
    l_index = (jm_size_0(jgetf_currentlyPressedTouchButtonSingleton(MultitouchReleaseHelper__uget_touchButtonRecognizer(this))) - 1)
    jfirst_N67291 = 1
    Repeat
        If (Not jfirst_N67291) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67291 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_nextTouchButtonInput = jm_get_1__hI(jgetf_currentlyPressedTouchButtonSingleton(MultitouchReleaseHelper__uget_touchButtonRecognizer(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_cancelTouchButtonInput = l_nextTouchButtonInput) Then
            l_gameKeyEvent = jm_getGameKeyEvent_0(l_nextTouchButtonInput)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_fireEvent_1__hO__xGameKeyEvent(jgetf_upGameKeyEventHandler(MultitouchReleaseHelper__uget_touchButtonRecognizer(this)), l_gameKeyEvent)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_fireEvent_1__hO__xGameKeyEvent(jm_getInstanceForDevice_1__hI(jgetf_upGameKeyEventHandler(MultitouchReleaseHelper__uget_touchButtonRecognizer(this)), l_deviceId), l_gameKeyEvent)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_removeAt_1__hI(jgetf_currentlyPressedTouchButtonSingleton(MultitouchReleaseHelper__uget_touchButtonRecognizer(this)), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

