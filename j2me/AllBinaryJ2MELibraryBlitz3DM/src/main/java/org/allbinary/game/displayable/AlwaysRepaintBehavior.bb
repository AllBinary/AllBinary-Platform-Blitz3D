; jpackage org.allbinary.game.displayable
; jclass AlwaysRepaintBehavior extends RepaintBehavior
; jfield AlwaysRepaintBehavior NAME
Global AlwaysRepaintBehavior__sinit% = 0
Global AlwaysRepaintBehavior__sv_instanceC% = 0
Function AlwaysRepaintBehavior__sget_instanceC%()
    AlwaysRepaintBehavior__clinit()
    Return AlwaysRepaintBehavior__sv_instanceC
    Return 0
End Function
Function AlwaysRepaintBehavior__sset_instanceC%(v%)
    AlwaysRepaintBehavior__clinit()
    AlwaysRepaintBehavior__sv_instanceC = v
    Return v
    Return 0
End Function
Function AlwaysRepaintBehavior__clinit%()
    If (AlwaysRepaintBehavior__sinit <> 0) Then
        Return 0
    EndIf
    AlwaysRepaintBehavior__sinit = 1
    RepaintBehavior__clinit()
    AlwaysRepaintBehavior__sv_instanceC = AlwaysRepaintBehavior__new_0()
    Return 0
    Return 0
End Function
Function AlwaysRepaintBehavior__initFields%(this%)
    AlwaysRepaintBehavior__uset_NAME(this, jr_str(jls_f9558a1ab1397862))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AlwaysRepaintBehavior__init_0%(this%)
    RepaintBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AlwaysRepaintBehavior__initFields(this)
    Return 0
End Function
Function AlwaysRepaintBehavior__new_0%()
    Local this%
    AlwaysRepaintBehavior__clinit()
    this = jnew(jcid_AlwaysRepaintBehavior, jsize_AlwaysRepaintBehavior)
    AlwaysRepaintBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AlwaysRepaintBehavior__s_getInstance_0%()
    AlwaysRepaintBehavior__clinit()
    Return AlwaysRepaintBehavior__sget_instanceC()
    Return 0
    Return 0
End Function
Function AlwaysRepaintBehavior__m_repaint_1__pO%(this%, p_canvas%)
    Local l_canvas%, l_features%, l_openGLFeatureFactory%, l_thread%
    l_canvas = p_canvas
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_openGLFeatureFactory = OpenGLFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(l_features, jgetf_OPENGL(l_openGLFeatureFactory)) <> 0) Then
        jm_process_0(DisplayInfoSingleton__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_thread = Thread__new_2(RepaintRunnable__new_1(l_canvas), AlwaysRepaintBehavior__uget_NAME(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_start_0(l_thread)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AlwaysRepaintBehavior__m_onChangeRepaint_1__pO%(this%, p_canvas%)
    Local l_canvas%
    l_canvas = p_canvas
    Return 0
    Return 0
End Function
; jstr jls_f9558a1ab1397862 "AlwaysRepaintBehavior"

