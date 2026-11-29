; jpackage org.allbinary.game.displayable
; jclass RepaintBehavior extends Object
; jfield RepaintBehavior logUtil NAME
Global RepaintBehavior__sinit% = 0
Global RepaintBehavior__sv_instance% = 0
Function RepaintBehavior__sget_instance%()
    RepaintBehavior__clinit()
    Return RepaintBehavior__sv_instance
    Return 0
End Function
Function RepaintBehavior__sset_instance%(v%)
    RepaintBehavior__clinit()
    RepaintBehavior__sv_instance = v
    Return v
    Return 0
End Function
Function RepaintBehavior__clinit%()
    If (RepaintBehavior__sinit <> 0) Then
        Return 0
    EndIf
    RepaintBehavior__sinit = 1
    Object__clinit()
    RepaintBehavior__sv_instance = RepaintBehavior__new_0()
    Return 0
    Return 0
End Function
Function RepaintBehavior__initFields%(this%)
    RepaintBehavior__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RepaintBehavior__uset_NAME(this, jr_str(jls_13f5fc7152f4ba63))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RepaintBehavior__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RepaintBehavior__initFields(this)
    Return 0
End Function
Function RepaintBehavior__new_0%()
    Local this%
    RepaintBehavior__clinit()
    this = jnew(jcid_RepaintBehavior, jsize_RepaintBehavior)
    RepaintBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RepaintBehavior__s_getInstance_0%()
    RepaintBehavior__clinit()
    Return RepaintBehavior__sget_instance()
    Return 0
    Return 0
End Function
Function RepaintBehavior__m_repaint_1__pO%(this%, p_canvas%)
    Local l_canvas%
    l_canvas = p_canvas
    Return 0
    Return 0
End Function
Function RepaintBehavior__m_onChangeRepaint_1__pO%(this%, p_canvas%)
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
        l_thread = Thread__new_2(RepaintRunnable__new_1(l_canvas), RepaintBehavior__uget_NAME(this))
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
; jstr jls_13f5fc7152f4ba63 "RepaintBehavior"

