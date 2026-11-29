; jpackage org.allbinary.graphics.j2me.workarea.tools
; jclass ToolFactory extends Object
; jfield ToolFactory logUtil commonStrings selectedTool tool SELECTED_LABEL
Global ToolFactory__sinit% = 0
Global ToolFactory__sv_instance% = 0
Function ToolFactory__sget_instance%()
    ToolFactory__clinit()
    Return ToolFactory__sv_instance
    Return 0
End Function
Function ToolFactory__sset_instance%(v%)
    ToolFactory__clinit()
    ToolFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ToolFactory__clinit%()
    If (ToolFactory__sinit <> 0) Then
        Return 0
    EndIf
    ToolFactory__sinit = 1
    Object__clinit()
    ToolFactory__sv_instance = ToolFactory__new_0()
    Return 0
    Return 0
End Function
Function ToolFactory__initFields%(this%)
    ToolFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ToolFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ToolFactory__uset_selectedTool(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ToolFactory__uset_tool(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ToolFactory__uset_SELECTED_LABEL(this, jr_str(jls_fc493a5a43c046a2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ToolFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ToolFactory__initFields(this)
    Return 0
End Function
Function ToolFactory__new_0%()
    Local this%
    ToolFactory__clinit()
    this = jnew(jcid_ToolFactory, jsize_ToolFactory)
    ToolFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ToolFactory__s_getInstance_0%()
    ToolFactory__clinit()
    Return ToolFactory__sget_instance()
    Return 0
    Return 0
End Function
Function ToolFactory__m_setSelectedTool_1__pS%(this%, p_tool%)
    Local l_tool%, jt_0%, l_e%
    l_tool = p_tool
    Repeat
        jm_setStatus_1__hS(StatusFactory__s_getInstance_0(), jr_concat(ToolFactory__uget_SELECTED_LABEL(this), l_tool))
        If (jexc <> 0) Then
            Exit
        EndIf
        ToolFactory__uset_tool(this, l_tool)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(ToolFactory__uget_logUtil(this), jgetf_EXCEPTION(ToolFactory__uget_commonStrings(this)), this, jr_str(jls_55bb8c9377617f40), l_e)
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
Function ToolFactory__m_getSelectedToolFactory_0%(this%)
    jm_setStatus_1__hS(StatusFactory__s_getInstance_0(), jr_concat(jr_str(jls_416feb6053d86cf3), ToolFactory__uget_tool(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (ToolFactory__uget_tool(this) <> 0) Then
        ToolFactory__uset_selectedTool(this, jm_getInstance_1__hS(GraphicItemFactory__s_getInstance_0(), ToolFactory__uget_tool(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(ToolFactory__uget_logUtil(this), jr_concat(jr_str(jls_381fe20f872fb7d6), jr_strOf(ToolFactory__uget_selectedTool(this))), this, jr_str(jls_30b96125c2fcc59b))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return ToolFactory__uget_selectedTool(this)
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_30b96125c2fcc59b "getSelectedToolFactory"
; jstr jls_381fe20f872fb7d6 "New Tool: "
; jstr jls_416feb6053d86cf3 "Tool In Use: "
; jstr jls_55bb8c9377617f40 "setSelectionTool"
; jstr jls_fc493a5a43c046a2 "Selected: "

