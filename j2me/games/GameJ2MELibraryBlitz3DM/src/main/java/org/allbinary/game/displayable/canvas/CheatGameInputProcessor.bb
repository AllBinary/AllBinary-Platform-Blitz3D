; jpackage org.allbinary.game.displayable.canvas
; jclass CheatGameInputProcessor extends PlayerGameInput
; jfield CheatGameInputProcessor PROCESS_GAME gameCanvas gameKeyFactory
Global CheatGameInputProcessor__sinit% = 0
Global CheatGameInputProcessor__sv_inputProcessor% = 0
Function CheatGameInputProcessor__sget_inputProcessor%()
    CheatGameInputProcessor__clinit()
    Return CheatGameInputProcessor__sv_inputProcessor
    Return 0
End Function
Function CheatGameInputProcessor__sset_inputProcessor%(v%)
    CheatGameInputProcessor__clinit()
    CheatGameInputProcessor__sv_inputProcessor = v
    Return v
    Return 0
End Function
Function CheatGameInputProcessor__clinit%()
    If (CheatGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    CheatGameInputProcessor__sinit = 1
    PlayerGameInput__clinit()
    CheatGameInputProcessor__sv_inputProcessor = SpecialGameInputFactory__sget_NO_SPECIAL_GAME_INPUT()
    Return 0
    Return 0
End Function
Function CheatGameInputProcessor__initFields%(this%)
    CheatGameInputProcessor__uset_PROCESS_GAME(this, jr_str(jls_8db49df196be06db))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CheatGameInputProcessor__uset_gameKeyFactory(this, GameKeyFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CheatGameInputProcessor__init_1%(this%, p_gameCanvas%)
    Local l_gameCanvas%
    l_gameCanvas = p_gameCanvas
    PlayerGameInput__init_3(this, BasicArrayListD__new_0(), BasicArrayListD__new_0(), ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CheatGameInputProcessor__initFields(this)
    CheatGameInputProcessor__uset_gameCanvas(this, l_gameCanvas)
    Return 0
    Return 0
End Function
Function CheatGameInputProcessor__new_1%(p_gameCanvas%)
    Local this%
    CheatGameInputProcessor__clinit()
    this = jnew(jcid_CheatGameInputProcessor, jsize_CheatGameInputProcessor)
    CheatGameInputProcessor__init_1(this, p_gameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CheatGameInputProcessor__m_update_0%(this%)
    Local l_gameLayerManager%, l_list%, l_size%, l_index%, jfirst_N83214%, l_anyType%, l_key%
    Local jt_0%, l_e%
    Repeat
        l_gameLayerManager = jm_getLayerManager_0(CheatGameInputProcessor__uget_gameCanvas(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = jm_getGameKeyEventList_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_list)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N83214 = 1
        Repeat
            If (Not jfirst_N83214) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N83214 = 0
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
            If (l_key = jm_getId_0(jgetf_LEVEL_DOWN(CheatGameInputProcessor__uget_gameKeyFactory(this)))) Then
                jm_strafeLeft_0(CheatGameInputProcessor__sget_inputProcessor())
                If (jexc <> 0) Then
                    Exit
                EndIf
                Exit
            ElseIf (l_key = jm_getId_0(jgetf_LEVEL_UP(CheatGameInputProcessor__uget_gameKeyFactory(this)))) Then
                jm_strafeRight_0(CheatGameInputProcessor__sget_inputProcessor())
                If (jexc <> 0) Then
                    Exit
                EndIf
                Exit
            EndIf
            If (l_key = jm_getId_0(jgetf_LEFT(CheatGameInputProcessor__uget_gameKeyFactory(this)))) Then
                jm_left_0(CheatGameInputProcessor__sget_inputProcessor())
                If (jexc <> 0) Then
                    Exit
                EndIf
                Exit
            ElseIf (l_key = jm_getId_0(jgetf_RIGHT(CheatGameInputProcessor__uget_gameKeyFactory(this)))) Then
                jm_right_0(CheatGameInputProcessor__sget_inputProcessor())
                If (jexc <> 0) Then
                    Exit
                EndIf
                Exit
            ElseIf (l_key = jm_getId_0(jgetf_UP(CheatGameInputProcessor__uget_gameKeyFactory(this)))) Then
                jm_up_0(CheatGameInputProcessor__sget_inputProcessor())
                If (jexc <> 0) Then
                    Exit
                EndIf
                Exit
            ElseIf (l_key = jm_getId_0(jgetf_DOWN(CheatGameInputProcessor__uget_gameKeyFactory(this)))) Then
                jm_down_0(CheatGameInputProcessor__sget_inputProcessor())
                If (jexc <> 0) Then
                    Exit
                EndIf
                Exit
            ElseIf (l_key = jm_getId_0(jgetf_KEY_NUM1(CheatGameInputProcessor__uget_gameKeyFactory(this)))) Then
                jm_special1_2__hOU(CheatGameInputProcessor__sget_inputProcessor(), l_gameLayerManager, GameKeyEvent__sget_NONE())
                If (jexc <> 0) Then
                    Exit
                EndIf
                Exit
            ElseIf (l_key = jm_getId_0(jgetf_KEY_NUM3(CheatGameInputProcessor__uget_gameKeyFactory(this)))) Then
                jm_special2_2__hOU(CheatGameInputProcessor__sget_inputProcessor(), l_gameLayerManager, GameKeyEvent__sget_NONE())
                If (jexc <> 0) Then
                    Exit
                EndIf
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_clear_0(l_list)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(CheatGameInputProcessor__uget_logUtil(this), jgetf_EXCEPTION(CheatGameInputProcessor__uget_commonStrings(this)), this, jgetf_UPDATE(CheatGameInputProcessor__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_8db49df196be06db "processGame"

