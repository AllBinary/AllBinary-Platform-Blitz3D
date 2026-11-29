; jpackage org.allbinary.game.ag.ai
; jclass LastKeyAIVisitor extends Visitor
; jfield LastKeyAIVisitor logUtil TRUE
Global LastKeyAIVisitor__sinit% = 0
Function LastKeyAIVisitor__clinit%()
    If (LastKeyAIVisitor__sinit <> 0) Then
        Return 0
    EndIf
    LastKeyAIVisitor__sinit = 1
    Visitor__clinit()
    Return 0
    Return 0
End Function
Function LastKeyAIVisitor__initFields%(this%)
    LastKeyAIVisitor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LastKeyAIVisitor__uset_TRUE(this, jgetf_TRUE(BooleanFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LastKeyAIVisitor__init_0%(this%)
    Visitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LastKeyAIVisitor__initFields(this)
    Return 0
    Return 0
End Function
Function LastKeyAIVisitor__new_0%()
    Local this%
    LastKeyAIVisitor__clinit()
    this = jnew(jcid_LastKeyAIVisitor, jsize_LastKeyAIVisitor)
    LastKeyAIVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LastKeyAIVisitor__m_visit_1__pO%(this%, p_anyType%)
    Local l_anyType%, l_basicAI%, l_key%, jt_0%, l_e%, l_commonStrings%
    l_anyType = p_anyType
    Repeat
        l_basicAI = l_anyType
        l_key = jm_getLastKey_0(l_basicAI)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_key <> ($FFFFFFFF)) Then
            jm_processKeyAI_1__hI(l_basicAI, l_key)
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
        jm_put_4__hSOSU(LastKeyAIVisitor__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_VISIT(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LastKeyAIVisitor__uget_TRUE(this)
    Return 0
    Return 0
End Function

