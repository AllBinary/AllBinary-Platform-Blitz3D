; jpackage org.allbinary.input.automation.robot
; jclass NullInputRobot extends AbstractInputRobot implements InputRobotInterface
; jfield NullInputRobot logUtil
Global NullInputRobot__sinit% = 0
Global NullInputRobot__sv_LIBRARY_NAME% = 0
Function NullInputRobot__sget_LIBRARY_NAME%()
    NullInputRobot__clinit()
    Return NullInputRobot__sv_LIBRARY_NAME
    Return 0
End Function
Function NullInputRobot__sset_LIBRARY_NAME%(v%)
    NullInputRobot__clinit()
    NullInputRobot__sv_LIBRARY_NAME = v
    Return v
    Return 0
End Function
Global NullInputRobot__sv_NAME% = 0
Function NullInputRobot__sget_NAME%()
    NullInputRobot__clinit()
    Return NullInputRobot__sv_NAME
    Return 0
End Function
Function NullInputRobot__sset_NAME%(v%)
    NullInputRobot__clinit()
    NullInputRobot__sv_NAME = v
    Return v
    Return 0
End Function
Function NullInputRobot__clinit%()
    If (NullInputRobot__sinit <> 0) Then
        Return 0
    EndIf
    NullInputRobot__sinit = 1
    AbstractInputRobot__clinit()
    NullInputRobot__sv_LIBRARY_NAME = jr_str(jls_37a6259cc0c1dae2)
    NullInputRobot__sv_NAME = jr_str(jls_6c3e226b4d4795d5)
    Return 0
    Return 0
End Function
Function NullInputRobot__initFields%(this%)
    NullInputRobot__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullInputRobot__init_0%(this%)
    AbstractInputRobot__init_1(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullInputRobot__initFields(this)
    Return 0
    Return 0
End Function
Function NullInputRobot__new_0%()
    Local this%
    NullInputRobot__clinit()
    this = jnew(jcid_NullInputRobot, jsize_NullInputRobot)
    NullInputRobot__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullInputRobot__m_getName_0%(this%)
    Return NullInputRobot__sget_NAME()
    Return 0
    Return 0
End Function
Function NullInputRobot__m_getHelpSet_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullInputRobot__m_getMousePoint_0%(this%)
    Return PointFactory__s_getInstance_2__hII(0, 0)
    Return 0
    Return 0
End Function
Function NullInputRobot__m_keyPress_1__pO%(this%, p_keycode%)
    Local l_keycode%
    l_keycode = p_keycode
    jm_putF_3__hSOS(NullInputRobot__uget_logUtil(this), jr_concat(jr_str(jls_ae8b85ac3f058559), jr_strOf(l_keycode)), this, jr_str(jls_e7c1d5132778479b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullInputRobot__m_keyRelease_1__pO%(this%, p_keycode%)
    Local l_keycode%
    l_keycode = p_keycode
    jm_putF_3__hSOS(NullInputRobot__uget_logUtil(this), jr_concat(jr_str(jls_ae8b85ac3f058559), jr_strOf(l_keycode)), this, jr_str(jls_6afefac82769cffa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullInputRobot__m_mouseMove_2__pOO%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    jm_putF_3__hSOS(NullInputRobot__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_3093698e6f5fccab), jr_strOf(l_x)), jr_str(jls_f26ed01a383b5408)), jr_strOf(l_y)), this, jr_str(jls_d58271514ad7ef35))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullInputRobot__m_mousePress_1__pO%(this%, p_buttons%)
    Local l_buttons%
    l_buttons = p_buttons
    jm_putF_3__hSOS(NullInputRobot__uget_logUtil(this), jr_concat(jr_str(jls_a86b295a09aba3a1), jr_strOf(l_buttons)), this, jr_str(jls_b61a2f596489b72c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullInputRobot__m_mouseRelease_1__pO%(this%, p_buttons%)
    Local l_buttons%
    l_buttons = p_buttons
    jm_putF_3__hSOS(NullInputRobot__uget_logUtil(this), jr_concat(jr_str(jls_a86b295a09aba3a1), jr_strOf(l_buttons)), this, jr_str(jls_3712371eaec5eba2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullInputRobot__m_createScreenCapture_1__pO%(this%, p_screenRect%)
    Local l_screenRect%
    l_screenRect = p_screenRect
    Return 0
    Return 0
    Return 0
End Function
Function NullInputRobot__m_delay_1__pO%(this%, p_ms%)
    Local l_ms%
    l_ms = p_ms
    Return 0
    Return 0
End Function
Function NullInputRobot__m_getAutoDelay_0%(this%)
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function NullInputRobot__m_getPixelColor_2__pOO%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
    Return 0
End Function
Function NullInputRobot__m_isAutoWaitForIdle_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullInputRobot__m_mouseWheel_1__pO%(this%, p_wheelAmt%)
    Local l_wheelAmt%
    l_wheelAmt = p_wheelAmt
    Return 0
    Return 0
End Function
Function NullInputRobot__m_setAutoDelay_1__pO%(this%, p_ms%)
    Local l_ms%
    l_ms = p_ms
    Return 0
    Return 0
End Function
Function NullInputRobot__m_setAutoWaitForIdle_1__pZ%(this%, p_isOn%)
    Local l_isOn%
    l_isOn = p_isOn
    Return 0
    Return 0
End Function
Function NullInputRobot__m_toString_0%(this%)
    Return jr_str(jls_b8651eb33fd1300f)
    Return 0
    Return 0
End Function
Function NullInputRobot__m_waitForIdle_0%(this%)
    Return 0
    Return 0
End Function
Function NullInputRobot__m_mouseMove_1__pO%(this%, p_point%)
    Local l_point%
    l_point = p_point
    AbstractInputRobot__m_mouseMove_1__hO(this, l_point)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullInputRobot__m_mouseMoveToTarget_1__pO%(this%, p_rectangle%)
    Local l_rectangle%
    l_rectangle = p_rectangle
    AbstractInputRobot__m_mouseMoveToTarget_1__hO(this, l_rectangle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullInputRobot__m_mouseMoveToTarget_3__pOOO%(this%, p_rectangle%, p_x%, p_y%)
    Local l_rectangle%, l_x%, l_y%
    l_rectangle = p_rectangle
    l_x = p_x
    l_y = p_y
    AbstractInputRobot__m_mouseMoveToTarget_3__hOOO(this, l_rectangle, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_3093698e6f5fccab "X: "
; jstr jls_3712371eaec5eba2 "mouseRelease"
; jstr jls_37a6259cc0c1dae2 "null"
; jstr jls_6afefac82769cffa "keyRelease"
; jstr jls_6c3e226b4d4795d5 "NULL"
; jstr jls_a86b295a09aba3a1 "Buttons: "
; jstr jls_ae8b85ac3f058559 "KeyCode: "
; jstr jls_b61a2f596489b72c "mousePress"
; jstr jls_b8651eb33fd1300f "DirectXWindowsInputRobot"
; jstr jls_d58271514ad7ef35 "mouseMove"
; jstr jls_e7c1d5132778479b "keyPress"
; jstr jls_f26ed01a383b5408 " Y: "

