; jpackage org.allbinary.input.media.image.capture
; jclass ScreenScavangerRobot extends Object
; jfield ScreenScavangerRobot logUtil commonStrings
Global ScreenScavangerRobot__sinit% = 0
Function ScreenScavangerRobot__clinit%()
    If (ScreenScavangerRobot__sinit <> 0) Then
        Return 0
    EndIf
    ScreenScavangerRobot__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ScreenScavangerRobot__initFields%(this%)
    ScreenScavangerRobot__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScreenScavangerRobot__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScreenScavangerRobot__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScreenScavangerRobot__initFields(this)
    Return 0
    Return 0
End Function
Function ScreenScavangerRobot__new_0%()
    Local this%
    ScreenScavangerRobot__clinit()
    this = jnew(jcid_ScreenScavangerRobot, jsize_ScreenScavangerRobot)
    ScreenScavangerRobot__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScreenScavangerRobot__m_getScreenAsBufferedImages_0%(this%)
    Local l_dimScreenSize%, l_rectScreenSize%, l_robotHashtable%, l_bufferedImageArray%, l_index%
    Local l_inputRobotInterface%
    jm_putF_3__hSOS(ScreenScavangerRobot__uget_logUtil(this), jgetf_START(ScreenScavangerRobot__uget_commonStrings(this)), this, jr_str(jls_a473dbabab1edb17))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dimScreenSize = jm_getScreenSize_0(Toolkit__s_getDefaultToolkit_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rectScreenSize = Rectangle__new_1(l_dimScreenSize)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_robotHashtable = jm_get_0(InputRobotFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImageArray = jr_newArray(1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    l_inputRobotInterface = jm_get_1__hS(l_robotHashtable, jr_str(jls_769a931efa71dd0c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_bufferedImageArray, l_index, jm_createScreenCapture_1__hO(l_inputRobotInterface, l_rectScreenSize))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ScreenScavangerRobot__uget_logUtil(this), jr_str(jls_a20ddccbb6f808ec), this, jr_str(jls_a473dbabab1edb17))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_bufferedImageArray
    Return 0
    Return 0
End Function
; jstr jls_769a931efa71dd0c "Java Robot"
; jstr jls_a20ddccbb6f808ec "Finish"
; jstr jls_a473dbabab1edb17 "getScreenAsBufferedImages"

