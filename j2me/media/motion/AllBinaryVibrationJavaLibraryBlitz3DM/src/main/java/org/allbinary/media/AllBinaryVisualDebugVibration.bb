; jpackage org.allbinary.media
; jclass AllBinaryVisualDebugVibration extends AllBinaryVibrationME implements UpdateMyFontInterface
; jfield AllBinaryVisualDebugVibration displayInfoSingleton timeDelayHelper VIBRATING myFontProcessor anchor width
Global AllBinaryVisualDebugVibration__sinit% = 0
Function AllBinaryVisualDebugVibration__clinit%()
    If (AllBinaryVisualDebugVibration__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryVisualDebugVibration__sinit = 1
    AllBinaryVibrationME__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryVisualDebugVibration__initFields%(this%)
    AllBinaryVisualDebugVibration__uset_displayInfoSingleton(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryVisualDebugVibration__uset_timeDelayHelper(this, TimeDelayHelper__new_1(Integer__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryVisualDebugVibration__uset_VIBRATING(this, jr_str(jls_78de8c38179aaad6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryVisualDebugVibration__uset_myFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryVisualDebugVibration__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryVisualDebugVibration__init_0%(this%)
    AllBinaryVibrationME__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AllBinaryVisualDebugVibration__initFields(this)
    Return 0
End Function
Function AllBinaryVisualDebugVibration__new_0%()
    Local this%
    AllBinaryVisualDebugVibration__clinit()
    this = jnew(jcid_AllBinaryVisualDebugVibration, jsize_AllBinaryVisualDebugVibration)
    AllBinaryVisualDebugVibration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryVisualDebugVibration__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryVisualDebugVibration__uset_width(this, jm_stringWidth_1__hS(l_font, AllBinaryVisualDebugVibration__uget_VIBRATING(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryVisualDebugVibration__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryVisualDebugVibration__m_vibrate_3__pIII%(this%, p_duration%, p_type%, p_volume%)
    Local l_duration%, l_type%, l_volume%
    l_duration = p_duration
    l_type = p_type
    l_volume = p_volume
    jsetf_delay(AllBinaryVisualDebugVibration__uget_timeDelayHelper(this), l_duration)
    Return 0
    Return 0
End Function
Function AllBinaryVisualDebugVibration__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    If (jm_isTimeTNT_0(AllBinaryVisualDebugVibration__uget_timeDelayHelper(this)) <> 0) Then
        jsetf_delay(AllBinaryVisualDebugVibration__uget_timeDelayHelper(this), Integer__sget_MAX_VALUE())
        jm_process_1__hO__xGraphics(AllBinaryVisualDebugVibration__uget_myFontProcessor(this), l_graphics)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_drawString_4__hSIII(l_graphics, AllBinaryVisualDebugVibration__uget_VIBRATING(this), (jm_getLastHalfWidth_0(AllBinaryVisualDebugVibration__uget_displayInfoSingleton(this)) - (jishr(AllBinaryVisualDebugVibration__uget_width(this), 1))), 0, AllBinaryVisualDebugVibration__uget_anchor(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_78de8c38179aaad6 "Vibrating"

