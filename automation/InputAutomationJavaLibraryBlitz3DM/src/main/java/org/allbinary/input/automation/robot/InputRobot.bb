; jpackage org.allbinary.input.automation.robot
; jclass InputRobot extends Object implements InputRobotInterface
; jfield InputRobot logUtil robot
Global InputRobot__sinit% = 0
Global InputRobot__sv_NAME% = 0
Function InputRobot__sget_NAME%()
    InputRobot__clinit()
    Return InputRobot__sv_NAME
    Return 0
End Function
Function InputRobot__sset_NAME%(v%)
    InputRobot__clinit()
    InputRobot__sv_NAME = v
    Return v
    Return 0
End Function
Function InputRobot__clinit%()
    If (InputRobot__sinit <> 0) Then
        Return 0
    EndIf
    InputRobot__sinit = 1
    Object__clinit()
    InputRobot__sv_NAME = jr_str(jls_769a931efa71dd0c)
    Return 0
    Return 0
End Function
Function InputRobot__initFields%(this%)
    InputRobot__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputRobot__init_1%(this%, p_graphicsDevice%)
    Local l_graphicsDevice%
    l_graphicsDevice = p_graphicsDevice
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputRobot__initFields(this)
    InputRobot__uset_robot(this, Robot__new_1(l_graphicsDevice))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputRobot__new_1%(p_graphicsDevice%)
    Local this%
    InputRobot__clinit()
    this = jnew(jcid_InputRobot, jsize_InputRobot)
    InputRobot__init_1(this, p_graphicsDevice)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputRobot__m_getName_0%(this%)
    Return InputRobot__sget_NAME()
    Return 0
    Return 0
End Function
Function InputRobot__m_getHelpSet_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function InputRobot__m_getMousePoint_0%(this%)
    Local l_point%
    l_point = jm_getLocation_0(MouseInfo__s_getPointerInfo_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_point
    Return 0
    Return 0
End Function
Function InputRobot__m_mouseMoveToTarget_3__pOOO%(this%, p_rectangle%, p_x%, p_y%)
    Local l_rectangle%, l_x%, l_y%, l_point%, l_message%
    l_rectangle = p_rectangle
    l_x = p_x
    l_y = p_y
    l_point = PointHelper__s_getCenterPoint_1__hO(l_rectangle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_mouseMove_2__hUU(InputRobot__uget_robot(this), (jgetf_x(l_point) + l_x), (jgetf_y(l_point) + l_y))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_message = jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_c541dc0c28290150)), jgetf_x(l_point)), jr_str(jls_124b91c92029e836)), jgetf_y(l_point)), jr_str(jls_93ba7cbdeaa9bb10)), jm_toString_1__hO(StringUtil__s_getInstance_0(), l_rectangle)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(InputRobot__uget_logUtil(this), l_message, this, jr_str(jls_50020616f62c20a9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputRobot__m_mouseMove_1__pO%(this%, p_point%)
    Local l_point%
    l_point = p_point
    jm_mouseMove_2__hII(this, jgetf_x(l_point), jgetf_y(l_point))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputRobot__m_mouseMove_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%, l_message%
    l_x = p_x
    l_y = p_y
    jm_mouseMove_2__hII(InputRobot__uget_robot(this), l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_message = jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_c541dc0c28290150)), l_x), jr_str(jls_124b91c92029e836)), l_y))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(InputRobot__uget_logUtil(this), l_message, this, jr_str(jls_98ca9f3370b92010))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputRobot__m_mouseMoveToTarget_1__pO%(this%, p_rectangle%)
    Local l_rectangle%
    l_rectangle = p_rectangle
    jm_mouseMoveToTarget_3__hOII(this, l_rectangle, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputRobot__m_createScreenCapture_1__pO%(this%, p_screenRect%)
    Local l_screenRect%
    l_screenRect = p_screenRect
    Return jm_createScreenCapture_1__hO(InputRobot__uget_robot(this), l_screenRect)
    Return 0
    Return 0
End Function
Function InputRobot__m_delay_1__pO%(this%, p_ms%)
    Local l_ms%
    l_ms = p_ms
    jm_delay_1__hO(InputRobot__uget_robot(this), l_ms)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputRobot__m_getAutoDelay_0%(this%)
    Return jm_getAutoDelay_0(InputRobot__uget_robot(this))
    Return 0
    Return 0
End Function
Function InputRobot__m_getPixelColor_2__pOO%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    Return jm_getPixelColor_2__hOO(InputRobot__uget_robot(this), l_x, l_y)
    Return 0
    Return 0
End Function
Function InputRobot__m_isAutoWaitForIdle_0%(this%)
    Return jm_isAutoWaitForIdle_0(InputRobot__uget_robot(this))
    Return 0
    Return 0
End Function
Function InputRobot__m_keyPress_1__pO%(this%, p_keycode%)
    Local l_keycode%
    l_keycode = p_keycode
    jm_keyPress_1__hO(InputRobot__uget_robot(this), l_keycode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputRobot__m_keyRelease_1__pO%(this%, p_keycode%)
    Local l_keycode%
    l_keycode = p_keycode
    jm_keyRelease_1__hO(InputRobot__uget_robot(this), l_keycode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputRobot__m_mouseMove_2__pOO%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    jm_mouseMove_2__hOO(InputRobot__uget_robot(this), l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputRobot__m_mousePress_1__pO%(this%, p_buttons%)
    Local l_buttons%
    l_buttons = p_buttons
    jm_mousePress_1__hO(InputRobot__uget_robot(this), l_buttons)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputRobot__m_mouseRelease_1__pO%(this%, p_buttons%)
    Local l_buttons%
    l_buttons = p_buttons
    jm_mouseRelease_1__hO(InputRobot__uget_robot(this), l_buttons)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputRobot__m_mouseWheel_1__pO%(this%, p_wheelAmt%)
    Local l_wheelAmt%
    l_wheelAmt = p_wheelAmt
    jm_mouseWheel_1__hO(InputRobot__uget_robot(this), l_wheelAmt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputRobot__m_setAutoDelay_1__pO%(this%, p_ms%)
    Local l_ms%
    l_ms = p_ms
    jm_setAutoDelay_1__hO(InputRobot__uget_robot(this), l_ms)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputRobot__m_setAutoWaitForIdle_1__pZ%(this%, p_isOn%)
    Local l_isOn%
    l_isOn = p_isOn
    jm_setAutoWaitForIdle_1__hZ(InputRobot__uget_robot(this), l_isOn)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputRobot__m_toString_0%(this%)
    Return jm_toString_0(InputRobot__uget_robot(this))
    Return 0
    Return 0
End Function
Function InputRobot__m_waitForIdle_0%(this%)
    jm_waitForIdle_0(InputRobot__uget_robot(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputRobot__m_on_0%(this%)
    Return 0
    Return 0
End Function
Function InputRobot__m_off_0%(this%)
    Return 0
    Return 0
End Function
; jstr jls_124b91c92029e836 " y: "
; jstr jls_50020616f62c20a9 "moveMouseToTarget"
; jstr jls_769a931efa71dd0c "Java Robot"
; jstr jls_93ba7cbdeaa9bb10 " in the middle of: "
; jstr jls_98ca9f3370b92010 "moveMouse"
; jstr jls_c541dc0c28290150 "Moved Mouse To: x: "

