; jpackage org.allbinary.midlet
; jclass AllBinaryMidlet extends MIDlet implements CommandListener
; jfield AllBinaryMidlet logUtil commonStrings SET_DISPLAY SETTING_ _DISPLAY_ SETTING_NO_TITLE hashtable midletDestroyed
Global AllBinaryMidlet__sinit% = 0
Global AllBinaryMidlet__sv_NULL_ALLBINARY_MIDLET% = 0
Function AllBinaryMidlet__sget_NULL_ALLBINARY_MIDLET%()
    AllBinaryMidlet__clinit()
    Return AllBinaryMidlet__sv_NULL_ALLBINARY_MIDLET
    Return 0
End Function
Function AllBinaryMidlet__sset_NULL_ALLBINARY_MIDLET%(v%)
    AllBinaryMidlet__clinit()
    AllBinaryMidlet__sv_NULL_ALLBINARY_MIDLET = v
    Return v
    Return 0
End Function
Function AllBinaryMidlet__clinit%()
    If (AllBinaryMidlet__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryMidlet__sinit = 1
    MIDlet__clinit()
    AllBinaryMidlet__sv_NULL_ALLBINARY_MIDLET = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function AllBinaryMidlet__initFields%(this%)
    AllBinaryMidlet__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryMidlet__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryMidlet__uset_SET_DISPLAY(this, jr_str(jls_0d2b19a219166f0d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryMidlet__uset_SETTING_(this, jr_str(jls_2406be0dea063267))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryMidlet__uset__DISPLAY_(this, jr_str(jls_5ed76ba47944e1aa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryMidlet__uset_SETTING_NO_TITLE(this, jr_str(jls_88fc2531fa600828))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryMidlet__uset_hashtable(this, jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryMidlet__s_getNullInstance_0%()
    AllBinaryMidlet__clinit()
    If (AllBinaryMidlet__sget_NULL_ALLBINARY_MIDLET() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        AllBinaryMidlet__sset_NULL_ALLBINARY_MIDLET(AllBinaryMidlet__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return AllBinaryMidlet__sget_NULL_ALLBINARY_MIDLET()
    Return 0
    Return 0
End Function
Function AllBinaryMidlet__init_0%(this%)
    MIDlet__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryMidlet__initFields(this)
    jm_putF_3__hSOS(AllBinaryMidlet__uget_logUtil(this), jgetf_CONSTRUCTOR(AllBinaryMidlet__uget_commonStrings(this)), this, jr_str(jls_729cbe5078b8ccbb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryMidlet__new_0%()
    Local this%
    AllBinaryMidlet__clinit()
    this = jnew(jcid_AllBinaryMidlet, jsize_AllBinaryMidlet)
    AllBinaryMidlet__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryMidlet__m_setDisplay_1__pO__xDisplayable%(this%, p_newDisplay%)
    Local l_newDisplay%, l_title%, l_display%
    l_newDisplay = p_newDisplay
    l_title = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_newDisplay <> NullCanvas__sget_NULL_CANVAS()) Then
        l_title = jm_getTitle_0(l_newDisplay)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_title = 0) Then
            l_title = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_putF_3__hSOS(AllBinaryMidlet__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), AllBinaryMidlet__uget_SETTING_(this)), l_title), AllBinaryMidlet__uget__DISPLAY_(this)), jm_toString_1__hO__xDisplayable(StringUtil__s_getInstance_0(), l_newDisplay))), this, AllBinaryMidlet__uget_SET_DISPLAY(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_display = jm_getDisplay_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCurrent_1__hO__xDisplayable(l_display, l_newDisplay)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryMidlet__m_getDisplay_0%(this%)
    Return Display__s_getDisplay_1__hO(this)
    Return 0
    Return 0
End Function
Function AllBinaryMidlet__m_getCurrentDisplayable_0%(this%)
    Return jm_getCurrent_0(Display__s_getDisplay_1__hO(this))
    Return 0
    Return 0
End Function
Function AllBinaryMidlet__m_setDestroyed_1__pZ%(this%, p_destroyed%)
    Local l_destroyed%
    l_destroyed = p_destroyed
    AllBinaryMidlet__uset_midletDestroyed(this, l_destroyed)
    Return 0
    Return 0
End Function
Function AllBinaryMidlet__m_isDestroyed_0%(this%)
    Return AllBinaryMidlet__uget_midletDestroyed(this)
    Return 0
    Return 0
End Function
Function AllBinaryMidlet__m_startApp_0%(this%)
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryMidlet__m_pauseApp_0%(this%)
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryMidlet__m_destroyAppInRunnable_2__pZZ%(this%, p_unconditional%, p_isProgress%)
    Local l_unconditional%, l_isProgress%
    l_unconditional = p_unconditional
    l_isProgress = p_isProgress
    Return 0
    Return 0
End Function
Function AllBinaryMidlet__m_destroyApp_1__pZ%(this%, p_unconditional%)
    Local l_unconditional%, l_METHOD_NAME%, jt_0%, l_e%
    l_unconditional = p_unconditional
    l_METHOD_NAME = jr_str(jls_87f5b9ee76801966)
    Repeat
        jm_putF_3__hSOS(AllBinaryMidlet__uget_logUtil(this), jgetf_START(AllBinaryMidlet__uget_commonStrings(this)), this, l_METHOD_NAME)
        If (jexc <> 0) Then
            Exit
        EndIf
        PreLogUtil__s_put_3__hSOS(Memory__s_getInfo_0(), this, l_METHOD_NAME)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setDestroyed_1__hZ(this, 1)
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
        jm_put_4__hSOSU(AllBinaryMidlet__uget_logUtil(this), jgetf_EXCEPTION(AllBinaryMidlet__uget_commonStrings(this)), this, l_METHOD_NAME, l_e)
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
Function AllBinaryMidlet__m_setStartStateHashtable_1__pO__xABHashtable%(this%, p_hashtable%)
    Local l_hashtable%
    l_hashtable = p_hashtable
    jm_putF_3__hSOS(AllBinaryMidlet__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START_LABEL(CommonLabels__s_getInstance_0())), jm_toString_1__hO__xABHashtable(StringUtil__s_getInstance_0(), l_hashtable))), this, jr_str(jls_9b021bdb92734e2e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryMidlet__uset_hashtable(this, l_hashtable)
    Return 0
    Return 0
End Function
Function AllBinaryMidlet__m_getStartStateHashtable_0%(this%)
    jm_putF_3__hSOS(AllBinaryMidlet__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START_LABEL(CommonLabels__s_getInstance_0())), jm_toString_1__hO(StringUtil__s_getInstance_0(), AllBinaryMidlet__uget_hashtable(this)))), this, jr_str(jls_da4447b5954f2123))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AllBinaryMidlet__uget_hashtable(this)
    Return 0
    Return 0
End Function
Function AllBinaryMidlet__m_getCurrentStateHashtable_0%(this%)
    jm_putF_3__hSOS(AllBinaryMidlet__uget_logUtil(this), jgetf_START(AllBinaryMidlet__uget_commonStrings(this)), this, jr_str(jls_92228c4852f8fc8f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jgetf_NULL_TABLE(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function AllBinaryMidlet__m_commandAction_2__pOO__xCommand_Displayable%(this%, p_command%, p_displayable%)
    Local l_command%, l_displayable%
    l_command = p_command
    l_displayable = p_displayable
    Return 0
    Return 0
End Function
; jstr jls_0d2b19a219166f0d "setDisplay"
; jstr jls_2406be0dea063267 "Setting: "
; jstr jls_5ed76ba47944e1aa " Display: "
; jstr jls_729cbe5078b8ccbb "AllBinaryMidlet::AllBinaryMidlet"
; jstr jls_87f5b9ee76801966 "AllBinaryMidlet::destroyApp"
; jstr jls_88fc2531fa600828 "Setting: No Title, Display: "
; jstr jls_92228c4852f8fc8f "getStateHashtable"
; jstr jls_9b021bdb92734e2e "setStartStateHashtable"
; jstr jls_da4447b5954f2123 "getStartStateHashtable"

