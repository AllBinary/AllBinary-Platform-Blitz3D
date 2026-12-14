; jpackage org.allbinary.input.motion.button
; jclass ReleaseHelper extends Object
; jfield ReleaseHelper touchButtonRecognizer
Global ReleaseHelper__sinit% = 0
Function ReleaseHelper__clinit%()
    If (ReleaseHelper__sinit <> 0) Then
        Return 0
    EndIf
    ReleaseHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ReleaseHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function ReleaseHelper__init_1%(this%, p_touchButtonRecognizer%)
    Local l_touchButtonRecognizer%
    l_touchButtonRecognizer = p_touchButtonRecognizer
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ReleaseHelper__initFields(this)
    ReleaseHelper__uset_touchButtonRecognizer(this, l_touchButtonRecognizer)
    Return 0
    Return 0
End Function
Function ReleaseHelper__new_1%(p_touchButtonRecognizer%)
    Local this%
    ReleaseHelper__clinit()
    this = jnew(jcid_ReleaseHelper, jsize_ReleaseHelper)
    ReleaseHelper__init_1(this, p_touchButtonRecognizer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ReleaseHelper__m_release_2__pOI%(this%, p_touchButtonInput%, p_deviceId%)
    Local l_touchButtonInput%, l_deviceId%, l_nextTouchButtonInput%, l_gameKeyEvent%, l_index%
    Local jfirst_N67207%
    l_touchButtonInput = p_touchButtonInput
    l_deviceId = p_deviceId
    l_nextTouchButtonInput = 0
    l_gameKeyEvent = 0
    l_index = (jm_size_0(jgetf_currentlyPressedTouchButtonSingleton(ReleaseHelper__uget_touchButtonRecognizer(this))) - 1)
    jfirst_N67207 = 1
    Repeat
        If (Not jfirst_N67207) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67207 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_nextTouchButtonInput = jm_get_1__hI(jgetf_currentlyPressedTouchButtonSingleton(ReleaseHelper__uget_touchButtonRecognizer(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_gameKeyEvent = jm_getGameKeyEvent_0(l_nextTouchButtonInput)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_fireEvent_1__hO__xGameKeyEvent(jgetf_upGameKeyEventHandler(ReleaseHelper__uget_touchButtonRecognizer(this)), l_gameKeyEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_fireEvent_1__hO__xGameKeyEvent(jm_getInstanceForDevice_1__hI(jgetf_upGameKeyEventHandler(ReleaseHelper__uget_touchButtonRecognizer(this)), l_deviceId), l_gameKeyEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeAt_1__hI(jgetf_currentlyPressedTouchButtonSingleton(ReleaseHelper__uget_touchButtonRecognizer(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

