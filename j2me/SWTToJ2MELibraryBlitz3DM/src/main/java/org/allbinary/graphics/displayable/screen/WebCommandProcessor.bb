; jpackage org.allbinary.graphics.displayable.screen
; jclass WebCommandProcessor extends Object
; jfield WebCommandProcessor logUtil aboutCommandProcessor list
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
    Local l_midletCommandListener%, l_command%, l_canvas%, jt_0%, jt_1%, l_e%, l_commonStrings%
    l_midletCommandListener = p_midletCommandListener
    l_command = p_command
    l_canvas = p_canvas
    Repeat
        jt_0 = (Desktop__s_isDesktopSupported_0() <> 0)
        If jt_0 Then
            jt_0 = (jm_isSupported_1__hU(Desktop__s_getDesktop_0(), jgetf_BROWSE(Desktop__sget_Action())) <> 0)
        EndIf
        If jt_0 Then
            jm_browse_1__hO__xURI(Desktop__s_getDesktop_0(), URI__new_1(jm_removeAt_1__hI(WebCommandProcessor__uget_list(this), 0)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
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

