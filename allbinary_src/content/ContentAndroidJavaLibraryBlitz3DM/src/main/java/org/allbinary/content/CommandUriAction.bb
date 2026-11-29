; jpackage org.allbinary.content
; jclass CommandUriAction extends Object
; jfield CommandUriAction logUtil hashtable
Global CommandUriAction__sinit% = 0
Global CommandUriAction__sv_instance% = 0
Function CommandUriAction__sget_instance%()
    CommandUriAction__clinit()
    Return CommandUriAction__sv_instance
    Return 0
End Function
Function CommandUriAction__sset_instance%(v%)
    CommandUriAction__clinit()
    CommandUriAction__sv_instance = v
    Return v
    Return 0
End Function
Function CommandUriAction__clinit%()
    If (CommandUriAction__sinit <> 0) Then
        Return 0
    EndIf
    CommandUriAction__sinit = 1
    Object__clinit()
    CommandUriAction__sv_instance = CommandUriAction__new_0()
    Return 0
    Return 0
End Function
Function CommandUriAction__initFields%(this%)
    CommandUriAction__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandUriAction__uset_hashtable(this, jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandUriAction__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CommandUriAction__initFields(this)
    Return 0
End Function
Function CommandUriAction__new_0%()
    Local this%
    CommandUriAction__clinit()
    this = jnew(jcid_CommandUriAction, jsize_CommandUriAction)
    CommandUriAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CommandUriAction__s_getInstance_0%()
    CommandUriAction__clinit()
    Return CommandUriAction__sget_instance()
    Return 0
    Return 0
End Function
Function CommandUriAction__m_add_2__pOS%(this%, p_command%, p_url%)
    Local l_command%, l_url%
    l_command = p_command
    l_url = p_url
    jm_put_2__hOS(CommandUriAction__uget_hashtable(this), l_command, l_url)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandUriAction__m_process_1__pO%(this%, p_command%)
    Local l_command%, l_intent%, jt_0%, l_e%, l_commonStrings%
    l_command = p_command
    Repeat
        l_intent = jm_getIntent_1__hO(this, l_command)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_startActivity_1__hO(jm_getContext_0(ResourceUtil__s_getInstance_0()), l_intent)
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(CommandUriAction__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_PROCESS(l_commonStrings), l_e)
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
Function CommandUriAction__m_getIntent_1__pO%(this%, p_command%)
    Local l_command%, l_url%, l_uri%, l_intent%
    l_command = p_command
    l_url = jm_get_1__hO(CommandUriAction__uget_hashtable(this), l_command)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_uri = Uri__s_parse_1__hS(l_url)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_intent = Intent__new_2(Intent__sget_ACTION_VIEW(), l_uri)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_intent
    Return 0
    Return 0
End Function

