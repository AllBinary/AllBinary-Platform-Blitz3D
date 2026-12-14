; jpackage org.allbinary.input.motion.button
; jclass TouchButtonRecognizer extends Object
; jfield TouchButtonRecognizer logUtil rectangleCollisionUtil upGameKeyEventHandler downGameKeyEventHandler lastPressedTouchButtonInput currentlyPressedTouchButtonSingleton releaseHelper
Global TouchButtonRecognizer__sinit% = 0
Function TouchButtonRecognizer__clinit%()
    If (TouchButtonRecognizer__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonRecognizer__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TouchButtonRecognizer__initFields%(this%)
    TouchButtonRecognizer__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonRecognizer__uset_rectangleCollisionUtil(this, RectangleCollisionUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonRecognizer__uset_upGameKeyEventHandler(this, UpGameKeyEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonRecognizer__uset_downGameKeyEventHandler(this, DownGameKeyEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonRecognizer__uset_lastPressedTouchButtonInput(this, jgetf_NONE(BasicTouchInputFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonRecognizer__uset_currentlyPressedTouchButtonSingleton(this, CurrentlyPressedTouchButtonSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonRecognizer__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonRecognizer__initFields(this)
    If (jm_isMultiTouch_0(TouchScreenFactory__s_getInstance_0()) <> 0) Then
        TouchButtonRecognizer__uset_releaseHelper(this, MultitouchReleaseHelper__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        TouchButtonRecognizer__uset_releaseHelper(this, ReleaseHelper__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonRecognizer__new_0%()
    Local this%
    TouchButtonRecognizer__clinit()
    this = jnew(jcid_TouchButtonRecognizer, jsize_TouchButtonRecognizer)
    TouchButtonRecognizer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchButtonRecognizer__m_processRelease_2__pOI%(this%, p_touchButtonInput%, p_deviceId%)
    Local l_touchButtonInput%, l_deviceId%, l_gameKeyEvent%
    l_touchButtonInput = p_touchButtonInput
    l_deviceId = p_deviceId
    jm_release_2__hOI__xTouchButtonInput_int(TouchButtonRecognizer__uget_releaseHelper(this), l_touchButtonInput, l_deviceId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameKeyEvent = jm_getGameKeyEvent_0(l_touchButtonInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hO__xGameKeyEvent(TouchButtonRecognizer__uget_upGameKeyEventHandler(this), l_gameKeyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hO__xGameKeyEvent(jm_getInstanceForDevice_1__hI(TouchButtonRecognizer__uget_upGameKeyEventHandler(this), l_deviceId), l_gameKeyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_remove_1__hO__xTouchButtonInput(TouchButtonRecognizer__uget_currentlyPressedTouchButtonSingleton(this), l_touchButtonInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonRecognizer__m_releaseTouchButtonInput_3__pIII%(this%, p_x%, p_y%, p_deviceId%)
    Local l_x%, l_y%, l_deviceId%, l_touchButtonInput%, l_list%, l_rectangle%, l_point%, l_touchButton%
    Local l_index%, jfirst_N70825%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_touchButtonInput = TouchButtonRecognizer__uget_lastPressedTouchButtonInput(this)
    If (jm_contains_1__hO__xTouchButtonInput(TouchButtonRecognizer__uget_currentlyPressedTouchButtonSingleton(this), l_touchButtonInput) <> 0) Then
        TouchButtonRecognizer__uset_lastPressedTouchButtonInput(this, jgetf_NONE(BasicTouchInputFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_processRelease_2__hOI__xTouchButtonInput_int(this, l_touchButtonInput, l_deviceId)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 1
    Else
        l_list = jm_getList_0(TouchButtonFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_rectangle = 0
        l_point = 0
        l_touchButton = 0
        l_index = (jm_size_0(l_list) - 1)
        jfirst_N70825 = 1
        Repeat
            If (Not jfirst_N70825) Then
                l_index = (l_index - 1)
            EndIf
            jfirst_N70825 = 0
            If (Not (l_index >= 0)) Then
                Exit
            EndIf
            l_touchButton = jr_aget(jgetf_objectArray(l_list), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_rectangle = jm_getRectangle_0(l_touchButton)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_point = jm_getPoint_0(l_rectangle)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isInside_6__hIIIIII(TouchButtonRecognizer__uget_rectangleCollisionUtil(this), jm_getX_0(l_point), jm_getY_0(l_point), jm_getMaxX_0(l_rectangle), jm_getMaxY_0(l_rectangle), l_x, l_y) <> 0) Then
                l_touchButtonInput = jm_getTouchButtonInput_0(l_touchButton)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_processRelease_2__hOI__xTouchButtonInput_int(this, l_touchButtonInput, l_deviceId)
                If (jexc <> 0) Then
                    Exit
                EndIf
                Return 1
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function TouchButtonRecognizer__m_pressTouchButtonInput_3__pIII%(this%, p_x%, p_y%, p_deviceId%)
    Local l_x%, l_y%, l_deviceId%, l_list%, l_rectangle%, l_point%, l_touchButton%, l_touchButtonInput%
    Local l_gameKeyEvent%, l_index%, jfirst_N71623%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_list = jm_getList_0(TouchButtonFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rectangle = 0
    l_point = 0
    l_touchButton = 0
    l_touchButtonInput = 0
    l_gameKeyEvent = 0
    l_index = (jm_size_0(l_list) - 1)
    jfirst_N71623 = 1
    Repeat
        If (Not jfirst_N71623) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N71623 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_touchButton = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rectangle = jm_getRectangle_0(l_touchButton)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_point = jm_getPoint_0(l_rectangle)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isInside_6__hIIIIII(TouchButtonRecognizer__uget_rectangleCollisionUtil(this), jm_getX_0(l_point), jm_getY_0(l_point), jm_getMaxX_0(l_rectangle), jm_getMaxY_0(l_rectangle), l_x, l_y) <> 0) Then
            l_touchButtonInput = jm_getTouchButtonInput_0(l_touchButton)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hO__xTouchButtonInput(TouchButtonRecognizer__uget_currentlyPressedTouchButtonSingleton(this), l_touchButtonInput) = 0) Then
                jm_release_2__hOI__xTouchButtonInput_int(TouchButtonRecognizer__uget_releaseHelper(this), l_touchButtonInput, l_deviceId)
                If (jexc <> 0) Then
                    Exit
                EndIf
                TouchButtonRecognizer__uset_lastPressedTouchButtonInput(this, l_touchButtonInput)
                jm_add_1__hO__xTouchButtonInput(TouchButtonRecognizer__uget_currentlyPressedTouchButtonSingleton(this), l_touchButtonInput)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_gameKeyEvent = jm_getGameKeyEvent_0(l_touchButtonInput)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_fireEvent_1__hO__xGameKeyEvent(TouchButtonRecognizer__uget_downGameKeyEventHandler(this), l_gameKeyEvent)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_fireEvent_1__hO__xGameKeyEvent(jm_getInstanceForDevice_1__hI(TouchButtonRecognizer__uget_downGameKeyEventHandler(this), l_deviceId), l_gameKeyEvent)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function

