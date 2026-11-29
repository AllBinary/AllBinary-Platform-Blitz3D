; jpackage org.allbinary.graphics.displayable.screen
; jclass WebCommandProcessor extends Object
; jfield WebCommandProcessor logUtil aboutCommandProcessor WEB_VIEW_ACTIVITY list
Global WebCommandProcessor__sinit% = 0
Global WebCommandProcessor__sv_instance% = 0
Function WebCommandProcessor__sget_instance%()
    WebCommandProcessor__clinit()
    Return WebCommandProcessor__sv_instance
    Return 0
End Function
Function WebCommandProcessor__sset_instance%(v%)
    WebCommandProcessor__clinit()
    WebCommandProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function WebCommandProcessor__clinit%()
    If (WebCommandProcessor__sinit <> 0) Then
        Return 0
    EndIf
    WebCommandProcessor__sinit = 1
    Object__clinit()
    WebCommandProcessor__sv_instance = WebCommandProcessor__new_0()
    Return 0
    Return 0
End Function
Function WebCommandProcessor__initFields%(this%)
    WebCommandProcessor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WebCommandProcessor__uset_aboutCommandProcessor(this, AboutCommandProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WebCommandProcessor__uset_WEB_VIEW_ACTIVITY(this, jr_str(jls_6d27acd1e4fb689a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WebCommandProcessor__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WebCommandProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return WebCommandProcessor__initFields(this)
    Return 0
End Function
Function WebCommandProcessor__new_0%()
    Local this%
    WebCommandProcessor__clinit()
    this = jnew(jcid_WebCommandProcessor, jsize_WebCommandProcessor)
    WebCommandProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WebCommandProcessor__s_getInstance_0%()
    WebCommandProcessor__clinit()
    Return WebCommandProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function WebCommandProcessor__m_process_3__pOOO%(this%, p_midletCommandListener%, p_command%, p_canvas%)
    Local l_midletCommandListener%, l_command%, l_canvas%, l_context%, l_intent%, jt_0%, l_e%
    Local l_commonStrings%
    l_midletCommandListener = p_midletCommandListener
    l_command = p_command
    l_canvas = p_canvas
    Repeat
        l_context = jm_getContext_0(WebCommandProcessor__uget_aboutCommandProcessor(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_intent = Intent__new_2(l_context, jm_loadClass_1__hS(jm_getClassClassLoader_1__hO(TsUtil__s_getInstance_0(), this), WebCommandProcessor__uget_WEB_VIEW_ACTIVITY(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putExtra_2__hSO(l_intent, jgetf_URL(WebCommandProcessor__uget_aboutCommandProcessor(this)), jm_removeAt_1__hI(WebCommandProcessor__uget_list(this), 0))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setFlags_1__hU(l_intent, Intent__sget_FLAG_ACTIVITY_NEW_TASK())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_startActivity_1__hO(l_context, l_intent)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_ClassNotFoundException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(WebCommandProcessor__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_5075140835d0bc50), l_e)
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
; jstr jls_5075140835d0bc50 "process"
; jstr jls_6d27acd1e4fb689a "org.allbinary.android.activity.WebViewActivity"

