; jpackage org.allbinary.game.displayable.canvas
; jclass DemoGameBehavior extends Object
; jfield DemoGameBehavior logUtil
Global DemoGameBehavior__sinit% = 0
Global DemoGameBehavior__sv_instance% = 0
Function DemoGameBehavior__sget_instance%()
    DemoGameBehavior__clinit()
    Return DemoGameBehavior__sv_instance
    Return 0
End Function
Function DemoGameBehavior__sset_instance%(v%)
    DemoGameBehavior__clinit()
    DemoGameBehavior__sv_instance = v
    Return v
    Return 0
End Function
Function DemoGameBehavior__clinit%()
    If (DemoGameBehavior__sinit <> 0) Then
        Return 0
    EndIf
    DemoGameBehavior__sinit = 1
    Object__clinit()
    DemoGameBehavior__sv_instance = DemoGameBehavior__new_0()
    Return 0
    Return 0
End Function
Function DemoGameBehavior__initFields%(this%)
    DemoGameBehavior__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoGameBehavior__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DemoGameBehavior__initFields(this)
    Return 0
End Function
Function DemoGameBehavior__new_0%()
    Local this%
    DemoGameBehavior__clinit()
    this = jnew(jcid_DemoGameBehavior, jsize_DemoGameBehavior)
    DemoGameBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DemoGameBehavior__s_getInstance_0%()
    DemoGameBehavior__clinit()
    Return DemoGameBehavior__sget_instance()
    Return 0
    Return 0
End Function
Function DemoGameBehavior__m_init_0%(this%)
    Return 0
    Return 0
End Function
Function DemoGameBehavior__m_pause_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    Return 0
    Return 0
End Function
Function DemoGameBehavior__m_unPause_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    Return 0
    Return 0
End Function
Function DemoGameBehavior__m_updateTouch_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    Return 0
    Return 0
End Function
Function DemoGameBehavior__m_updateScreenButtonPaintable_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    jm_setTouchPaintableP_1__hU(l_allBinaryGameCanvas, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoGameBehavior__m_setGameState_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    Return 0
    Return 0
End Function
Function DemoGameBehavior__m_removeAllGameKeyInputListeners_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    Return 0
    Return 0
End Function
Function DemoGameBehavior__m_updateEndGameProcessor_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    Return 0
    Return 0
End Function
Function DemoGameBehavior__m_buildGame_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    Return 0
    Return 0
End Function
Function DemoGameBehavior__m_run_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%, l_commonStrings%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(DemoGameBehavior__uget_logUtil(this), jm_toString_0(jgetf_BOT(GameTypeFactory__s_getInstance_0())), this, jgetf_RUN(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoGameBehavior__m_setHighScore_6__pOOSLZZ%(this%, p_abeClientInformation%, p_allBinaryGameCanvas%, p_name%, p_score%, p_autoSubmit%, p_isLast%)
    Local l_abeClientInformation%, l_allBinaryGameCanvas%, l_name%, l_score%, l_autoSubmit%
    Local l_isLast%
    l_abeClientInformation = p_abeClientInformation
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    l_name = p_name
    l_score = p_score
    l_autoSubmit = p_autoSubmit
    l_isLast = p_isLast
    Return 0
    Return 0
End Function

