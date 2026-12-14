; jpackage org.allbinary.graphics.opengles
; jclass CurrentDisplayableFactory extends Object
; jfield CurrentDisplayableFactory commonStrings canvasStrings stringUtil SET_DISPLAYABLE SET_RUNNABLE CLEAR_RUNNABLE SET_USED_RUNNABLE RUNNABLE RUNNABLE_WAS_ALREADY_IN_USE DEFAULT_CHILD_NAME_LIST displayable openGlReadydisplayable runnable usedRunnable
Global CurrentDisplayableFactory__sinit% = 0
Global CurrentDisplayableFactory__sv_instance% = 0
Function CurrentDisplayableFactory__sget_instance%()
    CurrentDisplayableFactory__clinit()
    Return CurrentDisplayableFactory__sv_instance
    Return 0
End Function
Function CurrentDisplayableFactory__sset_instance%(v%)
    CurrentDisplayableFactory__clinit()
    CurrentDisplayableFactory__sv_instance = v
    Return v
    Return 0
End Function
Function CurrentDisplayableFactory__clinit%()
    If (CurrentDisplayableFactory__sinit <> 0) Then
        Return 0
    EndIf
    CurrentDisplayableFactory__sinit = 1
    Object__clinit()
    CurrentDisplayableFactory__sv_instance = CurrentDisplayableFactory__new_0()
    Return 0
    Return 0
End Function
Function CurrentDisplayableFactory__initFields%(this%)
    CurrentDisplayableFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentDisplayableFactory__uset_canvasStrings(this, CanvasStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentDisplayableFactory__uset_stringUtil(this, StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentDisplayableFactory__uset_SET_DISPLAYABLE(this, jr_str(jls_5c9ec7ef38ed46eb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentDisplayableFactory__uset_SET_RUNNABLE(this, jr_str(jls_49c0a58af41f09e3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentDisplayableFactory__uset_CLEAR_RUNNABLE(this, jr_str(jls_0062ee4bf187b067))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentDisplayableFactory__uset_SET_USED_RUNNABLE(this, jr_str(jls_d1a67d39830a3af8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentDisplayableFactory__uset_RUNNABLE(this, jr_str(jls_053a4c6ab639582e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentDisplayableFactory__uset_RUNNABLE_WAS_ALREADY_IN_USE(this, jr_str(jls_c2cb2de08fadfe16))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentDisplayableFactory__uset_DEFAULT_CHILD_NAME_LIST(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentDisplayableFactory__uset_displayable(this, NullDisplayable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentDisplayableFactory__uset_openGlReadydisplayable(this, NullDisplayable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentDisplayableFactory__uset_runnable(this, NullWaitGameRunnable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentDisplayableFactory__uset_usedRunnable(this, NullWaitGameRunnable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CurrentDisplayableFactory__s_getInstance_0%()
    CurrentDisplayableFactory__clinit()
    Return CurrentDisplayableFactory__sget_instance()
    Return 0
    Return 0
End Function
Function CurrentDisplayableFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentDisplayableFactory__initFields(this)
    jm_add_1__hS(CurrentDisplayableFactory__uget_DEFAULT_CHILD_NAME_LIST(this), jgetf_ABOUT(CurrentDisplayableFactory__uget_canvasStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(CurrentDisplayableFactory__uget_DEFAULT_CHILD_NAME_LIST(this), jgetf_OPTIONS(CurrentDisplayableFactory__uget_canvasStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(CurrentDisplayableFactory__uget_DEFAULT_CHILD_NAME_LIST(this), GameInputMappingCanvas__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(CurrentDisplayableFactory__uget_DEFAULT_CHILD_NAME_LIST(this), GameInputMappingInstructionsCanvas__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(CurrentDisplayableFactory__uget_DEFAULT_CHILD_NAME_LIST(this), HighScoresCanvas__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CurrentDisplayableFactory__new_0%()
    Local this%
    CurrentDisplayableFactory__clinit()
    this = jnew(jcid_CurrentDisplayableFactory, jsize_CurrentDisplayableFactory)
    CurrentDisplayableFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CurrentDisplayableFactory__m_setMyCanvas_1__pO%(this%, p_displayable%)
    Local l_displayable%
    l_displayable = p_displayable
    If jisa(jclass(CurrentDisplayableFactory__uget_displayable(this)), jcid_MyCanvas) Then
        If (jm_hasChild_1__hO__xMyCanvas(l_displayable, CurrentDisplayableFactory__uget_displayable(this)) <> 0) Then
            PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_315c399c59e2937c)), jm_toString_1__hO__xMyCanvas(CurrentDisplayableFactory__uget_stringUtil(this), l_displayable))), this, CurrentDisplayableFactory__uget_SET_DISPLAYABLE(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return 0
        EndIf
    EndIf
    jm_setDisplayable_1__hO__xMyCanvas(this, l_displayable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CurrentDisplayableFactory__m_setDisplayable_1__pO%(this%, p_displayable%)
    Local l_displayable%
    l_displayable = p_displayable
    CurrentDisplayableFactory__uset_displayable(this, l_displayable)
    jm_setOpenGlReadydisplayable_1__hO__xDisplayable(this, l_displayable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CurrentDisplayableFactory__m_setOpenGlReadydisplayable_1__pO%(this%, p_openGlReadydisplayable%)
    Local l_openGlReadydisplayable%
    l_openGlReadydisplayable = p_openGlReadydisplayable
    CurrentDisplayableFactory__uset_openGlReadydisplayable(this, l_openGlReadydisplayable)
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CurrentDisplayableFactory__m_getOpenGlReadydisplayable_0%(this%)
    Return CurrentDisplayableFactory__uget_openGlReadydisplayable(this)
    Return 0
    Return 0
End Function
Function CurrentDisplayableFactory__m_setRunnable_1__pO%(this%, p_runnable%)
    Local l_runnable%
    l_runnable = p_runnable
    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), CurrentDisplayableFactory__uget_RUNNABLE(this)), jm_toString_1__hO__xGameRunnable(CurrentDisplayableFactory__uget_stringUtil(this), l_runnable))), this, CurrentDisplayableFactory__uget_SET_RUNNABLE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentDisplayableFactory__uset_runnable(this, l_runnable)
    If (CurrentDisplayableFactory__uget_usedRunnable(this) <> CurrentDisplayableFactory__uget_runnable(this)) Then
        jm_update_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), CurrentDisplayableFactory__uget_RUNNABLE_WAS_ALREADY_IN_USE(this)), jm_toString_1__hO__xGameRunnable(CurrentDisplayableFactory__uget_stringUtil(this), l_runnable))), this, CurrentDisplayableFactory__uget_SET_RUNNABLE(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CurrentDisplayableFactory__m_clearRunnable_0%(this%)
    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), CurrentDisplayableFactory__uget_RUNNABLE(this)), jm_toString_1__hU(CurrentDisplayableFactory__uget_stringUtil(this), NullRunnable__s_getInstance_0()))), this, CurrentDisplayableFactory__uget_CLEAR_RUNNABLE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setUsedRunnable_1__hU(this, NullWaitGameRunnable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CurrentDisplayableFactory__m_update_0%(this%)
    Local l_commonSeps%, l_features%, l_stringMaker%, jt_0%, jt_1%, jt_2%
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringMaker, jm_toString_1__hO(CurrentDisplayableFactory__uget_stringUtil(this), CurrentDisplayableFactory__uget_openGlReadydisplayable(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (SWTUtil__sget_isSWT() <> 0)
    If jt_0 Then
        jt_0 = (jm_isDefault_1__hU(l_features, jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0())) = 0)
    EndIf
    If jt_0 Then
        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hU(jm_append_1__hS(jm_append_1__hU(l_stringMaker, jgetf_SPACE(l_commonSeps)), SWTUtil__sget_SWT()), jgetf_SPACE(l_commonSeps)), CurrentDisplayableFactory__uget_RUNNABLE(this)), jm_toString_1__hU(CurrentDisplayableFactory__uget_stringUtil(this), NullRunnable__s_getInstance_0()))), this, jgetf_UPDATE(CurrentDisplayableFactory__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setUsedRunnable_1__hU(this, NullWaitGameRunnable__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (J2MEUtil__s_isHTML_0() <> 0) Then
        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hU(jm_append_1__hS(jm_append_1__hU(l_stringMaker, jgetf_SPACE(l_commonSeps)), jgetf_HTML(GraphicsStrings__s_getInstance_0())), jgetf_SPACE(l_commonSeps)), CurrentDisplayableFactory__uget_RUNNABLE(this)), jm_toString_1__hO(CurrentDisplayableFactory__uget_stringUtil(this), CurrentDisplayableFactory__uget_runnable(this)))), this, jgetf_UPDATE(CurrentDisplayableFactory__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setUsedRunnable_1__hO(this, CurrentDisplayableFactory__uget_runnable(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_1 = jisa(jclass(CurrentDisplayableFactory__uget_openGlReadydisplayable(this)), jcid_DemoCanvas)
        If Not jt_1 Then
            jt_1 = jisa(jclass(CurrentDisplayableFactory__uget_openGlReadydisplayable(this)), jcid_AllBinaryGameCanvas)
        EndIf
        jt_2 = jt_1
        If Not jt_2 Then
            jt_2 = (jm_isDefault_1__hU(l_features, jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0())) <> 0)
        EndIf
        If jt_2 Then
            PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hU(jm_append_1__hS(jm_append_1__hU(l_stringMaker, jgetf_SPACE(l_commonSeps)), jm_toString_0(jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0()))), jgetf_SPACE(l_commonSeps)), CurrentDisplayableFactory__uget_RUNNABLE(this)), jm_toString_1__hO(CurrentDisplayableFactory__uget_stringUtil(this), CurrentDisplayableFactory__uget_runnable(this)))), this, jgetf_UPDATE(CurrentDisplayableFactory__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setUsedRunnable_1__hO(this, CurrentDisplayableFactory__uget_runnable(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(l_stringMaker, CurrentDisplayableFactory__uget_RUNNABLE(this)), jm_toString_1__hU(CurrentDisplayableFactory__uget_stringUtil(this), NullRunnable__s_getInstance_0()))), this, jgetf_UPDATE(CurrentDisplayableFactory__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setUsedRunnable_1__hU(this, NullWaitGameRunnable__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CurrentDisplayableFactory__m_getDisplayable_0%(this%)
    Return CurrentDisplayableFactory__uget_displayable(this)
    Return 0
    Return 0
End Function
Function CurrentDisplayableFactory__m_getUsedRunnable_0%(this%)
    Return CurrentDisplayableFactory__uget_usedRunnable(this)
    Return 0
    Return 0
End Function
Function CurrentDisplayableFactory__m_setUsedRunnable_1__pO%(this%, p_usedRunnable%)
    Local l_usedRunnable%
    l_usedRunnable = p_usedRunnable
    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), CurrentDisplayableFactory__uget_RUNNABLE(this)), jm_toString_1__hO(CurrentDisplayableFactory__uget_stringUtil(this), CurrentDisplayableFactory__uget_runnable(this))), jgetf_COLON_SEP(CommonSeps__s_getInstance_0())), jm_toString_1__hO__xGameRunnable(CurrentDisplayableFactory__uget_stringUtil(this), l_usedRunnable))), this, CurrentDisplayableFactory__uget_SET_USED_RUNNABLE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentDisplayableFactory__uset_usedRunnable(this, l_usedRunnable)
    Return 0
    Return 0
End Function
; jstr jls_0062ee4bf187b067 "clearRunnable"
; jstr jls_053a4c6ab639582e "Runnable: "
; jstr jls_315c399c59e2937c "Child Displayable is already set for: "
; jstr jls_49c0a58af41f09e3 "setRunnable"
; jstr jls_5c9ec7ef38ed46eb "setDisplayable"
; jstr jls_c2cb2de08fadfe16 "Runnable was already in use: "
; jstr jls_d1a67d39830a3af8 "setUsedRunnable"

