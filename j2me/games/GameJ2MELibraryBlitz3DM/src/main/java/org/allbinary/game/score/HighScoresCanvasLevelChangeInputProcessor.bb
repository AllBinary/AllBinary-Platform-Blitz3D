; jpackage org.allbinary.game.score
; jclass HighScoresCanvasLevelChangeInputProcessor extends HighScoresCanvasInputProcessor implements UpdateMyFontInterface
; jfield HighScoresCanvasLevelChangeInputProcessor displayInfoSingleton INSTRUCTIONS myFontProcessor anchor fontHeight
Global HighScoresCanvasLevelChangeInputProcessor__sinit% = 0
Function HighScoresCanvasLevelChangeInputProcessor__clinit%()
    If (HighScoresCanvasLevelChangeInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    HighScoresCanvasLevelChangeInputProcessor__sinit = 1
    HighScoresCanvasInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function HighScoresCanvasLevelChangeInputProcessor__initFields%(this%)
    HighScoresCanvasLevelChangeInputProcessor__uset_displayInfoSingleton(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresCanvasLevelChangeInputProcessor__uset_INSTRUCTIONS(this, jr_str(jls_89a541a2b5b135da))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresCanvasLevelChangeInputProcessor__uset_myFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresCanvasLevelChangeInputProcessor__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresCanvasLevelChangeInputProcessor__uset_fontHeight(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresCanvasLevelChangeInputProcessor__init_1%(this%, p_highScoresCanvas%)
    Local l_highScoresCanvas%
    l_highScoresCanvas = p_highScoresCanvas
    HighScoresCanvasInputProcessor__init_1(this, l_highScoresCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresCanvasLevelChangeInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function HighScoresCanvasLevelChangeInputProcessor__new_1%(p_highScoresCanvas%)
    Local this%
    HighScoresCanvasLevelChangeInputProcessor__clinit()
    this = jnew(jcid_HighScoresCanvasLevelChangeInputProcessor, jsize_HighScoresCanvasLevelChangeInputProcessor)
    HighScoresCanvasLevelChangeInputProcessor__init_1(this, p_highScoresCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HighScoresCanvasLevelChangeInputProcessor__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresCanvasLevelChangeInputProcessor__uset_fontHeight(this, jm_getHeight_0(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresCanvasLevelChangeInputProcessor__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresCanvasLevelChangeInputProcessor__m_open_0%(this%)
    jm_addListener_1__hO(GameKeyEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresCanvasLevelChangeInputProcessor__m_close_0%(this%)
    jm_removeListener_1__hO(GameKeyEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresCanvasLevelChangeInputProcessor__m_update_0%(this%)
    Local l_list%, l_size%, l_index%, jfirst_N80030%, l_anyType%, l_key%
    l_list = jm_getGameKeyEventList_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N80030 = 1
    Repeat
        If (Not jfirst_N80030) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N80030 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_anyType = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_key = GameKeyEventUtil__s_getKey_1__hO__xAny(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_key = Canvas__sget_RIGHT()) Then
            jm_nextGameLevel_0(jm_getGameInfo_0(jm_getHighScoresCanvas_0(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_key = Canvas__sget_LEFT()) Then
            jm_previousGameLevel_0(jm_getGameInfo_0(jm_getHighScoresCanvas_0(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_executeUpdate_0(jm_getHighScoresCanvas_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresCanvasLevelChangeInputProcessor__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_width%, l_topScoresWidth%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(HighScoresCanvasLevelChangeInputProcessor__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_width = jm_getLastWidth_0(HighScoresCanvasLevelChangeInputProcessor__uget_displayInfoSingleton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_topScoresWidth = (jishr(jm_stringWidth_1__hS(jm_getFont_0(l_graphics), HighScoresCanvasLevelChangeInputProcessor__uget_INSTRUCTIONS(this)), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, HighScoresCanvasLevelChangeInputProcessor__uget_INSTRUCTIONS(this), ((jishr(l_width, 1)) - l_topScoresWidth), (HighScoresCanvasLevelChangeInputProcessor__uget_fontHeight(this) * 2), HighScoresCanvasLevelChangeInputProcessor__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_89a541a2b5b135da "(Right = Next Track, Left = Previous Track)"

