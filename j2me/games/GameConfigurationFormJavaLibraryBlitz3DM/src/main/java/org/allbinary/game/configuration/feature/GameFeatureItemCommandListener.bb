; jpackage org.allbinary.game.configuration.feature
; jclass GameFeatureItemCommandListener extends Object implements ItemCommandListener
; jfield GameFeatureItemCommandListener logUtil gameOptionsForm
Global GameFeatureItemCommandListener__sinit% = 0
Function GameFeatureItemCommandListener__clinit%()
    If (GameFeatureItemCommandListener__sinit <> 0) Then
        Return 0
    EndIf
    GameFeatureItemCommandListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameFeatureItemCommandListener__initFields%(this%)
    GameFeatureItemCommandListener__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameFeatureItemCommandListener__init_1%(this%, p_gameOptionsForm%)
    Local l_gameOptionsForm%
    l_gameOptionsForm = p_gameOptionsForm
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureItemCommandListener__initFields(this)
    GameFeatureItemCommandListener__uset_gameOptionsForm(this, l_gameOptionsForm)
    Return 0
    Return 0
End Function
Function GameFeatureItemCommandListener__new_1%(p_gameOptionsForm%)
    Local this%
    GameFeatureItemCommandListener__clinit()
    this = jnew(jcid_GameFeatureItemCommandListener, jsize_GameFeatureItemCommandListener)
    GameFeatureItemCommandListener__init_1(this, p_gameOptionsForm)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameFeatureItemCommandListener__m_commandAction_2__pOO%(this%, p_command%, p_item%)
    Local l_command%, l_item%, l_itemLabel%, jt_0%, l_e%, l_commonStrings%
    l_command = p_command
    l_item = p_item
    Repeat
        l_itemLabel = jm_getLabel_0(l_item)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(GameFeatureItemCommandListener__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_ITEM_LABEL(CommonLabels__s_getInstance_0())), l_itemLabel)), this, jgetf_COMMAND_ACTION(MidletStrings__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If jisa(jclass(l_item), jcid_GameConfigurationGauge) Then
            jm_change_2__hOO(GameConfigurationUtil__s_getInstance_0(), GameFeatureItemCommandListener__uget_gameOptionsForm(this), l_item)
            If (jexc <> 0) Then
                Exit
            EndIf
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(GameFeatureItemCommandListener__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_COMMAND_ACTION(MidletStrings__s_getInstance_0()), l_e)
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

