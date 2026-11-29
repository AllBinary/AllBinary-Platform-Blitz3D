; jpackage org.allbinary.game.ag.ai
; jclass ThrustAIVisitor extends Visitor
; jfield ThrustAIVisitor logUtil TRUE
Global ThrustAIVisitor__sinit% = 0
Function ThrustAIVisitor__clinit%()
    If (ThrustAIVisitor__sinit <> 0) Then
        Return 0
    EndIf
    ThrustAIVisitor__sinit = 1
    Visitor__clinit()
    Return 0
    Return 0
End Function
Function ThrustAIVisitor__initFields%(this%)
    ThrustAIVisitor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThrustAIVisitor__uset_TRUE(this, jgetf_TRUE(BooleanFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThrustAIVisitor__init_0%(this%)
    Visitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThrustAIVisitor__initFields(this)
    Return 0
    Return 0
End Function
Function ThrustAIVisitor__new_0%()
    Local this%
    ThrustAIVisitor__clinit()
    this = jnew(jcid_ThrustAIVisitor, jsize_ThrustAIVisitor)
    ThrustAIVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThrustAIVisitor__m_visit_1__pO%(this%, p_anyType%)
    Local l_anyType%, l_basicAI%, jt_0%, l_e%, l_commonStrings%
    l_anyType = p_anyType
    Repeat
        l_basicAI = l_anyType
        jm_processKeyAI_1__hU(l_basicAI, Canvas__sget_UP())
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
        jm_put_4__hSOSU(ThrustAIVisitor__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_VISIT(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ThrustAIVisitor__uget_TRUE(this)
    Return 0
    Return 0
End Function

